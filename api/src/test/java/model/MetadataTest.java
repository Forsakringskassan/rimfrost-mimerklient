package model;

import org.junit.jupiter.api.Test;
import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MetadataTest
{

    private static final String EXPECTED_AVSANDARE = "AVSANDARE";
    private static final String EXPECTED_KORTNR = "1234";
    private static final UUID EXPECTED_BREADCRUMBID = UUID.randomUUID();
    private static final String EXPECTED_PRODUCENT = "PRODUCENT";
    private static final String EXPECTED_PUBLICERARE = "PUBLICERARE";
    private static final String EXPECTED_KORRELATIONSID = UUID.randomUUID().toString();
    private static final String EXPECTED_KONSUMENT = "KONSUMENT";

    @Test
    void valid_producentmetadata_withKorrelationsId()
    {
        ProducentMetadata meta = assertDoesNotThrow(
                () -> new ProducentMetadata(
                        EXPECTED_AVSANDARE,
                        EXPECTED_KORTNR,
                        EXPECTED_BREADCRUMBID,
                        EXPECTED_PRODUCENT,
                        EXPECTED_PUBLICERARE,
                        EXPECTED_KORRELATIONSID
                )
        );
        assertEquals( EXPECTED_AVSANDARE, meta.getAvsandare() );
        assertEquals( EXPECTED_KORTNR, meta.getKortnr() );
        assertEquals( EXPECTED_BREADCRUMBID, meta.getBreadcrumbId() );
        assertEquals( EXPECTED_PRODUCENT, meta.getProducent() );
        assertEquals( EXPECTED_PUBLICERARE, meta.getPublicerare() );
        assertEquals( EXPECTED_KORRELATIONSID, meta.getKorrelationsId() );
    }

    @Test
    void valid_producentmetadata_noKorrelationsId()
    {
        ProducentMetadata meta = assertDoesNotThrow(
                () -> new ProducentMetadata(
                        EXPECTED_AVSANDARE,
                        EXPECTED_KORTNR,
                        EXPECTED_BREADCRUMBID,
                        EXPECTED_PRODUCENT,
                        EXPECTED_PUBLICERARE
                )
        );
        assertEquals( EXPECTED_AVSANDARE, meta.getAvsandare() );
        assertEquals( EXPECTED_KORTNR, meta.getKortnr() );
        assertEquals( EXPECTED_BREADCRUMBID, meta.getBreadcrumbId() );
        assertEquals( EXPECTED_PRODUCENT, meta.getProducent() );
        assertEquals( EXPECTED_PUBLICERARE, meta.getPublicerare() );
        assertNull( meta.getKorrelationsId() );
    }

    @Test
    void invalid_producentmetadata()
    {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new ProducentMetadata(
                        EXPECTED_AVSANDARE,
                        EXPECTED_KORTNR,
                        EXPECTED_BREADCRUMBID,
                        "",
                        "",
                        EXPECTED_KORRELATIONSID
                )
        );
        assertTrue( ex.getMessage().contains( "producent" ) );
    }

    @Test
    void valid_konsumentmetadata()
    {
        KonsumentMetadata meta = assertDoesNotThrow(
                () -> new KonsumentMetadata(
                        EXPECTED_AVSANDARE,
                        EXPECTED_KORTNR,
                        EXPECTED_BREADCRUMBID,
                        EXPECTED_KONSUMENT
                )
        );
        assertEquals( EXPECTED_AVSANDARE, meta.getAvsandare() );
        assertEquals( EXPECTED_KORTNR, meta.getKortnr() );
        assertEquals( EXPECTED_BREADCRUMBID, meta.getBreadcrumbId() );
        assertEquals( EXPECTED_KONSUMENT, meta.getKonsument() );
    }

    @Test
    void invalid_konsumentmetadata()
    {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new KonsumentMetadata(
                        EXPECTED_AVSANDARE,
                        EXPECTED_KORTNR,
                        EXPECTED_BREADCRUMBID,
                        ""
                )
        );
        assertTrue( ex.getMessage().contains( "konsument" ) );
    }

    @Test
    void missing_avsandare()
    {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new ProducentMetadata(
                        "",
                        EXPECTED_KORTNR,
                        EXPECTED_BREADCRUMBID,
                        EXPECTED_PRODUCENT,
                        EXPECTED_PUBLICERARE,
                        EXPECTED_KORRELATIONSID
                )
        );
        assertTrue( ex.getMessage().contains( "avsandare" ) );
    }

    @Test
    void missing_kortnr()
    {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new ProducentMetadata(
                        EXPECTED_AVSANDARE,
                        "",
                        EXPECTED_BREADCRUMBID,
                        EXPECTED_PRODUCENT,
                        EXPECTED_PUBLICERARE,
                        EXPECTED_KORRELATIONSID
                )
        );
        assertTrue( ex.getMessage().contains( "kortnr" ) );
    }

    @Test
    void missing_breadcrumbId()
    {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new ProducentMetadata(
                        EXPECTED_AVSANDARE,
                        EXPECTED_KORTNR,
                        null,
                        EXPECTED_PRODUCENT,
                        EXPECTED_PUBLICERARE,
                        EXPECTED_KORRELATIONSID
                )
        );
        assertTrue( ex.getMessage().contains( "breadcrumbId" ) );
    }

}
