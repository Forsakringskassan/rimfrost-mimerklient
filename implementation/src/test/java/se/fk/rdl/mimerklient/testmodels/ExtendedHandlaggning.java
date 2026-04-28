package se.fk.rdl.mimerklient.testmodels;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class ExtendedHandlaggning extends Handlaggning
{
    private String extendedStringField;
    private int extendedIntField;
    private boolean extendedBoolField;
}
