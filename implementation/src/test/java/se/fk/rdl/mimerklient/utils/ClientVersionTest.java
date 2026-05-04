package se.fk.rdl.mimerklient.utils;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ClientVersionTest
{

    @Test
    void shouldReturnClientVersion_whenPropertyExists()
    {
        String version = ClientVersion.get();
        assertEquals( "1.2.3-test", version );
    }

    @Test
    void shouldReturnUnknown_whenResourceMissing()
    {
        ClassLoader emptyClassLoader = new ClassLoader( null )
        {
            @Override
            public InputStream getResourceAsStream( String name )
            {
                return null;
            }
        };

        String version = ClientVersion.get( emptyClassLoader );
        assertEquals( "unknown", version );
    }

    @Test
    void shouldThrowException_whenIOExceptionOccurs()
    {
        ClassLoader brokenClassLoader = new ClassLoader( null )
        {
            @Override
            public InputStream getResourceAsStream( String name )
            {
                return new InputStream()
                {
                    @Override
                    public int read() throws IOException
                    {
                        throw new IOException( "boom" );
                    }
                };
            }
        };

        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> ClientVersion.get( brokenClassLoader )
        );

        assertTrue( ex.getMessage().contains( "Could not read client version" ) );
        assertNotNull( ex.getCause() );
        assertInstanceOf( IOException.class, ex.getCause() );
    }
}
