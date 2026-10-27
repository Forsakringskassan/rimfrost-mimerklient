package se.fk.rdl.mimerklient.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.factory.ObjectMapperFactory;

public class JsonValidator
{
    private JsonValidator()
    {
    }

    private static final ObjectMapper objectMapper = ObjectMapperFactory.defaultMapper();

    public static String toJson( Object data )
    {
        try
        {
            return objectMapper.writeValueAsString( data );
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( "Misslyckades att parsa data till json: ", e );
        }
    }

    public static boolean isValidJson( String data ) throws JsonProcessingException
    {
        ObjectReader reader = ObjectMapperFactory.defaultMapper().reader().with( DeserializationFeature.FAIL_ON_TRAILING_TOKENS );
        if( data == null || data.isBlank() )
        {
            return false;
        }
        reader.readTree( data );
        return true;
    }
}
