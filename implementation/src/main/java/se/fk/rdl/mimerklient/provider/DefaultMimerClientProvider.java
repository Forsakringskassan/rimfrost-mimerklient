package se.fk.rdl.mimerklient.provider;

import se.fk.mimer.MimerClient;
import se.fk.mimer.MimerClientConfig;
import se.fk.mimer.spi.MimerClientProvider;
import se.fk.rdl.mimerklient.facade.MimerFacade;
import se.fk.rdl.mimerklient.factory.DataTransformerFactory;
import se.fk.rdl.mimerklient.rest.SlussenHttpClient;
import se.fk.rdl.mimerklient.utils.DataTransformer;

import java.net.http.HttpClient;

import static java.util.Objects.requireNonNull;

public class DefaultMimerClientProvider implements MimerClientProvider
{
    @Override
    public MimerClient create( MimerClientConfig cfg )
    {
        requireNonNull( cfg, "cfg must not be null" );

        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout( cfg.getConnectTimeout() )
                .build();

        SlussenHttpClient slussenHttpClient = new SlussenHttpClient(
                httpClient,
                cfg.getBaseUri(),
                cfg.getReadTimeout() );
        DataTransformer dataTransformer = DataTransformerFactory.defaultTransformer();

        return new MimerFacade( slussenHttpClient, dataTransformer );
    }
}
