package se.fk.rdl.mimerklient.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import jakarta.enterprise.context.ApplicationScoped;
import se.fk.mimer.codec.v1.dto.Dataleverans;
import se.fk.mimer.exceptions.MimerKlientException;

@ApplicationScoped
public class DataTransformer
{

    ObjectMapper objectMapper;

    public DataTransformer( ObjectMapper objectMapper )
    {
        this.objectMapper = objectMapper;
        this.objectMapper.registerModule( new Jdk8Module() );
    }

    public String parseDataleveransToString( Dataleverans dataDelivery )
    {
        ObjectWriter ow = objectMapper.writer().withDefaultPrettyPrinter();
        try
        {
            return ow.writeValueAsString( dataDelivery );
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( "Failed to parse dataleverans to string", e );
        }
    }
}
