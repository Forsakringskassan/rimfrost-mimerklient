package se.fk.rdl.mimerklient.models.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import se.fk.rdl.mimerklient.models.FysiskPerson;

public class FysiskPersonValidator implements ConstraintValidator<ValidFysiskPerson, FysiskPerson>
{
    @Override
    public boolean isValid( FysiskPerson person, ConstraintValidatorContext context )
    {
        return !( person.getPersonnummer() == null && person.getKundid() == null );
    }
}
