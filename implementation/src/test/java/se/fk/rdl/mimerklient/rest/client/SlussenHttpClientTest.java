package se.fk.rdl.mimerklient.rest.client;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.fixtures.Fixtures;
import se.fk.rdl.mimerklient.rest.dto.DataleveransRespons;
import se.fk.rdl.mimerklient.rest.serialization.HttpMapper;
import se.fk.rdl.mimerklient.rest.transport.HttpTransport;
import se.fk.rdl.mimerklient.rest.transport.RawHttpResponse;

import java.net.URI;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@MockitoSettings( strictness = Strictness.LENIENT )
@ExtendWith( MockitoExtension.class )
class SlussenHttpClientTest
{
    @Mock
    HttpTransport httpTransport;

    @Mock
    HttpMapper httpMapper = new HttpMapper();

    private static final URI BASE_URI = URI.create( "http://localhost:8080" );

    private SlussenHttpClient newClient()
    {
        return new SlussenHttpClient( httpTransport, httpMapper, BASE_URI );
    }

    @BeforeEach
    void setup()
    {

        when( httpTransport.send( any() ) )
                .thenReturn(
                        new RawHttpResponse(
                                200,
                                """
                                        {
                                        "test": "body"
                                        }
                                        """
                        )
                );

        when( httpMapper.toDataleveransRespons( any() ) )
                .thenReturn(
                        Fixtures.createDataleveransRespons()
                );

        when( httpMapper.toBytes( any() ) )
                .thenReturn(
                        Fixtures.DUMMY_BODY_AS_BYTES
                );

        when( httpMapper.toListWithBytes( any() ) )
                .thenReturn(
                        Fixtures.LIST_WITH_DUMMY_BODY_AS_BYTES
                );

        when( httpMapper.mapHttpProblem( any() ) )
                .thenReturn(
                        new MimerKlientException( Fixtures.createHttpProblem().toErrorMessage(), 500 )
                );
    }

    /* processYrkandeDataleverans */

    @Test
    void processYrkandeDataleverans_successfulResponse()
    {
        SlussenHttpClient slussenHttpClient = newClient();

        DataleveransRespons dataleveransRespons = assertDoesNotThrow(
                () -> slussenHttpClient.processYrkandeDataleverans(
                        Fixtures.AVSANDARE,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR,
                        Fixtures.createDataleverans()
                )

        );

        verify( httpTransport ).send( any() );
        verify( httpMapper ).toDataleveransRespons( any() );
        verify( httpMapper, times( 0 ) ).mapHttpProblem( any() );

        assertNotNull( dataleveransRespons );
    }

    @Test
    void processYrkandeDataleverans_unSuccessfulResponse()
    {
        SlussenHttpClient slussenHttpClient = newClient();

        when( httpTransport.send( any() ) )
                .thenReturn(
                        new RawHttpResponse(
                                500,
                                "Unsuccessful!"
                        )
                );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> slussenHttpClient.processYrkandeDataleverans(
                        Fixtures.AVSANDARE,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR,
                        Fixtures.createDataleverans()
                )

        );

        verify( httpTransport ).send( any() );
        verify( httpMapper, times( 0 ) ).toDataleveransRespons( any() );
        verify( httpMapper, times( 1 ) ).mapHttpProblem( any() );

        assertTrue( ex.getMessage().contains( Fixtures.createHttpProblem().toErrorMessage() ) );
    }

    /* processHandlaggningDataleverans */

    @Test
    void processHandlaggningDataleverans_successfulResponse()
    {
        SlussenHttpClient slussenHttpClient = newClient();

        DataleveransRespons dataleveransRespons = assertDoesNotThrow(
                () -> slussenHttpClient.processHandlaggningDataleverans(
                        Fixtures.AVSANDARE,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR,
                        Fixtures.createDataleverans()
                )

        );

        verify( httpTransport ).send( any() );
        verify( httpMapper ).toDataleveransRespons( any() );
        verify( httpMapper, times( 0 ) ).mapHttpProblem( any() );

        assertNotNull( dataleveransRespons );
    }

    @Test
    void processHandlaggningDataleverans_unSuccessfulResponse()
    {
        SlussenHttpClient slussenHttpClient = newClient();

        when( httpTransport.send( any() ) )
                .thenReturn(
                        new RawHttpResponse(
                                500,
                                "Unsuccessful!"
                        )
                );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> slussenHttpClient.processHandlaggningDataleverans(
                        Fixtures.AVSANDARE,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR,
                        Fixtures.createDataleverans()
                )

        );

        verify( httpTransport ).send( any() );
        verify( httpMapper, times( 0 ) ).toDataleveransRespons( any() );
        verify( httpMapper, times( 1 ) ).mapHttpProblem( any() );

        assertTrue( ex.getMessage().contains( Fixtures.createHttpProblem().toErrorMessage() ) );
    }

    /* getDataleveransByKorrelationId */

    @Test
    void getDataleveransByKorrelationId_successfulResponse()
    {
        SlussenHttpClient slussenHttpClient = newClient();

        List<byte[]> response = assertDoesNotThrow(
                () -> slussenHttpClient.getDataleveransByKorrelationId(
                        Fixtures.AVSANDARE,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR,
                        Fixtures.KONSUMENT,
                        Fixtures.KORRELATIONS_ID
                )

        );

        verify( httpTransport ).send( any() );
        verify( httpMapper ).toListWithBytes( any() );
        verify( httpMapper, times( 0 ) ).mapHttpProblem( any() );

        assertNotNull( response );
        assertFalse( response.isEmpty() );
    }

    @Test
    void getDataleveransByKorrelationId_unSuccessfulResponse()
    {
        SlussenHttpClient slussenHttpClient = newClient();

        when( httpTransport.send( any() ) )
                .thenReturn(
                        new RawHttpResponse(
                                500,
                                "Unsuccessful!"
                        )
                );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> slussenHttpClient.getDataleveransByKorrelationId(
                        Fixtures.AVSANDARE,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR,
                        Fixtures.KONSUMENT,
                        Fixtures.KORRELATIONS_ID
                )

        );

        verify( httpTransport ).send( any() );
        verify( httpMapper, times( 0 ) ).toListWithBytes( any() );
        verify( httpMapper, times( 1 ) ).mapHttpProblem( any() );

        assertTrue( ex.getMessage().contains( Fixtures.createHttpProblem().toErrorMessage() ) );
    }

    /* getDataDeliveryFromS3 */

    @Test
    void getDataDeliveryFromS3_successfulResponse()
    {
        SlussenHttpClient slussenHttpClient = newClient();

        byte[] response = assertDoesNotThrow(
                () -> slussenHttpClient.getDataDeliveryFromS3(
                        Fixtures.AVSANDARE,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR,
                        Fixtures.KONSUMENT,
                        Fixtures.DUMMY_UUID.toString()
                )

        );

        verify( httpTransport ).send( any() );
        verify( httpMapper ).toBytes( any() );
        verify( httpMapper, times( 0 ) ).mapHttpProblem( any() );

        assertNotNull( response );
    }

    @Test
    void getDataDeliveryFromS3_unSuccessfulResponse()
    {
        SlussenHttpClient slussenHttpClient = newClient();

        when( httpTransport.send( any() ) )
                .thenReturn(
                        new RawHttpResponse(
                                500,
                                "Unsuccessful!"
                        )
                );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> slussenHttpClient.getDataDeliveryFromS3(
                        Fixtures.AVSANDARE,
                        Fixtures.BREADCRUMB_ID,
                        Fixtures.KORTNR,
                        Fixtures.KONSUMENT,
                        Fixtures.KORRELATIONS_ID
                )

        );

        verify( httpTransport ).send( any() );
        verify( httpMapper, times( 0 ) ).toBytes( any() );
        verify( httpMapper, times( 1 ) ).mapHttpProblem( any() );

        assertTrue( ex.getMessage().contains( Fixtures.createHttpProblem().toErrorMessage() ) );
    }
}
