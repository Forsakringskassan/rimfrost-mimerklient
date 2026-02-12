package se.fk.rdl.mimerklient.internal.factory;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public final class ObjectMapperFactory
{
    private ObjectMapperFactory()
    {
    }

    public static ObjectMapper defaultMapper()
    {
        return new ObjectMapper()
                .registerModule( new JavaTimeModule() )
                .registerModule( new Jdk8Module() )
                .enable( DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY )
                .configure( SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false )
                .disable( DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES );
    }
}
