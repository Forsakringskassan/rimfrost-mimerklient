package se.fk.rdl.mimerklient.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import se.fk.mimer.codec.api.CodecComponents;
import se.fk.mimer.codec.api.EncodeRequest;
import se.fk.mimer.datamodel.fixtures.dto.Dataleverans;
import se.fk.mimer.datamodel.fixtures.dto.Metadata;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.factory.ObjectMapperFactory;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static se.fk.rdl.mimerklient.utils.ErrorMessages.ENCODE_DELIVERY_ERROR;

public class DataTransformer
{

    private final CodecComponents codec;
    private final static ObjectMapper mapper = ObjectMapperFactory.defaultMapper();

    public final String mimerklientVersion;
    public final String datamodelsVersion;

    public DataTransformer( CodecComponents codec )
    {
        this.codec = codec;
        this.mimerklientVersion = ClientVersion.get();
        this.datamodelsVersion = SakfragaStallningstagande.class.getPackage().getImplementationVersion();
    }

    public <H extends Handlaggning> Handlaggning toHandlaggning( H extendedHandlaggning )
    {
        return Handlaggning.builder()
                .id( extendedHandlaggning.getId() )
                .version( extendedHandlaggning.getVersion() )
                .avserHandlaggningsspecifikation( extendedHandlaggning.getAvserHandlaggningsspecifikation() )
                .avserBesvarAvAnvandare( extendedHandlaggning.getAvserBesvarAvAnvandare().orElse( null ) )
                .handlaggningsIDTyp( extendedHandlaggning.getHandlaggningsIDTyp() )
                .handlaggningsIdVarde( extendedHandlaggning.getHandlaggningsIdVarde().orElse( null ) )
                .skapadTS( extendedHandlaggning.getSkapadTS() )
                .avslutadTS( extendedHandlaggning.getAvslutadTS().orElse( null ) )
                .build();
    }

    public <Y extends Yrkande> Yrkande toYrkande( Y extendedYrkande )
    {
        return Yrkande.builder()
                .id( extendedYrkande.getId() )
                .version( extendedYrkande.getVersion() )
                .avserBeslut( extendedYrkande.getAvserBeslut() )
                .avserSakfragaStallningstagande( extendedYrkande.getAvserSakfragaStallningstagande() )
                .rollerIYrkandet( extendedYrkande.getRollerIYrkandet() )
                .hanterasIHandlaggningar( extendedYrkande.getHanterasIHandlaggningar() )
                .avserBesvarAvBeslut( extendedYrkande.getAvserBesvarAvBeslut().orElse( null ) )
                .yrkandeStatus( extendedYrkande.getYrkandeStatus() )
                .avsikt( extendedYrkande.getAvsikt().orElse( null ) )
                .yrkandeDatum( extendedYrkande.getYrkandeDatum() )
                .avserIngang( extendedYrkande.getAvserIngang() )
                .from( extendedYrkande.getFrom() )
                .tom( extendedYrkande.getTom().orElse( null ) )
                .build();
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
                .mimerklientVersion( mimerklientVersion )
                .mimerDatamodelsVersion( datamodelsVersion )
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


    public String extractRawDataJson( byte[] bytes )
    {
        try
        {
            String parsedData = new String( bytes, StandardCharsets.UTF_8 );
            JsonNode parsedNode = mapper.readTree( parsedData );
            JsonNode radataJson = parsedNode.path( "radata" );
            if( radataJson == null || radataJson.isEmpty() || radataJson.isMissingNode() )
            {
                byte[] rawDataBytes = codec.getCodec().extractRawDataJsonBytes( bytes );
                return new String( rawDataBytes, StandardCharsets.UTF_8 );
            }
            return radataJson.toString();
        }
        catch( Exception e )
        {
            throw new MimerKlientException( "An error occurred parsing the response to JSON.", e );
        }
    }

    public List<String> convertToListWithRawDataJson( List<byte[]> elements )
    {
        List<String> stringList = new ArrayList<>();
        try
        {
            for( byte[] element : elements )
            {
                String rawDataJson = extractRawDataJson( element );
                stringList.add( rawDataJson );
            }
        }
        catch( Exception e )
        {
            throw new MimerKlientException( "An error occurred when parsing a list to JSON.", e );
        }
        return stringList;
    }
}
