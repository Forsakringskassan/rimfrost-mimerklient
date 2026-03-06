package se.fk.rdl.mimerklient.provider;

import org.eclipse.microprofile.rest.client.RestClientBuilder;
import se.fk.mimer.MimerClient;
import se.fk.mimer.MimerClientConfig;
import se.fk.mimer.codec.v1.api.Codec;
import se.fk.mimer.codec.v1.api.MimerCodecFactory;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.spi.MimerClientProvider;
import se.fk.rdl.mimerklient.facade.MimerFacade;
import se.fk.rdl.slussen.api.DataleveransApi;

import java.util.concurrent.TimeUnit;

import static java.util.Objects.requireNonNull;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.CODEC_CREATION_ERROR;

public class DefaultMimerClientProvider implements MimerClientProvider
{
    @Override
    public MimerClient create( MimerClientConfig cfg )
    {
        requireNonNull( cfg, "cfg must not be null" );

        var builder = RestClientBuilder.newBuilder()
                .baseUri( cfg.getBaseUri() )
                .connectTimeout( cfg.getConnectTimeout().toMillis(), TimeUnit.MILLISECONDS )
                .readTimeout( cfg.getReadTimeout().toMillis(), TimeUnit.MILLISECONDS );

        //Build Slussen API interfaces
        var dataleveransApi = builder.build( DataleveransApi.class );

        Codec codec;
        try
        {
            codec = MimerCodecFactory.create().getCodec();
        }
        catch( Exception e )
        {
            throw new MimerKlientException( CODEC_CREATION_ERROR, e );
        }

        return new MimerFacade( dataleveransApi, codec );
    }
}
