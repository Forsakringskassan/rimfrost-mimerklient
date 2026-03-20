package se.fk.rdl.mimerklient.provider;

import org.eclipse.microprofile.rest.client.RestClientBuilder;
import se.fk.mimer.MimerClient;
import se.fk.mimer.MimerClientConfig;
import se.fk.mimer.spi.MimerClientProvider;
import se.fk.rdl.mimerklient.facade.MimerFacade;
import se.fk.rdl.mimerklient.factory.DataTransformerFactory;
import se.fk.rdl.mimerklient.utils.DataTransformer;
import se.fk.rdl.slussen.api.inreloop.DataleveransApi;

import java.util.concurrent.TimeUnit;

import static java.util.Objects.requireNonNull;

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

        DataTransformer dataTransformer = DataTransformerFactory.defaultTransformer();

        return new MimerFacade( dataleveransApi, dataTransformer );
    }
}
