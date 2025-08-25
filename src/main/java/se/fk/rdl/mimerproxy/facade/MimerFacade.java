package se.fk.rdl.mimerproxy.facade;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import se.fk.rdl.mimerproxy.clients.MimerClient;
import se.fk.rdl.mimerproxy.utils.DataTransformer;

import java.util.UUID;

@ApplicationScoped
public class MimerFacade
{
    @RestClient
    MimerClient mimerClient;

    DataTransformer dataTransformer;

    @Inject
    public MimerFacade(DataTransformer dataTransformer)
    {
        this.dataTransformer = dataTransformer;
    }

    public void sparaLeverans( String data, String kortnr, String avsandare )
    {
        String leverans = dataTransformer.serialisera( data );
        mimerClient.store( leverans, kortnr, avsandare, UUID.randomUUID().toString() );
    }

    public String hamtaLeverans( String id, String kortnr, String avsandare )
    {
        String result = mimerClient.retrieve( id, kortnr, avsandare, UUID.randomUUID().toString() );
        return dataTransformer.deserialisera( result );
    }

}
