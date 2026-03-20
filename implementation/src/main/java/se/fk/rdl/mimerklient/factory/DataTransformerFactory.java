package se.fk.rdl.mimerklient.factory;

import se.fk.mimer.codec.v1.api.Codec;
import se.fk.mimer.codec.v1.api.MimerCodecFactory;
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
        Codec codec;
        try
        {
            codec = MimerCodecFactory.create().getCodec();
        }
        catch( Exception e )
        {
            throw new MimerKlientException( CODEC_CREATION_ERROR, e );
        }
        return new DataTransformer( codec );
    }
}

