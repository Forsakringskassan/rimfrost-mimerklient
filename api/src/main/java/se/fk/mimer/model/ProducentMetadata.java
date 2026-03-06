package se.fk.mimer.model;

import io.smallrye.common.constraint.NotNull;
import io.smallrye.common.constraint.Nullable;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

/**
 * Används vid dataleveranser och används som metadata kring leveransen.
 * <p>
 *
 * producentId   Vem/vilket system har producerat datan, typsikt delsystemsförkortning (SJP/UFR/BOB/EXA).
 * <p>
 * publicerareId Beskriver vilken tjänst som har publicerat datan till Mimer.
 * <p>
 * breadcrumbId används för att få spårbarhet genom hela anropsflödet.
 * <p>
 * korrelationsId är ett valfritt ID som man vill kunna använda för att identifiera sin dataleverans.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProducentMetadata
{
    @NotBlank
    private String producentId;

    @NotBlank
    private String publicerareId;

    @NotNull
    private UUID breadcrumbId;

    @Nullable
    private String korrelationsId;  //optional
}
