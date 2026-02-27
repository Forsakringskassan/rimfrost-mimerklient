import org.junit.jupiter.api.Test;
import se.fk.mimer.spi.MimerClientProvider;

import java.util.ServiceLoader;
import java.util.stream.StreamSupport;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ServiceLoaderWiringTest
{
    @Test
    void serviceLoader_finds_provider_on_consumer_classpath() {
        ServiceLoader<MimerClientProvider> loader = ServiceLoader.load(MimerClientProvider.class);

        long count = StreamSupport.stream(loader.spliterator(), false).count();

        assertTrue(count >= 1,
                """
                        Could not find provider via ServiceLoader.\s
                        This almost always mean that the implementation-jar does not exist on runtime classpath\s
                        or that META-INF/service doesn't exist in the jar.""");
    }
}
