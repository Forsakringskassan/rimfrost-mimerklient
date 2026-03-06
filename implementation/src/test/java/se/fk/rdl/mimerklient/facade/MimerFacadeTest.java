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
import se.fk.mimer.codec.v1.api.Codec;
import se.fk.mimer.codec.v1.dto.Dataleverans;
import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.slussen.api.DataleveransApi;
import se.fk.rdl.slussen.model.DataleveransSvar;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.wildfly.common.Assert.assertTrue;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.DELIVERY_TRANSPORT_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.ENCODE_DELIVERY_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.FETCH_ERROR;

@MockitoSettings( strictness = Strictness.LENIENT )
@ExtendWith( MockitoExtension.class )
class MimerFacadeTest
{
    @Mock
    private static DataleveransApi dataleveransApi;
    @Mock
    private static Codec codec;

    private static final String KONSUMENT = "TestKonsument";
    private static final String KORRELATIONSID = "TestKorrelationsId-5";
    private static final UUID DUMMY_UUID = UUID.randomUUID();

    private ProducentMetadata producentMetadata;
    private Yrkande yrkande;
    private Handlaggning handlaggning;

    private static final Dataleverans DATALEVERANS = Dataleverans.builder().build();
    private static final String FETCH_BODY = """
            {"data":[],"radata":"{\\"key\\":\\"value\\"}","metadata":{"id":null,"correlationId":null,"created":null,"deliveryDate":null,"producer":null,"publisher":null,"dataObjects":null,"rdlAppVersion":null,"contactPoint":null,"description":null,"s3Reference":null,"purgeDate":null,"mediaType":null,"breadcrumbId":null},"validated":true}
            """;

    @BeforeEach
    void setUp()
    {
        MockitoAnnotations.openMocks( this );

        producentMetadata = new ProducentMetadata( "TestProducent", "TestPubliserare", UUID.randomUUID(),
                KORRELATIONSID );
        yrkande = new Yrkande();
        handlaggning = new Handlaggning();

        when( codec.encode( any() ) ).thenReturn( DATALEVERANS );
        when( dataleveransApi.processDataleverans( any(), any(), any(), any(), any(), any(), any(), any() ) )
                .thenReturn(
                        Uni.createFrom().item(
                                Response.accepted().entity(
                                        new DataleveransSvar(
                                                "http://this-is-a-dummy-url",
                                                "/dummy-endpoint",
                                                DUMMY_UUID
                                        )
                                ).build()
                        )
                );

        when( dataleveransApi.getDataleveransByKorrelationId( any(), any() ) )
                .thenReturn(
                        Uni.createFrom().item(
                                Response.ok().entity( FETCH_BODY ).build()
                        )
                );
        when( dataleveransApi.getDataDeliveryFromS3( any(), any() ) )
                .thenReturn(
                        Uni.createFrom().item(
                                Response.ok().entity( FETCH_BODY ).build()
                        )
                );
    }

    @Test
    void clientIsNotNull()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, codec );
        assertNotNull( facade );
    }

    /* === sparaYrkande() === */

    @Test
    void sparaYrkande_successful()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, codec );

        UUID result = facade.sparaYrkande( yrkande, producentMetadata );
        verify( dataleveransApi ).processDataleverans( any(), any(), any(), any(), any(), any(), any(), any() );
        assertEquals( DUMMY_UUID, result );
    }

    @Test
    void sparaYrkande_serverError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, codec );

        RuntimeException slussenError = new RuntimeException( "BOOM" );

        when( dataleveransApi.processDataleverans( any(), any(), any(), any(), any(), any(), any(), any() ) )
                .thenReturn( Uni.createFrom().failure( slussenError ) );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.sparaYrkande( yrkande, producentMetadata )
        );

        verify( dataleveransApi ).processDataleverans( any(), any(), any(), any(), any(), any(), any(), any() );
        assertTrue( thrown.getMessage().contains( DELIVERY_TRANSPORT_ERROR ) );
        assertEquals( slussenError, thrown.getCause() );
    }

    @Test
    void sparaYrkande_codecError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, codec );

        RuntimeException codecError = new RuntimeException( "BOOM" );

        when( codec.encode( any() ) )
                .thenThrow( codecError );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.sparaYrkande( yrkande, producentMetadata )
        );

        verify( codec ).encode( any() );
        assertTrue( thrown.getMessage().contains( ENCODE_DELIVERY_ERROR ) );
        assertEquals( codecError, thrown.getCause() );
    }

    /* === sparaHandlaggning() === */

    @Test
    void sparaHandlaggning_successful()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, codec );

        UUID result = facade.sparaHandlaggning( handlaggning, producentMetadata );
        verify( dataleveransApi ).processDataleverans( any(), any(), any(), any(), any(), any(), any(), any() );
        assertEquals( DUMMY_UUID, result );
    }

    @Test
    void sparaHandlaggning_serverError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, codec );

        RuntimeException slussenError = new RuntimeException( "BOOM" );

        when( dataleveransApi.processDataleverans( any(), any(), any(), any(), any(), any(), any(), any() ) )
                .thenReturn( Uni.createFrom().failure( slussenError ) );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.sparaHandlaggning( handlaggning, producentMetadata )
        );

        verify( dataleveransApi ).processDataleverans( any(), any(), any(), any(), any(), any(), any(), any() );
        assertTrue( thrown.getMessage().contains( DELIVERY_TRANSPORT_ERROR ) );
        assertEquals( slussenError, thrown.getCause() );
    }

    @Test
    void sparaHandlaggning_codecError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, codec );

        RuntimeException codecError = new RuntimeException( "BOOM" );

        when( codec.encode( any() ) )
                .thenThrow( codecError );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.sparaHandlaggning( handlaggning, producentMetadata )
        );

        verify( codec ).encode( any() );
        assertTrue( thrown.getMessage().contains( ENCODE_DELIVERY_ERROR ) );
        assertEquals( codecError, thrown.getCause() );
    }

    /* === hamtaLeveransByKorrelationsId() === */

    @Test
    void hamtaLeveransByKorrelationsId_successful()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, codec );

        String result = facade.hamtaLeveransByKorrelationsId( KONSUMENT, KORRELATIONSID );
        verify( dataleveransApi ).getDataleveransByKorrelationId( any(), any() );
        assertEquals( FETCH_BODY, result );
    }

    @Test
    void hamtaLeveransByKorrelationsId_serverError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, codec );

        RuntimeException serverError = new RuntimeException( "BOOM" );

        when( dataleveransApi.getDataleveransByKorrelationId( any(), any() ) )
                .thenReturn( Uni.createFrom().failure( serverError ) );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.hamtaLeveransByKorrelationsId( KONSUMENT, KORRELATIONSID )
        );

        verify( dataleveransApi ).getDataleveransByKorrelationId( any(), any() );
        assertTrue( thrown.getMessage().contains( FETCH_ERROR ) );
        assertEquals( serverError, thrown.getCause() );
    }

    /* === hamtaLeveransByUuid() === */

    @Test
    void hamtaLeveransByUuid_successful()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, codec );

        String result = facade.hamtaLeveransByUuid( KONSUMENT, DUMMY_UUID );
        verify( dataleveransApi ).getDataDeliveryFromS3( any(), any() );
        assertEquals( FETCH_BODY, result );
    }

    @Test
    void hamtaLeveransByUuid_serverError()
    {
        MimerFacade facade = new MimerFacade( dataleveransApi, codec );

        RuntimeException serverError = new RuntimeException( "BOOM" );

        when( dataleveransApi.getDataDeliveryFromS3( any(), any() ) )
                .thenReturn( Uni.createFrom().failure( serverError ) );

        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> facade.hamtaLeveransByUuid( KONSUMENT, DUMMY_UUID )
        );

        verify( dataleveransApi ).getDataDeliveryFromS3( any(), any() );
        assertTrue( thrown.getMessage().contains( FETCH_ERROR ) );
        assertEquals( serverError, thrown.getCause() );
    }
}