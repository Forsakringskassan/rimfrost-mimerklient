package se.fk.rdl.mimerklient.fixtures;

import se.fk.mimer.datamodel.v1.yrkande.roller.RollIYrkande;

import java.util.UUID;

import static se.fk.rdl.mimerklient.fixtures.PersonFixtures.createIdTyp;
import static se.fk.rdl.mimerklient.fixtures.PersonFixtures.createPerson;
import static se.fk.rdl.mimerklient.fixtures.YrkandeFixtures.createRollerIYrkande;

public class RollIYrkandeFixtures
{
    private RollIYrkandeFixtures() {}

    public static RollIYrkande valid()
    {
        return valid( UUID.randomUUID(), 1 );
    }

    public static RollIYrkande valid( UUID id, int version )
    {
        return RollIYrkande.builder()
                .id( UUID.randomUUID() )
                .individ( createIdTyp() )
                .yrkanderoll( createRollerIYrkande() )
                .avserYrkande( UUID.randomUUID() )
                .avserPersontyp( createPerson() )
                .build();
    }
}
