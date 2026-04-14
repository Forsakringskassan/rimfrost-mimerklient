package se.fk.rdl.mimerklient.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.NoArgsConstructor;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.factory.ObjectMapperFactory;

@NoArgsConstructor
public class TestUtils
{

    private static final ObjectMapper objectMapper = ObjectMapperFactory.defaultMapper();

    public String toJson( Object data )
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
}
