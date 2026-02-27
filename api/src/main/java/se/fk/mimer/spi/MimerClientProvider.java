package se.fk.mimer.spi;

import se.fk.mimer.MimerClient;
import se.fk.mimer.MimerClientConfig;

public interface MimerClientProvider
{
    MimerClient create( MimerClientConfig cfg );
}
