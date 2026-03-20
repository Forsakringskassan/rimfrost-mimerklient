package se.fk.mimer.model;

import io.smallrye.common.constraint.Nullable;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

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
@NoArgsConstructor( force = true )
@Accessors( chain = true )
@EqualsAndHashCode( callSuper = true )
@Getter
@Setter
public class ProducentMetadata extends Metadata
{
    @Builder
    public ProducentMetadata(
            String avsandare, String kortnr, UUID breadcrumbId,
            String producent, String publicerare, @Nullable String korrelationsId
    )
    {
        super( avsandare, kortnr, breadcrumbId );
        this.producent = producent;
        this.publicerare = publicerare;
        this.korrelationsId = korrelationsId;
    }

    @NotBlank
    private String producent;

    @NotBlank
    private String publicerare;

    @Nullable
    private String korrelationsId;  //optional
}
