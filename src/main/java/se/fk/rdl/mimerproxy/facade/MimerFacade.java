package se.fk.rdl.mimerproxy.facade;

import io.quarkus.rest.client.reactive.QuarkusRestClientBuilder;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.ConfigProvider;
import se.fk.rdl.mimerproxy.models.DataObject;
import se.fk.rdl.mimerproxy.models.Dataleverans;
import se.fk.rdl.mimerproxy.utils.DataTransformer;
import se.fk.rdl.slussen.api.DataleveransApi;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class MimerFacade
{
    DataleveransApi slussenClient;

    DataTransformer dataTransformer;

    public MimerFacade( DataTransformer dataTransformer )
    {
        String baseUrl = ConfigProvider.getConfig().getValue( "egress.url", String.class );
        this.slussenClient = QuarkusRestClientBuilder.newBuilder()
                .baseUri( URI.create( baseUrl ) )
                .build( DataleveransApi.class );

        this.dataTransformer = dataTransformer;
    }

    public void sparaLeverans( List<DataObject> data )
    {
        String leverans = dataTransformer.serialisera( data );
        String correlationId = UUID.randomUUID().toString();
        slussenClient.processDataleveransV1( leverans, "Proxy", "ProxyTest", "A test delivery from the MimerProxy", "2025", UUID.randomUUID().toString(), "", correlationId );
    }

    public List<DataObject> hamtaLeverans( String correlationsId )
    {
        Response response = slussenClient.getDataleveransByKorrelationIdV1( "ProxyTest", correlationsId );
        String entity = response.readEntity( String.class );
        return dataTransformer.deserialisera( entity.isEmpty() ? "{\"@context\":\"Apa\", \"data\":[]}" : entity );
    }

}
