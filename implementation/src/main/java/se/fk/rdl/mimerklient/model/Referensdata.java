package se.fk.rdl.mimerklient.model;

import se.fk.mimer.datamodel.organisation.JuridiskFormkod;
import se.fk.mimer.datamodel.organisation.Organisation;
import se.fk.mimer.datamodel.organisation.OrganisationsForm;
import se.fk.mimer.datamodel.organisation.OrganisationsIdentitet;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;
import se.fk.mimer.datamodel.produkt.Produkt;
import se.fk.mimer.datamodel.produkt.ingang.Ingang;
import se.fk.mimer.datamodel.referensdata.forman.Ingangstyper;
import se.fk.mimer.datamodel.referensdata.forman.Produkttyper;
import se.fk.mimer.datamodel.referensdata.organisation.JuridiskFormkodKoder;
import se.fk.mimer.datamodel.referensdata.organisation.OrganisationsFormkoder;
import se.fk.mimer.datamodel.referensdata.organisation.OrganisationsIdentitetsKoder;

import java.util.List;
import java.util.UUID;

public class Referensdata
{

    public static final UUID UUID_ORGANISATION_OKAND = UUID.fromString( "c2767be8-ba04-4f40-b824-2ecd5b5747bc" );
    public static final UUID UUID_ORGANISATIONS_FORM_OKAND = UUID.fromString( "a6d5d436-33c7-48ba-ade1-a4a0a1a72159" );
    public static final UUID UUID_ORGANISATIONS_IDENTITET_OKAND = UUID.fromString( "1a516252-e73f-4c4a-babb-3a000d9af658" );
    public static final UUID UUID_JURIDISK_FORM = UUID.fromString( "e73355f5-9b56-4a03-a42a-ae4cfc41634c" );
    public static final UUID UUID_ORGANISATIONSENHET_OKAND = UUID.fromString( "003d3d8c-4795-406c-97f2-2bd57269d834" );
    public static final UUID UUID_PRODUKT_OKAND = UUID.fromString( "7c7cabc5-775b-4212-845a-a37b1fdc0ae2" );
    public static final UUID UUID_INGANG_OKAND = UUID.fromString( "a16a4083-aa5f-48da-8881-82fd752ed4fc" );

    public static final Organisation ORGANISATION_OKAND = Organisation.builder()
            .id( UUID_ORGANISATION_OKAND )
            .version( 1 )
            .organisationsFormkod(
                    OrganisationsForm.builder()
                            .id( UUID_ORGANISATIONS_FORM_OKAND )
                            .version( 1 )
                            .kod(
                                    OrganisationsFormkoder.AB
                            )
                            .build()
            )
            .juridiskFormkod(
                    JuridiskFormkod.builder()
                            .id( UUID_JURIDISK_FORM )
                            .version( 1 )
                            .kod( JuridiskFormkodKoder.AKTIEBOLAG_OVRIGA_49 )
                            .build()
            )
            .organisationsIdentitetskod(
                    OrganisationsIdentitet.builder()
                            .id( UUID_ORGANISATIONS_IDENTITET_OKAND )
                            .version( 1 )
                            .kod( OrganisationsIdentitetsKoder.ORGANISATIONSNUMMER )
                            .varde( "111111-1111" )
                            .build()
            )
            .build();

    public static final Organisationsenhet ORGANISATIONSENHET_OKAND = Organisationsenhet.builder()
            .id( UUID_ORGANISATIONSENHET_OKAND )
            .version( 1 )
            .namn( "Okänd" )
            .kod( "okand" )
            .tillhorOrganisationsenhet(
                    null
            )
            .tillhorOrganisation(
                    ORGANISATION_OKAND
            )
            .build();

    public static final Produkt PRODUKT_OKAND = Produkt.builder()
            .id( UUID_PRODUKT_OKAND )
            .version( 1 )
            .produkttyp( Produkttyper.GEMENSAM )
            .produktnamn( "Okänd" )
            .beskrivning( "Okänd produkt" )
            .tillhorOrganisationsenhet(
                    ORGANISATIONSENHET_OKAND
            )
            .build();

    public static final Ingang INGANG_OKAND = Ingang.builder()
            .id( UUID_INGANG_OKAND )
            .version( 1 )
            .ingangstyp( Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING )
            .tillhorProdukt(
                    List.of(
                            PRODUKT_OKAND
                    )
            )
            .beskrivning( "Okänd ingång" )
            .build();
}
