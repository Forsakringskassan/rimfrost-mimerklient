package se.fk.rdl.mimerklient.rest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.fixtures.Fixtures;
import se.fk.rdl.mimerklient.rest.dto.HttpProblem;
import se.fk.rdl.mimerklient.utils.ErrorMessages;
import se.fk.rdl.mimerklient.utils.TestUtils;

import java.io.IOException;
import java.net.URI;
import java.net.UnknownHostException;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;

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
class SlussenHttpClientTest
{
    @Mock
    HttpClient httpClient;

    private static final TestUtils utils = new TestUtils();

    private static final URI BASE_URI = URI.create( "http://localhost:8080" );
    private static final Duration READ_TIMEOUT = Duration.ofSeconds( 5 );

    @Test
    void processYrkandeDataleverans_successful() throws IOException, InterruptedException
    {
        SlussenHttpClient slussenHttpClient = new SlussenHttpClient( httpClient, BASE_URI, READ_TIMEOUT );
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

        String actualData = assertDoesNotThrow(
                () -> slussenHttpClient.processYrkandeDataleverans( Fixtures.AVSANDARE, Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR, Fixtures.createDataleverans() )

        );

        verify( httpClient ).send( any(), any() );
        assertEquals( expectedData, actualData );
    }

    @Test
    void processYrkandeDataleverans_throws() throws IOException, InterruptedException
    {
        SlussenHttpClient slussenHttpClient = new SlussenHttpClient( httpClient, BASE_URI, READ_TIMEOUT );
        HttpProblem problem = HttpProblem.builder()
                .title( "title" )
                .detail( "detail" )
                .message( "message" )
                .status( "status" )
                .statusCode( 401L )
                .build();
        String body = utils.toJson( problem );

        HttpResponse response = mock( HttpResponse.class );
        when( response.statusCode() ).thenReturn( 401 );
        when( response.body() ).thenReturn( body );

        when( httpClient.send( any(), any() ) )
                .thenReturn( response );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> slussenHttpClient.processYrkandeDataleverans( Fixtures.AVSANDARE, Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR, Fixtures.createDataleverans() )

        );

        verify( httpClient ).send( any(), any() );
        assertEquals( 401, ex.getHttpStatusCode() );
        assertTrue( ex.getMessage().contains( ErrorMessages.Http.COMMON ) );
        assertTrue( ex.getMessage().contains( problem.toErrorMessage() ) );
    }

    @Test
    void processYrkandeDataleverans_throws_httpProblemCouldNotBeParsed() throws IOException, InterruptedException
    {
        SlussenHttpClient slussenHttpClient = new SlussenHttpClient( httpClient, BASE_URI, READ_TIMEOUT );
        String body = "bad body";

        HttpResponse response = mock( HttpResponse.class );
        when( response.statusCode() ).thenReturn( 401 );
        when( response.body() ).thenReturn( body );

        when( httpClient.send( any(), any() ) )
                .thenReturn( response );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> slussenHttpClient.processYrkandeDataleverans( Fixtures.AVSANDARE, Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR, Fixtures.createDataleverans() )

        );

        verify( httpClient ).send( any(), any() );
        assertEquals( 401, ex.getHttpStatusCode() );
        assertTrue( ex.getMessage().contains( "401" ) );
    }

    @Test
    void processHandlaggningDataleverans_successful() throws IOException, InterruptedException
    {
        SlussenHttpClient slussenHttpClient = new SlussenHttpClient( httpClient, BASE_URI, READ_TIMEOUT );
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

        String actualData = assertDoesNotThrow(
                () -> slussenHttpClient.processHandlaggningDataleverans( Fixtures.AVSANDARE, Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR, Fixtures.createDataleverans() )

        );

        verify( httpClient ).send( any(), any() );
        assertEquals( expectedData, actualData );
    }

    @Test
    void processHandlaggningDataleverans_throws() throws IOException, InterruptedException
    {
        SlussenHttpClient slussenHttpClient = new SlussenHttpClient( httpClient, BASE_URI, READ_TIMEOUT );

        HttpResponse response = mock( HttpResponse.class );
        when( response.statusCode() ).thenReturn( 202 );

        when( httpClient.send( any(), any() ) )
                .thenThrow( new IOException( "BOOM!" ) );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> slussenHttpClient.processHandlaggningDataleverans( Fixtures.AVSANDARE, Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR, Fixtures.createDataleverans() )

        );

        verify( httpClient ).send( any(), any() );
        assertEquals( 502, ex.getHttpStatusCode() );
        assertTrue( ex.getMessage().contains( ErrorMessages.Http.IO ) );
    }

    @Test
    void getDataleveransByKorrelationId_successful() throws IOException, InterruptedException
    {
        SlussenHttpClient slussenHttpClient = new SlussenHttpClient( httpClient, BASE_URI, READ_TIMEOUT );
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

        String actualData = assertDoesNotThrow(
                () -> slussenHttpClient.getDataleveransByKorrelationId( Fixtures.AVSANDARE,
                        Fixtures.KORTNR,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KONSUMENT,
                        Fixtures.KORRELATIONS_ID
                )

        );

        verify( httpClient ).send( any(), any() );
        assertEquals( expectedData, actualData );
    }

    @Test
    void getDataleveransByKorrelationId_throws() throws IOException, InterruptedException
    {
        SlussenHttpClient slussenHttpClient = new SlussenHttpClient( httpClient, BASE_URI, READ_TIMEOUT );

        HttpResponse response = mock( HttpResponse.class );
        when( response.statusCode() ).thenReturn( 401 );

        when( httpClient.send( any(), any() ) )
                .thenThrow( new HttpTimeoutException( "BOOM!" ) );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> slussenHttpClient.getDataleveransByKorrelationId( Fixtures.AVSANDARE,
                        Fixtures.KORTNR,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KONSUMENT,
                        Fixtures.KORRELATIONS_ID
                )

        );

        verify( httpClient ).send( any(), any() );
        assertEquals( 504, ex.getHttpStatusCode() );
        assertTrue( ex.getMessage().contains( ErrorMessages.Http.TIMEOUT ) );
    }

    @Test
    void getDataDeliveryFromS3_successful() throws IOException, InterruptedException
    {
        SlussenHttpClient slussenHttpClient = new SlussenHttpClient( httpClient, BASE_URI, READ_TIMEOUT );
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

        String actualData = assertDoesNotThrow(
                () -> slussenHttpClient.getDataDeliveryFromS3( Fixtures.AVSANDARE,
                        Fixtures.KORTNR,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KONSUMENT,
                        Fixtures.DUMMY_UUID.toString()
                )

        );

        verify( httpClient ).send( any(), any() );
        assertEquals( expectedData, actualData );
    }

    @Test
    void getDataDeliveryFromS3_throws() throws IOException, InterruptedException
    {
        SlussenHttpClient slussenHttpClient = new SlussenHttpClient( httpClient, BASE_URI, READ_TIMEOUT );

        HttpResponse response = mock( HttpResponse.class );
        when( response.statusCode() ).thenReturn( 401 );

        when( httpClient.send( any(), any() ) )
                .thenThrow( new UnknownHostException( "BOOM!" ) );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> slussenHttpClient.getDataDeliveryFromS3( Fixtures.AVSANDARE,
                        Fixtures.KORTNR,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KONSUMENT,
                        Fixtures.DUMMY_UUID.toString()
                )

        );

        verify( httpClient ).send( any(), any() );
        assertEquals( 502, ex.getHttpStatusCode() );
        assertTrue( ex.getMessage().contains( ErrorMessages.Http.UNKNOWN_HOST ) );
    }
}
