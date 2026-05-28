package se.fk.rdl.mimerklient.utils;

import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.referensdata.forman.AnknytandeSakfragetyper;
import se.fk.mimer.datamodel.referensdata.forman.BerattigadeSakfragetyper;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetypkategorier;
import se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr.Bsptyper;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static se.fk.rdl.mimerklient.model.Referensdata.INGANG_OKAND;
import static se.fk.rdl.mimerklient.model.Referensdata.PRODUKT_OKAND;

public class BidragssparrMapper
{
    public BidragssparrMapper(){}

    public List<Sakfragetyp> createSakfragetyperBasedOnBsptyp( Bsptyper bsptyp )
    {
        List<Sakfragetyp> sakfragetyper = new ArrayList<>();
        switch( bsptyp )
        {
            case AKTIVITETS_ERSATTNING ->
            {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.AKTIVITETSERSATTNING_I_FORM_AV_GARANTIERSATTNING_OCH_INKOMSTRELATERAD_AKTIVITETSERSATTNING ));
            }
            case ARBETSHJALPMEDEL -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ARBETSHJALPMEDEL ));
            }
            case ARBETSSKADE_ERSATTNING -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ARBETSSKADELIVRANTA ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ARBETSSKADESJUKPENNING_FOR_KARENSDAGAR ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ERSATTNING_FOR_TANDVARD ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SARSKILDA_HJALPMEDEL ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKVARD_UTOMLANDS ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKVARD_I_SVERIGE ));
            }
            case ASSISTANS_ERSATTNING -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ASSISTANSERSATTNING ));
            }
            case BARNBIDRAG -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ALLMANT_BARNBIDRAG ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.FORLANGT_BARNBIDRAG ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.FLERBARNSTILLAGG ));
            }
            case BILSTOD -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.GRUNDBIDRAG ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ANSKAFFNINGSBIDRAG ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.TILLAGGSBIDRAG ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ANPASSNINGSBIDRAG ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.KORKORTSUTBILDNING ));
            }
            case BOENDETILLAGG -> {}
            case BOSTADSBIDRAG -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SLUTLIG_BOSTADSBIDRAG ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.PRELIMINART_BOSTADSBIDRAG ));
            }
            case BOSTADSTILLAGG -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.BOSTADSTILLAGG ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SARSKILT_BOSTADSTILLAGG ));
            }
            case FORALDRAPENNING -> {}
            case GRAVIDITETSPENNING -> {}
            case MERKOSTNADSERSATTNING -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.MERKOSTNADSERSATTNING ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.MERKOSTNADSERSATTNING_MED_GARANTINIVA ));
            }
            case NARSTAENDEPENNING -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.NARSTAENDPENNING ));
            }
            case OMVARDNADSBIDRAG -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.OMVARDNADSBIDRAG ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.FERIEOMVARDNADSBIDRAG ));
            }
            case SJUKERSATTNING -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKERSATTNING_I_FORM_AV_GARANTIERSATTNING_OCH_INKOMSTRELATERAD_SJUKERSATTNING ));
            }
            case SMITTBARARERSATTNING -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SMITTBARARPENNING_OCH_RESEKOSTNADSERSATTNING_TILL_SMITTBARARE ));
            }
            case STATLIGT_PERSONSKADESKYDD -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.LIVRANTA ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.KOSTNADER_FOR_LAKARVARD ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKVARD_I_SVERIGE ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ARBETSSKADESJUKPENNING_FOR_KARENSDAGAR ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ERSATTNING_FOR_TANDVARD ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SARSKILDA_HJALPMEDEL ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKVARD_UTOMLANDS ));
            }
            case TILLFALLIG_FORALDRAPENNING -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.TILLFALLIG_FORALDRAPENNING ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.PAPPADAGAR ));
            }
            case UNDERHALLSSTOD -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.UNDERHALLSSTOD ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.FORLANGT_UNDERHALLSSTOD ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.UTFYLLNADSBIDRAG ));
            }
            case REHABILITETSERSATTNING -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.REHABILITERINGSPENNING ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SARSKILT_BIDRAG ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.REHABILITETSPENNING_TILL_SJOMAN_OCH_ARBETSGIVARINTRADE ));
            }
            case REHABILITETSPENNING_I_SARSKILDA_FALL -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.REHABILITERINGSPENNING_I_SARSKILDA_FALL ));
            }
            case REHABILITETSPENNING_FRAN_ARBETSSKADE_FORSAKRINGEN -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.REHABILITERINGSPENNING_FRAN_ARBETSSKADEFORSAKRINGEN ));
            }
            case BSP_PARAGRAF_27_SJUKPENNING -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKPENNING ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKPENNING_I_FOREBYGGANDE_SYFTE ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ERSATTNING_FOR_ARBETSRESOR_ISTALLET_FOR_SJUKPENNING ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKPENNING_TILL_SJOMAN_OCH_ARBETSGIVARINTRADE ));
            }
            case SJUKPENNING_I_SARSKILDA_FALL -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKPENNING_I_SARSKILDA_FALL ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKPENNING_I_SARSKILDA_FALL_I_FOREBYGGANDE_SYFTE ));
            }
            case SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ARBETSSKADESJUKPENNING_FOR_STUDERANDE ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SARSKILD_SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET ));
            }
            case SJUKPENNING_FRAN_ARBETSSKADEFORSAKRINGEN -> {
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.SJUKPENNING_FRAN_ARBETSSKADEFORSAKRINGEN ));
                sakfragetyper.add(createSakfragetyp( BerattigadeSakfragetyper.ARBETSSKADESJUKPENNING_FOR_STUDERANDE ));
            }
        }
        return sakfragetyper;
    }

    private Sakfragetyp createSakfragetyp( BerattigadeSakfragetyper berattigadeSakfragetyper )
    {
        return Sakfragetyp.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .berattigadSakfragetyp( berattigadeSakfragetyper )
                .anknytandeSakfragetyp( AnknytandeSakfragetyper.BIDRAGSSPARR )
                .sakfragetypkategori( Sakfragetypkategorier.ATGARD )
                .tillhorProdukt( List.of( PRODUKT_OKAND ) )
                .initierasAvIngangar( List.of( INGANG_OKAND ) )
                .beskrivning( "unknown" )
                .build();
    }
}
