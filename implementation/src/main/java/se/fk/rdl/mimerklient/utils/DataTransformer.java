package se.fk.rdl.mimerklient.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import se.fk.mimer.datamodel.dto.Dataleverans;
import se.fk.mimer.datamodel.dto.Metadata;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.factory.ObjectMapperFactory;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static se.fk.rdl.mimerklient.utils.ErrorMessages.DELIVERY_PARSE_ERROR;

public class DataTransformer
{

    private final static ObjectMapper mapper = ObjectMapperFactory.defaultMapper();

    public final String mimerklientVersion;
    public final String datamodelsVersion;

    public DataTransformer()
    {
        this.mimerklientVersion = ClientVersion.get();
        this.datamodelsVersion = SakfragaStallningstagande.class.getPackage().getImplementationVersion();
    }

    public Dataleverans toDataLeverans( Object rawData, ProducentMetadata metadata )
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

        String payload;
        try
        {
            payload = mapper.writeValueAsString( rawData );
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( DELIVERY_PARSE_ERROR, e );
        }

        return Dataleverans.builder()
                .transportVersion( mimerklientVersion )
                .metadata( meta )
                .payload( payload )
                .contentType( "application/json" )
                .payloadEncoding( null )
                .build();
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

    public String extractRawDataJson( byte[] bytes )
    {
        try
        {
            JsonNode root = mapper.readTree( new String( bytes, StandardCharsets.UTF_8 ) );

            JsonNode rawdataNode = root.path( "rawData" );
            JsonNode radataNode = root.path( "radata" );

            if( isValidNode( rawdataNode ) )
            {
                return rawdataNode.toString();
            }
            else if( isValidNode( radataNode ) )
            {
                return radataNode.toString();
            }
            else
            {
                return root.toString();
            }
        }
        catch( Exception e )
        {
            throw new MimerKlientException( "An error occurred parsing the response to JSON.", e );
        }
    }

    private boolean isValidNode( JsonNode node )
    {
        return node != null && !node.isEmpty() && !node.isMissingNode();
    }
}
