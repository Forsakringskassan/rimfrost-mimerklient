package se.fk.rdl.mimerklient.factory;

import se.fk.rdl.mimerklient.utils.DataTransformer;

public final class DataTransformerFactory
{
    private DataTransformerFactory()
    {
    }

    public static DataTransformer defaultTransformer()
    {
        return new DataTransformer();
    }
}

