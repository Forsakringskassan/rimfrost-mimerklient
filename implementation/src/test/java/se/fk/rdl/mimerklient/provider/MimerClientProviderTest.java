package se.fk.rdl.mimerklient.provider;

import org.junit.jupiter.api.Test;
import se.fk.mimer.MimerClient;
import se.fk.mimer.MimerClientConfig;

import java.net.URI;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class MimerClientProviderTest
{
    @Test
    void provider_provides()
    {
        MimerClient client = new DefaultMimerClientProvider().create( new MimerClientConfig( URI.create( "test" ) ) );
        assertNotNull( client );
    }
}
