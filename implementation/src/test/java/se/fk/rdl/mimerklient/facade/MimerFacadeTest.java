package se.fk.rdl.mimerklient.facade;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.mimer.model.dto.GetLeveransRespons;
import se.fk.mimer.model.dto.LeveransDetaljer;
import se.fk.mimer.model.dto.ListaLeveransRespons;
import se.fk.mimer.model.dto.QueryParametrar;
import se.fk.rdl.mimerklient.fixtures.Fixtures;
import se.fk.rdl.mimerklient.rest.client.SlussenHttpClient;
import se.fk.rdl.mimerklient.rest.dto.CreateDataleveransV2Request;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Details;
import se.fk.rdl.mimerklient.rest.dto.GetDataleveransV2Response;
import se.fk.rdl.mimerklient.rest.dto.ListaDataleveranserV2Response;
import se.fk.rdl.mimerklient.utils.DataTransformer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static se.fk.rdl.mimerklient.fixtures.Fixtures.DUMMY_DATA;
import static se.fk.rdl.mimerklient.fixtures.Fixtures.DUMMY_UUID;
import static se.fk.rdl.mimerklient.fixtures.Fixtures.KORRELATIONS_ID;

@MockitoSettings( strictness = Strictness.LENIENT )
@ExtendWith( MockitoExtension.class )
class MimerFacadeTest
{

    @Mock
    private static SlussenHttpClient slussenHttpClient;
    @Mock
    private static DataTransformer dataTransformer;

    private static final CreateDataleveransV2Request request = Fixtures.createRequest();
    private static final GetDataleveransV2Response leveransResponse = Fixtures.createGetResponse();
    private static final GetLeveransRespons leveransRespons = Fixtures.createGetLeveransRespons();
    private static final ListaDataleveranserV2Response listaResponse = Fixtures.createListResponse();
    private static final ListaLeveransRespons listaRespons = Fixtures.createListaLeveransRespons();
    private static final DataleveransV2Details details = Fixtures.createDetails();
    private static final LeveransDetaljer detaljer = Fixtures.createLeveransDetaljer();
    private static final ProducentMetadata producentMetadata = Fixtures.createProducentMetadata();
    private static final KonsumentMetadata konsumentMetadata = Fixtures.createKonsumentMetadata();
    private static final Yrkande yrkande = Fixtures.createYrkande();
    private static final Handlaggning handlaggning = Fixtures.createHandlaggning();

    private static final String INTE_OK_JSON = """
    { jagärinte: "OK JSON", [] }}
    """;
    private static final String PREFIX = "test/prefix";

    @BeforeEach
    void setUp()
    {
        MockitoAnnotations.openMocks( this );

        when( dataTransformer.toDataleveransV2Request( any(), any(), any() ) )
                .thenReturn( request );

        when( dataTransformer.toLeveransDetaljer( any() ) )
                .thenReturn( detaljer );

        when( dataTransformer.toLeveransRespons( any() ) )
                .thenReturn( leveransRespons );

        when( dataTransformer.toListaLeveransRespons( any() ) )
                .thenReturn( listaRespons );

        when( slussenHttpClient.hamtaDataleveranserMedId( any(), any() ) )
                .thenReturn( leveransResponse );

        when( slussenHttpClient.listaDataleveranser( any(), any() ) )
                .thenReturn( listaResponse );

        when( slussenHttpClient.sparaDataleverans( any(), any() ) )
                .thenReturn( details );

    }

    @Test
    void clientIsNotNull()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer);
        assertNotNull( facade );
    }

    /* === sparaYrkande() ===*/
    @Test
    void sparaYrkande_successful()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        LeveransDetaljer result = facade.sparaYrkande( yrkande, producentMetadata );
        verify( slussenHttpClient ).sparaDataleverans( any(), any() );
        assertEquals( detaljer, result );
    }

    @Test
    void sparaYrkande_serverError()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        MimerKlientException slussenError = new MimerKlientException( "BOOM" );

        when( slussenHttpClient.sparaDataleverans( any(), any() ) )
                .thenThrow( slussenError );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.sparaYrkande( yrkande, producentMetadata )
        );

        verify( slussenHttpClient ).sparaDataleverans( any(), any() );
        assertEquals( slussenError, thrown );
    }

    @Test
    void sparaYrkande_transformerError()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        MimerKlientException ex = new MimerKlientException( "BOOM" );

        when( dataTransformer.toDataleveransV2Request( any(), any(), any() ) )
                .thenThrow( ex );

        assertThrows(
                MimerKlientException.class,
                () -> facade.sparaYrkande( yrkande, producentMetadata )
        );
    }

    /* === sparaHandlaggning() ===*/

    @Test
    void sparaHandlaggning_successful()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        LeveransDetaljer result = facade.sparaHandlaggning( handlaggning, producentMetadata );
        verify( slussenHttpClient ).sparaDataleverans( any(), any() );
        assertEquals( detaljer, result );
    }

    @Test
    void sparaHandlaggning_serverError()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        MimerKlientException slussenError = new MimerKlientException( "BOOM" );

        when( slussenHttpClient.sparaDataleverans( any(), any() ) )
                .thenThrow( slussenError );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.sparaHandlaggning( handlaggning, producentMetadata )
        );

        verify( slussenHttpClient ).sparaDataleverans( any(), any() );
        assertEquals( slussenError, thrown );
    }

    @Test
    void sparaHandlaggning_transformerError()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        MimerKlientException ex = new MimerKlientException( "BOOM" );

        when( dataTransformer.toDataleveransV2Request( any(), any(), any() ) )
                .thenThrow( ex );

        assertThrows(
                MimerKlientException.class,
                () -> facade.sparaHandlaggning( handlaggning, producentMetadata )
        );
    }

    /* === sparaUnderlag() ===*/

    @Test
    void sparaUnderlagNoPrefix_successful()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        LeveransDetaljer result = facade.sparaUnderlag( DUMMY_DATA, producentMetadata );
        verify( slussenHttpClient ).sparaDataleverans( any(), any() );
        assertEquals( detaljer, result );
    }

    @Test
    void sparaUnderlagWithPrefix_successful()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        LeveransDetaljer result = facade.sparaUnderlag( DUMMY_DATA, producentMetadata, PREFIX );
        verify( slussenHttpClient ).sparaDataleverans( any(), any() );
        assertEquals( detaljer, result );
    }

    @Test
    void sparaUnderlag_serverError()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        MimerKlientException slussenError = new MimerKlientException( "BOOM" );

        when( slussenHttpClient.sparaDataleverans( any(), any() ) )
                .thenThrow( slussenError );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.sparaUnderlag( DUMMY_DATA, producentMetadata, PREFIX )
        );

        verify( slussenHttpClient ).sparaDataleverans( any(), any() );
        assertEquals( slussenError, thrown );
    }

    @Test
    void sparaUnderlag_invalidJsonThrows()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        assertThrows(
                MimerKlientException.class,
                () -> facade.sparaUnderlag( INTE_OK_JSON, producentMetadata )
        );
    }

    @Test
    void sparaUnderlag_transformerError()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        MimerKlientException ex = new MimerKlientException( "BOOM" );

        when( dataTransformer.toDataleveransV2Request( any(), any(), any() ) )
                .thenThrow( ex );

        assertThrows(
                MimerKlientException.class,
                () -> facade.sparaUnderlag( DUMMY_DATA, producentMetadata )
        );
    }

    /* === Getters ===*/

    @Test
    void listaLeveranserNoParams_successful()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        ListaLeveransRespons result = facade.listaLeveranser( konsumentMetadata );
        verify( slussenHttpClient ).listaDataleveranser( any(), any() );
        assertEquals( listaRespons, result );
    }
    @Test
    void listaLeveranserWithParams_successful()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        ListaLeveransRespons result = facade.listaLeveranser( konsumentMetadata, QueryParametrar.create().korrelationsId( KORRELATIONS_ID ) );
        verify( slussenHttpClient ).listaDataleveranser( any(), any() );
        assertEquals( listaRespons, result );
    }

    @Test
    void listaLeveranser_serverError()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        MimerKlientException serverError = new MimerKlientException( "BOOM" );

        when( slussenHttpClient.listaDataleveranser( any(), any() ) )
                .thenThrow( serverError );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.listaLeveranser( konsumentMetadata, QueryParametrar.create().korrelationsId( KORRELATIONS_ID ) )
        );

        verify( slussenHttpClient ).listaDataleveranser( any(), any() );
        assertEquals( serverError, thrown );
    }

    /* === hamtaDataleveransMedId() ===*/

    @Test
    void hamtaLeveransMedId_successful()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        GetLeveransRespons result = facade.hamtaLeverans( konsumentMetadata, DUMMY_UUID.toString() );
        verify( slussenHttpClient ).hamtaDataleveranserMedId( any(), any() );
        assertEquals( leveransRespons, result );
    }

    @Test
    void hamtaLeveransByUuid_serverError()
    {
        MimerFacade facade = new MimerFacade( slussenHttpClient, dataTransformer );

        MimerKlientException serverError = new MimerKlientException( "BOOM" );

        when( slussenHttpClient.hamtaDataleveranserMedId( any(), any() ) )
                .thenThrow( serverError );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.hamtaLeverans( konsumentMetadata, DUMMY_UUID.toString() )
        );

        verify( slussenHttpClient ).hamtaDataleveranserMedId( any(), any() );
        assertEquals( serverError, thrown );
    }
}
