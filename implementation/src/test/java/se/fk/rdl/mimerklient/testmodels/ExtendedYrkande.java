package se.fk.rdl.mimerklient.testmodels;

import lombok.*;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;


@Jacksonized
@Getter
@Setter
@SuperBuilder
public class ExtendedYrkande extends Yrkande
{
    private String extendedStringField;
    private int extendedIntField;
    private boolean extendedBoolField;
}
