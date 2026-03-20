package se.fk.rdl.mimerklient.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.codec.v1.api.Codec;
import se.fk.mimer.codec.v1.dto.Dataleverans;
import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.v1.person.EnskildNaringsidkare;
import se.fk.mimer.datamodel.v1.person.FysiskPerson;
import se.fk.mimer.datamodel.v1.produkt.RollIProdukt;
import se.fk.mimer.datamodel.v1.referensdata.produkt.Produktroller;
import se.fk.mimer.datamodel.v1.referensdata.yrkande.YrkandeStatus;
import se.fk.mimer.datamodel.v1.yrkande.RollIYrkande;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.factory.DataTransformerFactory;
import se.fk.rdl.mimerklient.testmodels.ExtendedHandlaggning;
import se.fk.rdl.mimerklient.testmodels.ExtendedYrkande;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.ENCODE_DELIVERY_ERROR;

@MockitoSettings( strictness = Strictness.LENIENT )
@ExtendWith( MockitoExtension.class )
class DataTransformerTest
{
    private static final DataTransformer dataTransformer = DataTransformerFactory.defaultTransformer();

    /* toYrkande() */

    @Test
    void toYrkande_successful()
    {
        UUID id = UUID.randomUUID();
        YrkandeStatus status = YrkandeStatus.YRKAT;

        ExtendedYrkande extendedYrkande = new ExtendedYrkande( "test", 123, false );
        extendedYrkande.setId( id );
        extendedYrkande.setYrkandeStatus( status );
        extendedYrkande.setPersoner( List.of(
                        new FysiskPerson(
                                UUID.randomUUID(),
                                UUID.randomUUID().toString(),
                                1,
                                "12312412312",
                                new RollIProdukt( UUID.randomUUID(), 1, "kundid", UUID.randomUUID(),
                                        Produktroller.PRODUKTAGARE ),
                                new EnskildNaringsidkare(),
                                Map.of( UUID.randomUUID(), new RollIYrkande() )
                        )
                )
        );

        Yrkande result = dataTransformer.toYrkande( extendedYrkande );

        assertNotNull( result );
        assertEquals( id, result.getId() );
        assertEquals( status, result.getYrkandeStatus().orElseThrow() );

        assertEquals( Yrkande.class, result.getClass() );
        assertNotEquals( ExtendedYrkande.class, result.getClass() );
    }

    /* toHandlaggning() */

    @Test
    void toHandlaggning_successful()
    {
        UUID id = UUID.randomUUID();

        ExtendedHandlaggning extendedHandlaggning = new ExtendedHandlaggning( "test", 123, false );
        extendedHandlaggning.setId( id );
        extendedHandlaggning.setArendeId( id.toString() );

        Handlaggning result = dataTransformer.toHandlaggning( extendedHandlaggning );

        assertNotNull( result );
        assertEquals( id, result.getId() );
        assertEquals( id.toString(), result.getArendeId().orElseThrow() );

        assertEquals( Handlaggning.class, result.getClass() );
        assertNotEquals( ExtendedHandlaggning.class, result.getClass() );
    }

    /* toDataleverans() */

    @Test
    void toDataleverans_successful()
    {
        UUID id = UUID.randomUUID();

        ExtendedYrkande extendedYrkande = new ExtendedYrkande( "test", 123, false );
        Yrkande yrkande = dataTransformer.toYrkande( extendedYrkande );

        ProducentMetadata metadata = new ProducentMetadata();
        metadata.setPublicerare( "abc" );
        metadata.setProducent( "abc" );
        metadata.setBreadcrumbId( id );
        metadata.setKorrelationsId( id.toString() );

        Dataleverans actual = dataTransformer.toDataLeverans( yrkande, extendedYrkande, metadata );

        //Validate metadata
        assertEquals( "abc", actual.getMetadata().getProducentId() );
        assertEquals( "abc", actual.getMetadata().getPublicerareId() );
        assertEquals( id.toString(), actual.getMetadata().getBreadcrumbId() );
        assertEquals( id.toString(), actual.getMetadata().getKorrelationsId() );

        assertNotNull( actual.getPayload() );
        assertNotEquals( "", actual.getPayload() );

        assertNotEquals( "", actual.getContentType() );
        assertNotEquals( "", actual.getPayloadEncoding() );
        assertNotEquals( "", actual.getTransportVersion() );
    }

    @Test
    void toDataleverans_throws()
    {
        Codec codec = mock( Codec.class );
        DataTransformer transformer = new DataTransformer( codec );

        ExtendedYrkande extendedYrkande = new ExtendedYrkande( "test", 123, false );
        Yrkande yrkande = dataTransformer.toYrkande( extendedYrkande );
        ProducentMetadata metadata = new ProducentMetadata();
        metadata.setPublicerare( "abc" );
        metadata.setProducent( "abc" );
        metadata.setBreadcrumbId( UUID.randomUUID() );
        metadata.setKorrelationsId( UUID.randomUUID().toString() );

        when( codec.encode( any() ) )
                .thenThrow( new IllegalArgumentException( "BOOM!" ) );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> transformer.toDataLeverans( yrkande, extendedYrkande, metadata )
        );

        assertTrue( ex.getMessage().contains( ENCODE_DELIVERY_ERROR ) );
    }

}
