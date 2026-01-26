package se.fk.rdl.mimerklient.models.metadata;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.ZonedDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LeveransMetadata {
    //Leverans
    @NotNull
    private String producent;

    @NotNull
    private String publicerare;

    @NotNull
    private String beskrivning;

    @NotNull
    private ZonedDateTime leveransDatum;

    @NotNull
    private UUID breadcrumbId;

    @Nullable
    private ZonedDateTime gallringsDatum;  //optional

    @Nullable
    private String korrelationsId;  //optional

    //Uttag
    private String konsument;
}
