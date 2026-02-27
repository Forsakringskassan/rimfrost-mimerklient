package se.fk.rdl.mimerklient.factory;

import se.fk.rdl.mimerklient.utils.DataTransformer;

public final class DataTransformerFactory
{
    private static final DataTransformer DEFAULT =
            new DataTransformer( ObjectMapperFactory.defaultMapper() );

    private DataTransformerFactory()
    {
    }

    public static DataTransformer defaultTransformer()
    {
        return DEFAULT;
    }
}

