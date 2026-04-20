package se.fk.rdl.mimerklient.rest.transport;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.utils.ErrorMessages;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@MockitoSettings( strictness = Strictness.LENIENT )
@ExtendWith( MockitoExtension.class )
public class HttpTransportTest
{
    @Mock
    HttpClient httpClient;

    private static final Duration READ_TIMEOUT = Duration.ofSeconds( 5 );

    private static final String METHOD = "POST";
    private static final URI URI = java.net.URI.create( "http://localhost:8080" );
    private static final Map<String, String> HEADERS = Map.of();
    private static final String BODY = "";

    @Test
    void send_successful() throws IOException, InterruptedException
    {
        HttpTransport httpTransport = new HttpTransport( httpClient, READ_TIMEOUT );
        String expectedData = """
                {
                "test": "data"
                }
                """;

        HttpResponse response = mock( HttpResponse.class );
        when( response.statusCode() ).thenReturn( 200 );
        when( response.body() ).thenReturn( expectedData );

        when( httpClient.send( any(), any() ) )
                .thenReturn( response );

        RawHttpResponse rawHttpResponse = assertDoesNotThrow(
                () -> httpTransport.send(
                        new RawHttpRequest( METHOD, URI, HEADERS, BODY )
                )

        );

        verify( httpClient ).send( any(), any() );
        assertEquals( expectedData, rawHttpResponse.body() );
    }

    @Test
    void send_throws_IOException() throws IOException, InterruptedException
    {
        HttpTransport httpTransport = new HttpTransport( httpClient, READ_TIMEOUT );

        when( httpClient.send( any(), any() ) )
                .thenThrow( new IOException( "BOOM!" ) );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> httpTransport.send(
                        new RawHttpRequest( METHOD, URI, HEADERS, BODY )
                )

        );

        verify( httpClient ).send( any(), any() );
        assertEquals( 502, ex.getHttpStatusCode() );
        assertTrue( ex.getMessage().contains( ErrorMessages.Http.IO ) );
    }
}