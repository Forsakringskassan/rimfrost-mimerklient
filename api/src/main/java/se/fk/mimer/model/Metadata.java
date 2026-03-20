package se.fk.mimer.model;

import io.smallrye.common.constraint.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.UUID;

/**
 * Representerar metadata gällande mimeranrop.
 *
 * <p><strong>Obligatoriska fält:</strong>
 * <ul>
 *   <li>{@code avsandare} - Avsändare som motsvarar vem eller vart anropet har skickats ifrån.</li>
 *   <li>{@code kortnr} - Kortnr från den som skickat anropet (handläggarens kortnummer)</li>
 *   <li>{@code breadcrumbId} - Används för att få spårbarhet genom hela anropsflödet.</li>
 * </ul>
 *
 */
@NoArgsConstructor( force = true )
@Accessors( chain = true )
@Getter
@Setter
public abstract class Metadata
{
    protected Metadata( String avsandare, String kortnr, UUID breadcrumbId )
    {
        this.avsandare = avsandare;
        this.kortnr = kortnr;
        this.breadcrumbId = breadcrumbId;
    }

    @NotBlank
    private String avsandare;

    @NotBlank
    private String kortnr;

    @NotNull
    private UUID breadcrumbId;
}
