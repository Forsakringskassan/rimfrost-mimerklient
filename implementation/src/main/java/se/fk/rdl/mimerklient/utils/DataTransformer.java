package se.fk.rdl.mimerklient.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import se.fk.mimer.codec.v1.api.CodecComponents;
import se.fk.mimer.codec.v1.api.EncodeRequest;
import se.fk.mimer.codec.v1.dto.Dataleverans;
import se.fk.mimer.codec.v1.dto.Metadata;
import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.factory.ObjectMapperFactory;
import se.fk.rdl.mimerklient.rest.dto.DataleveransRespons;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

import static se.fk.rdl.mimerklient.utils.ErrorMessages.DATALEVERANS_RESPONSE_INVALID_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.DATALEVERANS_RESPONSE_PARSE_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.ENCODE_DELIVERY_ERROR;

public class DataTransformer
{

    private final CodecComponents codec;
    private final static ObjectMapper mapper = ObjectMapperFactory.defaultMapper();

    public DataTransformer( CodecComponents codec )
    {
        this.codec = codec;
    }

    public <H extends Handlaggning> Handlaggning toHandlaggning( H extendedHandlaggning )
    {
        return new Handlaggning(
                extendedHandlaggning.getId(),
                extendedHandlaggning.getRevision(),
                extendedHandlaggning.getAvslutad().orElse( null ),
                extendedHandlaggning.getSkapad().orElse( null ),
                extendedHandlaggning.getYrkandeIds(),
                extendedHandlaggning.getYrkanden(),
                extendedHandlaggning.getArendeId().orElse( null )

        );
    }

    public <Y extends Yrkande> Yrkande toYrkande( Y extendedYrkande )
    {
        return new Yrkande(
                extendedYrkande.getId(),
                extendedYrkande.getRevision(),
                extendedYrkande.getYrkandeStatus().orElse( null ),
                extendedYrkande.getAvsikt().orElse( null ),
                extendedYrkande.getAndringsorsak().orElse( null ),
                extendedYrkande.getyrkandeDatum().orElse( null ),
                extendedYrkande.getPeriod().orElse( null ),
                extendedYrkande.getBeslut().orElse( null ),
                extendedYrkande.getDelgivning().orElse( null ),
                extendedYrkande.getAvserErbjudande().orElse( null ),
                extendedYrkande.getProdukt().orElse( null ),
                extendedYrkande.getPersoner().orElse( new ArrayList<>() ),
                extendedYrkande.getProduceradeResultat().orElse( new ArrayList<>() ),
                extendedYrkande.getRoller()
        );
    }

    public Dataleverans toDataLeverans( Object data, Object rawData, ProducentMetadata metadata )
    {
        Metadata meta = Metadata.builder()
                .breadcrumbId( metadata.getBreadcrumbId().toString() )
                .createdAt( Instant.now() )
                .eventId( UUID.randomUUID().toString() )
                .korrelationsId( metadata.getKorrelationsId() == null ? "" : metadata.getKorrelationsId() )
                .producentId( metadata.getProducent() )
                .publicerareId( metadata.getPublicerare() )
                .build();

        EncodeRequest request = EncodeRequest.builder()
                .data( data )
                .rawData( rawData )
                .metadata( meta )
                .build();

        try
        {
            return codec.getCodec().encode( request );
        }
        catch( Exception e )
        {
            throw new MimerKlientException( ENCODE_DELIVERY_ERROR, e );
        }
    }

    public DataleveransRespons toDataleveransRespons( String data )
    {
        try
        {
            DataleveransRespons dataleveransRespons = mapper.readValue( data, DataleveransRespons.class );
            if( !dataleveransRespons.isValid() )
            {
                throw new MimerKlientException( DATALEVERANS_RESPONSE_INVALID_ERROR );
            }
            return dataleveransRespons;
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( DATALEVERANS_RESPONSE_PARSE_ERROR, e );
        }
    }

    public List<String> toStringList( String data )
    {
        try
        {
            return mapper.readValue(
                    data,
                    new TypeReference<List<String>>()
                    {
                    }
            );
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( DATALEVERANS_RESPONSE_PARSE_ERROR, e );
        }
    }

    public String toRawDataUtf8String( byte[] bytes )
    {
        try
        {
            String parsedData = new String( bytes, StandardCharsets.UTF_8 );
            JsonNode parsedNode = mapper.readTree( parsedData );
            JsonNode rawData = parsedNode.path( "rawData" );
            if( rawData == null || rawData.isEmpty() )
            {
                return parsedNode.path( "radata" ).toString();
            }
            return rawData.toString();
        }
        catch( Exception e )
        {
            throw new MimerKlientException( "An error occurred parsing the response to JSON.", e );
        }
    }

    public List<String> toByteArrayFromStringList( List<String> elements )
    {
        List<String> stringList = new ArrayList<>();
        try
        {
            for( String element : elements )
            {
                byte[] decodedBytes = Base64.getUrlDecoder().decode( element );
                String jsonString = toRawDataUtf8String( decodedBytes );
                JsonNode node = mapper.readTree( jsonString );
                stringList.add( node.toString() );
            }
        }
        catch( Exception e )
        {
            throw new MimerKlientException( "An error occurred when parsing a list to JSON.", e );
        }
        return stringList;
    }
}
