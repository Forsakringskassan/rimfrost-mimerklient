package se.fk.rdl.mimerklient.facade;

import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.codec.v1.dto.Dataleverans;
import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.fixtures.Fixtures;
import se.fk.rdl.mimerklient.utils.DataTransformer;
import se.fk.rdl.slussen.api.inreloop.DataleveransApi;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.wildfly.common.Assert.assertTrue;
import static se.fk.rdl.mimerklient.fixtures.Fixtures.DUMMY_UUID;
import static se.fk.rdl.mimerklient.fixtures.Fixtures.KORRELATIONS_ID;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.DATALEVERANS_RESPONSE_PARSE_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.DELIVERY_TRANSPORT_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.FETCH_ERROR;

@MockitoSettings( strictness = Strictness.LENIENT )
@ExtendWith( MockitoExtension.class )
class MimerFacadeTest
{
    @Mock
    private static DataleveransApi dataleveransApi;
    @Mock
    private static DataTransformer dataTransformer;

    private static final ProducentMetadata producentMetadata = Fixtures.createProducentmetadata();
    private static final KonsumentMetadata konsumentMetadata = Fixtures.createKonsumentMetadata();
    private static final Yrkande yrkande = Fixtures.createYrkande();
    private static final Handlaggning handlaggning = Fixtures.createHandlaggning();
    private static final Dataleverans DATALEVERANS = Fixtures.createDataleverans();

    private static final String FETCH_BODY = """
            {
                 "data": {
                     "test": "ThisIsData"
                 },
                 "rawData": {
                    "test": "ThisIsRawData"
                 }
            }
            """;

    @BeforeEach
    void setUp()
    {
        MockitoAnnotations.openMocks( this );

        when( dataTransformer.toDataLeverans( any(), any(), any() ) )
                .thenReturn( DATALEVERANS );

        when( dataTransformer.toHandlaggning( any( Handlaggning.class ) ) )
                .thenReturn( handlaggning );

        when( dataTransformer.toYrkande( any( Yrkande.class ) ) )
                .thenReturn( yrkande );

        when( dataTransformer.toRawDataUtf8String( any( byte[].class ) ) )
                .thenReturn( FETCH_BODY );

        when( dataTransformer.toByteArrayFromStringList( any( List.class ) ) )
                .thenReturn( List.of(FETCH_BODY, FETCH_BODY, FETCH_BODY ) );

        when( dataleveransApi.processYrkandeDataleverans( anyString(), anyString(), anyString(), any() ) )
                .thenReturn(
                        Uni.createFrom().item(
                                Response.accepted().entity(
                                        Fixtures.createDataleveransRespons()
                                ).build()
                        )
                );

        when( dataleveransApi.processHandlaggningDataleverans( anyString(), anyString(), anyString(), any() ) )
                .thenReturn(
                        Uni.createFrom().item(
                                Response.accepted().entity(
                                        Fixtures.createDataleveransRespons()
                                ).build()
                        )
                );

        when( dataleveransApi.getDataleveransByKorrelationId( any(), any(), any(), any(), any() ) )
                .thenReturn(
                        Uni.createFrom().item(
                                Response.ok().entity( List.of( FETCH_BODY.getBytes(), FETCH_BODY.getBytes(), FETCH_BODY.getBytes() ) ).build()
                        )
                );
        when( dataleveransApi.getDataDeliveryFromS3( any(), any(), any(), any(), any() ) )
                .thenReturn(
                        Uni.createFrom().item(
                                Response.ok().entity( FETCH_BODY.getBytes() ).build()
                        )
                );
    }

    @Test
    void clientIsNotNull()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );
        assertNotNull( facade );
    }

    /* === sparaYrkande() === */

    @Test
    void sparaYrkande_successful()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );

        UUID result = facade.sparaYrkande( yrkande, producentMetadata );
        verify( dataleveransApi ).processYrkandeDataleverans( any(), any(), any(), any() );
        assertEquals( DUMMY_UUID, result );
    }

    @Test
    void sparaYrkande_serverError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );

        RuntimeException slussenError = new RuntimeException( "BOOM" );

        when( dataleveransApi.processYrkandeDataleverans( any(), any(), any(), any() ) )
                .thenReturn( Uni.createFrom().failure( slussenError ) );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.sparaYrkande( yrkande, producentMetadata )
        );

        verify( dataleveransApi ).processYrkandeDataleverans( any(), any(), any(), any() );
        assertTrue( thrown.getMessage().contains( DELIVERY_TRANSPORT_ERROR ) );
        assertEquals( slussenError, thrown.getCause() );
    }

    @Test
    void sparaYrkande_parseError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );

        when( dataleveransApi.processYrkandeDataleverans( anyString(), anyString(), anyString(), any() ) )
                .thenReturn(
                        Uni.createFrom().item(
                                Response.accepted().entity(
                                        """
                                                {"this-will": "throw-error"}
                                                """
                                ).build()
                        )
                );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.sparaYrkande( yrkande, producentMetadata )
        );

        verify( dataleveransApi ).processYrkandeDataleverans( any(), any(), any(), any() );
        assertTrue( thrown.getMessage().contains( DATALEVERANS_RESPONSE_PARSE_ERROR ) );
    }

    @Test
    void sparaYrkande_transformerError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );


        MimerKlientException ex = new MimerKlientException( "BOOM" );

        when( dataTransformer.toDataLeverans( any(), any(), any() ) )
                .thenThrow( ex );

        assertThrows(
                MimerKlientException.class,
                () -> facade.sparaYrkande( yrkande, producentMetadata )
        );
    }

    /* === sparaHandlaggning() === */

    @Test
    void sparaHandlaggning_successful()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );

        UUID result = facade.sparaHandlaggning( handlaggning, producentMetadata );
        verify( dataleveransApi ).processHandlaggningDataleverans( any(), any(), any(), any() );
        assertEquals( DUMMY_UUID, result );
    }

    @Test
    void sparaHandlaggning_serverError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );

        RuntimeException slussenError = new RuntimeException( "BOOM" );

        when( dataleveransApi.processHandlaggningDataleverans( any(), any(), any(), any() ) )
                .thenReturn( Uni.createFrom().failure( slussenError ) );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.sparaHandlaggning( handlaggning, producentMetadata )
        );

        verify( dataleveransApi ).processHandlaggningDataleverans( any(), any(), any(), any() );
        assertTrue( thrown.getMessage().contains( DELIVERY_TRANSPORT_ERROR ) );
        assertEquals( slussenError, thrown.getCause() );
    }

    @Test
    void sparaHandlaggning_parseError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );

        when( dataleveransApi.processHandlaggningDataleverans( anyString(), anyString(), anyString(), any() ) )
                .thenReturn(
                        Uni.createFrom().item(
                                Response.accepted().entity(
                                        """
                                                {"this-will": "throw-error"}
                                                """
                                ).build()
                        )
                );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.sparaHandlaggning( handlaggning, producentMetadata )
        );

        verify( dataleveransApi ).processHandlaggningDataleverans( any(), any(), any(), any() );
        assertTrue( thrown.getMessage().contains( DATALEVERANS_RESPONSE_PARSE_ERROR ) );
    }

    @Test
    void sparaHandlaggning_transformerError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );

        MimerKlientException ex = new MimerKlientException( "BOOM" );

        when( dataTransformer.toDataLeverans( any(), any(), any() ) )
                .thenThrow( ex );

        assertThrows(
                MimerKlientException.class,
                () -> facade.sparaHandlaggning( handlaggning, producentMetadata )
        );
    }

    /* === hamtaLeveransByKorrelationsId() === */

    @Test
    void hamtaLeveransByKorrelationsId_successful()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );

        List<String> result = facade.hamtaLeveransByKorrelationsId( KORRELATIONS_ID, konsumentMetadata );
        verify( dataleveransApi ).getDataleveransByKorrelationId( any(), any(), any(), any(), any() );
        assertEquals(3, result.size() );
        assertEquals( FETCH_BODY, result.get(0) );
        assertEquals( FETCH_BODY, result.get(1) );
        assertEquals( FETCH_BODY, result.get(2) );
    }

    @Test
    void hamtaLeveransByKorrelationsId_serverError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );

        RuntimeException serverError = new RuntimeException( "BOOM" );

        when( dataleveransApi.getDataleveransByKorrelationId( any(), any(), any(), any(), any() ) )
                .thenReturn( Uni.createFrom().failure( serverError ) );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.hamtaLeveransByKorrelationsId( KORRELATIONS_ID, konsumentMetadata )
        );

        verify( dataleveransApi ).getDataleveransByKorrelationId( any(), any(), any(), any(), any() );
        assertTrue( thrown.getMessage().contains( FETCH_ERROR ) );
        assertEquals( serverError, thrown.getCause() );
    }

    /* === hamtaLeveransByUuid() === */

    @Test
    void hamtaLeveransByUuid_successful()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );

        String result = facade.hamtaLeveransByUuid( DUMMY_UUID, konsumentMetadata );
        verify( dataleveransApi ).getDataDeliveryFromS3( any(), any(), any(), any(), any() );
        assertEquals( FETCH_BODY, result );
    }

    @Test
    void hamtaLeveransByUuid_serverError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, dataTransformer );

        RuntimeException serverError = new RuntimeException( "BOOM" );

        when( dataleveransApi.getDataDeliveryFromS3( any(), any(), any(), any(), any() ) )
                .thenReturn( Uni.createFrom().failure( serverError ) );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.hamtaLeveransByUuid( DUMMY_UUID, konsumentMetadata )
        );

        verify( dataleveransApi ).getDataDeliveryFromS3( any(), any(), any(), any(), any() );
        assertTrue( thrown.getMessage().contains( FETCH_ERROR ) );
        assertEquals( serverError, thrown.getCause() );
    }
}