package se.fk.mimer.model;

import lombok.Getter;

import java.util.UUID;

/**
 * Representerar metadata gällande dataleveranser.
 *
 * <p><strong>Obligatoriska fält:</strong>
 * <ul>
 *   <li>{@code avsandare} - Avsändare som motsvarar vem eller vart anropet har skickats ifrån.</li>
 *   <li>{@code kortnr} - Kortnr från den som skickat anropet (handläggarens kortnummer)</li>
 *   <li>{@code breadcrumbId} - Används för att få spårbarhet genom hela anropsflödet.</li>
 *   <li>{@code producent} - Vem/vilket system har producerat datan, typsikt delsystemsförkortning (SJP/UFR/BOB/EXA)
 *   .</li>
 *   <li>{@code publicerare} - Beskriver vilken tjänst som har publicerat datan till Mimer.</li>
 * </ul>
 *
 * <p><strong>Frivilliga fält:</strong>
 * <ul>
 *   <li>{@code korrelationsId} - Valfritt ID som man vill kunna använda för att identifiera sin dataleverans</li>
 * </ul>
 *
 */

@Getter
public class ProducentMetadata extends Metadata
{
    public ProducentMetadata(
            String avsandare, String kortnr, UUID breadcrumbId,
            String producent, String publicerare, String korrelationsId
    )
    {
        super( avsandare, kortnr, breadcrumbId );
        this.producent = requireNonBlank( producent, "producent" );
        this.publicerare = requireNonBlank( publicerare, "publicerare" );
        this.korrelationsId = korrelationsId;
    }

    public ProducentMetadata(
            String avsandare, String kortnr, UUID breadcrumbId,
            String producent, String publicerare
    )
    {
        super( avsandare, kortnr, breadcrumbId );
        this.producent = requireNonBlank( producent, "producent" );
        this.publicerare = requireNonBlank( publicerare, "publicerare" );
        this.korrelationsId = null;
    }

    private final String producent;
    private final String publicerare;
    private final String korrelationsId;  //optional
}
