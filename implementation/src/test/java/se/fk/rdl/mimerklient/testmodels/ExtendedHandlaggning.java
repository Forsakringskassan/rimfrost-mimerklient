package se.fk.rdl.mimerklient.testmodels;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;

@AllArgsConstructor
@NoArgsConstructor( force = true )
@Accessors( chain = true )
@Getter
@Setter
public class ExtendedHandlaggning extends Handlaggning
{
    private String extendedStringField;
    private int extendedIntField;
    private boolean extendedBoolField;
}
