package se.fk.rdl.mimerklient.rest.client;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.dto.QueryParametrar;
import se.fk.rdl.mimerklient.fixtures.Fixtures;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Details;
import se.fk.rdl.mimerklient.rest.dto.GetDataleveransV2Response;
import se.fk.rdl.mimerklient.rest.dto.ListaDataleveranserV2Response;
import se.fk.rdl.mimerklient.rest.serialization.HttpMapper;
import se.fk.rdl.mimerklient.rest.transport.HttpTransport;
import se.fk.rdl.mimerklient.rest.transport.RawHttpResponse;

import java.net.URI;
import java.time.ZonedDateTime;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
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

        when( httpMapper.toDataleveransV2Respons( any() ) )
                .thenReturn(
                        Fixtures.createGetResponse()
                );

        when( httpMapper.toDataleveransV2Details( any() ) )
                .thenReturn(
                        Fixtures.createDetails()
                );

        when( httpMapper.toDataleveransV2ListResponse( any() ) )
                .thenReturn( Fixtures.createListResponse()
                );

        when( httpMapper.mapHttpProblem( any() ) )
                .thenReturn(
                        new MimerKlientException( Fixtures.createHttpProblem().toErrorMessage(), 500 )
                );
    }

    /* sparaDataleverans */

    @Test
    void sparaDataleverans_successfulResponse()
    {
        SlussenHttpClient slussenHttpClient = newClient();

        DataleveransV2Details response = assertDoesNotThrow(
                () -> slussenHttpClient.sparaDataleverans(
                        Fixtures.createProducentMetadata(),
                        Fixtures.createRequest()
                )
        );

        verify( httpTransport ).send( any() );
        verify( httpMapper ).toDataleveransV2Details( any() );
        verify( httpMapper, times( 0 ) ).mapHttpProblem( any() );

        assertNotNull( response );
    }

    @Test
    void sparaDataleverans_unsuccessfulResponse()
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
                () -> slussenHttpClient.sparaDataleverans(
                        Fixtures.createProducentMetadata(),
                        Fixtures.createRequest()
                )

        );

        verify( httpTransport ).send( any() );
        verify( httpMapper, times( 0 ) ).toDataleveransV2Details( any() );
        verify( httpMapper, times( 1 ) ).mapHttpProblem( any() );

        assertTrue( ex.getMessage().contains( Fixtures.createHttpProblem().toErrorMessage() ) );
    }

    /* hamtaDataleveranserMedId */

    @Test
    void hamtaDataleveranserMedId_successfulResponse()
    {
        SlussenHttpClient slussenHttpClient = newClient();

        GetDataleveransV2Response response = assertDoesNotThrow(
                () -> slussenHttpClient.hamtaDataleveranserMedId(
                        Fixtures.createKonsumentMetadata(),
                        "123"
                )
        );

        verify( httpTransport ).send( any() );
        verify( httpMapper, times( 0 ) ).mapHttpProblem( any() );

        assertNotNull( response );
    }

    @Test
    void hamtaDataleveranserMedId_unSuccessfulResponse()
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
                () -> slussenHttpClient.hamtaDataleveranserMedId(
                        Fixtures.createKonsumentMetadata(),
                        "123"
                )

        );

        verify( httpTransport ).send( any() );
        verify( httpMapper, times( 1 ) ).mapHttpProblem( any() );

        assertTrue( ex.getMessage().contains( Fixtures.createHttpProblem().toErrorMessage() ) );
    }

    /* listaDataleveranser */

    @Test
    void listaData_successfulResponse()
    {
        SlussenHttpClient slussenHttpClient = newClient();

        ListaDataleveranserV2Response response = assertDoesNotThrow(
                () -> slussenHttpClient.listaDataleveranser(
                        Fixtures.createKonsumentMetadata(),
                        QueryParametrar.create().from( ZonedDateTime.now().minusDays( 5 ) )
                )
        );

        verify( httpTransport ).send( any() );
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
                () -> slussenHttpClient.listaDataleveranser(
                        Fixtures.createKonsumentMetadata(),
                        QueryParametrar.create()
                )
        );

        verify( httpTransport ).send( any() );
        verify( httpMapper, times( 1 ) ).mapHttpProblem( any() );

        assertTrue( ex.getMessage().contains( Fixtures.createHttpProblem().toErrorMessage() ) );
    }
}
