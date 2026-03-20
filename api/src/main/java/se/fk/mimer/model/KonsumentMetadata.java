package se.fk.mimer.model;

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
 *   <li>{@code konsument} - Vem/vilket system konsumerar datan, typsikt delsystemsförkortning (SJP/UFR/BOB/EXA).</li>
 * </ul>
 *
 */
@NoArgsConstructor( force = true )
@Accessors( chain = true )
@EqualsAndHashCode( callSuper = true )
@Getter
@Setter
public class KonsumentMetadata extends Metadata
{
    @Builder
    public KonsumentMetadata(
            String avsandare, String kortnr, UUID breadcrumbId,
            String konsument
    )
    {
        super( avsandare, kortnr, breadcrumbId );
        this.konsument = konsument;
    }

    @NotBlank
    private String konsument;
}
