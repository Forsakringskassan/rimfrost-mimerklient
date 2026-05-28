package se.fk.rdl.mimerklient.provider;

import se.fk.mimer.MimerClient;
import se.fk.mimer.MimerClientConfig;
import se.fk.mimer.spi.MimerClientProvider;
import se.fk.rdl.mimerklient.facade.MimerFacade;
import se.fk.rdl.mimerklient.factory.DataTransformerFactory;
import se.fk.rdl.mimerklient.rest.client.SlussenHttpClient;
import se.fk.rdl.mimerklient.rest.serialization.HttpMapper;
import se.fk.rdl.mimerklient.rest.transport.HttpTransport;
import se.fk.rdl.mimerklient.utils.BidragssparrMapper;
import se.fk.rdl.mimerklient.utils.DataTransformer;
import se.fk.rdl.mimerklient.utils.YrkandeEnricher;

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

        HttpTransport httpTransport = new HttpTransport( httpClient, cfg.getReadTimeout() );
        HttpMapper httpMapper = new HttpMapper();

        SlussenHttpClient slussenHttpClient = new SlussenHttpClient(
                httpTransport,
                httpMapper,
                cfg.getBaseUri()
        );

        DataTransformer dataTransformer = DataTransformerFactory.defaultTransformer();

        BidragssparrMapper bidragssparrMapper = new BidragssparrMapper();
        YrkandeEnricher yrkandeEnricher = new YrkandeEnricher(bidragssparrMapper);

        return new MimerFacade( slussenHttpClient, dataTransformer, yrkandeEnricher );
    }
}
