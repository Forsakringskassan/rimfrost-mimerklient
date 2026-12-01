package model;

import org.junit.jupiter.api.Test;
import se.fk.mimer.model.dto.GetLeveransRespons;
import se.fk.mimer.model.dto.LeveransDetaljer;
import se.fk.mimer.model.dto.ListaLeveransRespons;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DtoTest
{
    private static final String LEVERANS_ID = "123";
    private static final OffsetDateTime MOTTAGEN = OffsetDateTime.now();
    private static final Integer STORLEK = 1024;
    private static final String KORRELATIONS_ID = "321";
    private static final String DATA = "333";
    private static final String OBJEKTNYCKEL = "222";
    private static final String URL = "111";
    private static final ZonedDateTime ZDT = ZonedDateTime.now();

    @Test
    void getLeveransResponse_initializes()
    {
        var res = new GetLeveransRespons( LEVERANS_ID, MOTTAGEN, STORLEK, KORRELATIONS_ID, DATA );
        assertNotNull( res );
        assertEquals( LEVERANS_ID, res.leveransId() );
        assertEquals( MOTTAGEN, res.mottagen() );
        assertEquals( STORLEK, res.storlek() );
        assertEquals( KORRELATIONS_ID, res.korrelationsId() );
        assertEquals( DATA, res.data() );
    }

    @Test
    void leveransDetaljer_initializes()
    {
        var res = new LeveransDetaljer( LEVERANS_ID, MOTTAGEN, STORLEK, KORRELATIONS_ID, OBJEKTNYCKEL, URL );
        assertNotNull( res );
        assertEquals( LEVERANS_ID, res.leveransId() );
        assertEquals( MOTTAGEN, res.mottagen() );
        assertEquals( STORLEK, res.storlek() );
        assertEquals( KORRELATIONS_ID, res.korrelationsId() );
        assertEquals( OBJEKTNYCKEL, res.objektnyckel() );
        assertEquals( URL, res.url() );
    }

    @Test
    void listaLeveransRespons_initializes()
    {
        var res = new ListaLeveransRespons(
                List.of(
                new LeveransDetaljer( LEVERANS_ID, MOTTAGEN, STORLEK, KORRELATIONS_ID, OBJEKTNYCKEL, URL ),
                new LeveransDetaljer( LEVERANS_ID, MOTTAGEN, STORLEK, KORRELATIONS_ID, OBJEKTNYCKEL, URL ),
                new LeveransDetaljer( LEVERANS_ID, MOTTAGEN, STORLEK, KORRELATIONS_ID, OBJEKTNYCKEL, URL )
                )
        );
        assertNotNull( res );
        assertEquals( 3, res.leveranser().size() );
    }
}
