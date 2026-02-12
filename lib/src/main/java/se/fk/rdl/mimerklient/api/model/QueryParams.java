package se.fk.rdl.mimerklient.api.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import se.fk.mimer.producermodels.Period;

import java.util.Optional;

@AllArgsConstructor
@Getter
/**
 * Query parametrar som används för filtrering vid hämtning av data
 * <p>
 *
 * @param kundId ID't på kunden data ska hämtas för
 * @param resultatTyp Den resultattyp man är intresserad av att hämta (t.ex bidragsspärr)
 * @param period Perioden som datat ska hämtas utifrån
 */
public class QueryParams {

    @NotBlank
    String kundId;

    @NotBlank
    String resultatTyp;

    Period period;

    public Optional<Period> getPeriod(){
        return Optional.of(period);
    }

}
