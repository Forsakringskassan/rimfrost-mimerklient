package se.fk.mimer;

import se.fk.mimer.spi.MimerClientProvider;

import java.util.ServiceLoader;

public class MimerClientFactory
{
    private MimerClientFactory()
    {
    }

    public static MimerClient create( MimerClientConfig config )
    {
        var loader = ServiceLoader.load( MimerClientProvider.class );
        var it = loader.iterator();
        if( !it.hasNext() )
        {
            throw new IllegalStateException(
                    "No MimerClientProvider found. Add implementation to the classpath."
            );
        }
        return it.next().create( config );
    }

}
