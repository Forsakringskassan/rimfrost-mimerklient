package se.fk.rdl.mimerklient.factory;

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
                .disable( DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE )
                .disable( DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES )
                .disable( SerializationFeature.WRITE_DATES_WITH_CONTEXT_TIME_ZONE)
                .disable( SerializationFeature.WRITE_DATES_AS_TIMESTAMPS );
    }
}
