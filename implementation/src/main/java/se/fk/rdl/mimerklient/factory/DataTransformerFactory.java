package se.fk.rdl.mimerklient.factory;

import se.fk.mimer.codec.v1.api.Codec;
import se.fk.mimer.codec.v1.api.CodecComponents;
import se.fk.mimer.codec.v1.api.MimerCodecFactory;
import se.fk.mimer.codec.v1.jsonld.PayloadInspector;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.utils.DataTransformer;

import static se.fk.rdl.mimerklient.utils.ErrorMessages.CODEC_CREATION_ERROR;

public final class DataTransformerFactory
{
    private DataTransformerFactory()
    {
    }

    public static DataTransformer defaultTransformer()
    {
        CodecComponents components;
        try
        {
            components = MimerCodecFactory.create();
        }
        catch( Exception e )
        {
            throw new MimerKlientException( CODEC_CREATION_ERROR, e );
        }
        return new DataTransformer( components );
    }
}

