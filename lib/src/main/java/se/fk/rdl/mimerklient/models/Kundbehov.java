package se.fk.rdl.mimerklient.models;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.deser.std.UUIDDeserializer;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import se.fk.rdl.mimerklient.models.deserializers.ZonedDateTimeDeserializer;

import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@NoArgsConstructor( force = true )
@Accessors( chain = true )
@EqualsAndHashCode
@Setter
@Builder
public class Kundbehov implements DataObject
{
    @JsonDeserialize( using = UUIDDeserializer.class )
    @NotNull( message = "Kundbehov must have id" )
    private UUID id;

    @Nullable
    private String kundbehovsstatus;

    @Nullable
    private String avsikt;

    @Nullable
    private String andringsorsak;

    @JsonDeserialize( using = ZonedDateTimeDeserializer.class )
    @Nullable
    private ZonedDateTime kundbehovsdatum;

    @Nullable
    private Period period;

    //TODO: this is not currently an unique reference which is why this will be nullable
    @Nullable
    private String avserErbjudande;

    @Getter
    private List<RollIKundbehov> roller;

    @NotNull( message = "Beslut must have a version" )
    private int version;

    public Kundbehov( UUID id, String kundbehovsstatus, String avsikt, String andringsorsak,
                      ZonedDateTime kundbehovsdatum, Period period, String avserErbjudande,
                      List<RollIKundbehov> roller, int version )
    {
        this.id = id;
        this.kundbehovsstatus = kundbehovsstatus;
        this.avsikt = avsikt;
        this.andringsorsak = andringsorsak;
        this.kundbehovsdatum = kundbehovsdatum;
        this.period = period;
        this.avserErbjudande = avserErbjudande;
        this.roller = Optional.ofNullable( roller ).orElse( Collections.emptyList() );
        this.version = version;
    }

    @Nullable
    public Optional<String> getKundbehovsstatus()
    {
        return Optional.ofNullable( kundbehovsstatus );
    }

    @Nullable
    public Optional<String> getAvsikt()
    {
        return Optional.ofNullable( avsikt );
    }

    @Nullable
    public Optional<ZonedDateTime> getKundbehovsdatum()
    {
        return Optional.ofNullable( kundbehovsdatum );
    }

    @Nullable
    public Optional<Period> getPeriod()
    {
        return Optional.ofNullable( period );
    }

    @Nullable
    public Optional<String> getAvserErbjudande()
    {
        return Optional.ofNullable( avserErbjudande );
    }

    public Optional<String> getAndringsorsak()
    {
        return Optional.ofNullable( andringsorsak );
    }

    @Override
    public UUID getId()
    {
        return id;
    }

    @Override
    public int getVersion()
    {
        return version;
    }
}
