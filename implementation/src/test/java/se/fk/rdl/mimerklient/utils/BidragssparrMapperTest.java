package se.fk.rdl.mimerklient.utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.referensdata.forman.BerattigadeSakfragetyper;
import se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr.Bsptyper;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@MockitoSettings( strictness = Strictness.LENIENT )
@ExtendWith( MockitoExtension.class )
class BidragssparrMapperTest
{

    private final BidragssparrMapper bidragssparrMapper = new BidragssparrMapper();

    @Test
    void createSakfragetyperBasedOnBsptyp_AKTIVITETS_ERSATTNING()
    {
        Bsptyper bsptyp = Bsptyper.AKTIVITETS_ERSATTNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.AKTIVITETSERSATTNING_I_FORM_AV_GARANTIERSATTNING_OCH_INKOMSTRELATERAD_AKTIVITETSERSATTNING
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_ARBETSHJALPMEDEL()
    {
        Bsptyper bsptyp = Bsptyper.ARBETSHJALPMEDEL;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.ARBETSHJALPMEDEL
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_ARBETSSKADE_ERSATTNING()
    {
        Bsptyper bsptyp = Bsptyper.ARBETSSKADE_ERSATTNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.ARBETSSKADELIVRANTA,
                BerattigadeSakfragetyper.ARBETSSKADESJUKPENNING_FOR_KARENSDAGAR,
                BerattigadeSakfragetyper.ERSATTNING_FOR_TANDVARD,
                BerattigadeSakfragetyper.SARSKILDA_HJALPMEDEL,
                BerattigadeSakfragetyper.SJUKVARD_UTOMLANDS,
                BerattigadeSakfragetyper.SJUKVARD_I_SVERIGE
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_ASSISTANS_ERSATTNING()
    {
        Bsptyper bsptyp = Bsptyper.ASSISTANS_ERSATTNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.ASSISTANSERSATTNING
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_BARNBIDRAG()
    {
        Bsptyper bsptyp = Bsptyper.BARNBIDRAG;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.ALLMANT_BARNBIDRAG,
                BerattigadeSakfragetyper.FORLANGT_BARNBIDRAG,
                BerattigadeSakfragetyper.FLERBARNSTILLAGG
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_BILSTOD()
    {
        Bsptyper bsptyp = Bsptyper.BILSTOD;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.GRUNDBIDRAG,
                BerattigadeSakfragetyper.ANSKAFFNINGSBIDRAG,
                BerattigadeSakfragetyper.TILLAGGSBIDRAG,
                BerattigadeSakfragetyper.ANPASSNINGSBIDRAG,
                BerattigadeSakfragetyper.KORKORTSUTBILDNING
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_BOENDETILLAGG()
    {
        Bsptyper bsptyp = Bsptyper.BOENDETILLAGG;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_BOSTADSBIDRAG()
    {
        Bsptyper bsptyp = Bsptyper.BOSTADSBIDRAG;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.SLUTLIG_BOSTADSBIDRAG,
                BerattigadeSakfragetyper.PRELIMINART_BOSTADSBIDRAG
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_BOSTADSTILLAGG()
    {
        Bsptyper bsptyp = Bsptyper.BOSTADSTILLAGG;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.BOSTADSTILLAGG,
                BerattigadeSakfragetyper.SARSKILT_BOSTADSTILLAGG
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_FORALDRAPENNING()
    {
        Bsptyper bsptyp = Bsptyper.FORALDRAPENNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_GRAVIDITETSPENNING()
    {
        Bsptyper bsptyp = Bsptyper.GRAVIDITETSPENNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_MERKOSTNADSERSATTNING()
    {
        Bsptyper bsptyp = Bsptyper.MERKOSTNADSERSATTNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.MERKOSTNADSERSATTNING,
                BerattigadeSakfragetyper.MERKOSTNADSERSATTNING_MED_GARANTINIVA
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_NARSTAENDEPENNING()
    {
        Bsptyper bsptyp = Bsptyper.NARSTAENDEPENNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.NARSTAENDPENNING
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_OMVARDNADSBIDRAG()
    {
        Bsptyper bsptyp = Bsptyper.OMVARDNADSBIDRAG;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.OMVARDNADSBIDRAG,
                BerattigadeSakfragetyper.FERIEOMVARDNADSBIDRAG
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_SJUKERSATTNING()
    {
        Bsptyper bsptyp = Bsptyper.SJUKERSATTNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.SJUKERSATTNING_I_FORM_AV_GARANTIERSATTNING_OCH_INKOMSTRELATERAD_SJUKERSATTNING
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_SMITTBARARERSATTNING()
    {
        Bsptyper bsptyp = Bsptyper.SMITTBARARERSATTNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.SMITTBARARPENNING_OCH_RESEKOSTNADSERSATTNING_TILL_SMITTBARARE
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_STATLIGT_PERSONSKADESKYDD()
    {
        Bsptyper bsptyp = Bsptyper.STATLIGT_PERSONSKADESKYDD;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.LIVRANTA,
                BerattigadeSakfragetyper.KOSTNADER_FOR_LAKARVARD,
                BerattigadeSakfragetyper.SJUKVARD_I_SVERIGE,
                BerattigadeSakfragetyper.ARBETSSKADESJUKPENNING_FOR_KARENSDAGAR,
                BerattigadeSakfragetyper.ERSATTNING_FOR_TANDVARD,
                BerattigadeSakfragetyper.SARSKILDA_HJALPMEDEL,
                BerattigadeSakfragetyper.SJUKVARD_UTOMLANDS
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_TILLFALLIG_FORALDRAPENNING()
    {
        Bsptyper bsptyp = Bsptyper.TILLFALLIG_FORALDRAPENNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.TILLFALLIG_FORALDRAPENNING,
                BerattigadeSakfragetyper.PAPPADAGAR
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_UNDERHALLSSTOD()
    {
        Bsptyper bsptyp = Bsptyper.UNDERHALLSSTOD;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.UNDERHALLSSTOD,
                BerattigadeSakfragetyper.FORLANGT_UNDERHALLSSTOD,
                BerattigadeSakfragetyper.UTFYLLNADSBIDRAG
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_REHABILITETSERSATTNING()
    {
        Bsptyper bsptyp = Bsptyper.REHABILITETSERSATTNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.REHABILITERINGSPENNING,
                BerattigadeSakfragetyper.SARSKILT_BIDRAG,
                BerattigadeSakfragetyper.REHABILITETSPENNING_TILL_SJOMAN_OCH_ARBETSGIVARINTRADE
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_REHABILITETSPENNING_I_SARSKILDA_FALL()
    {
        Bsptyper bsptyp = Bsptyper.REHABILITETSPENNING_I_SARSKILDA_FALL;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.REHABILITERINGSPENNING_I_SARSKILDA_FALL
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_REHABILITETSPENNING_FRAN_ARBETSSKADE_FORSAKRINGEN()
    {
        Bsptyper bsptyp = Bsptyper.REHABILITETSPENNING_FRAN_ARBETSSKADE_FORSAKRINGEN;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.REHABILITERINGSPENNING_FRAN_ARBETSSKADEFORSAKRINGEN
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_BSP_PARAGRAF_27_SJUKPENNING()
    {
        Bsptyper bsptyp = Bsptyper.BSP_PARAGRAF_27_SJUKPENNING;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.SJUKPENNING,
                BerattigadeSakfragetyper.SJUKPENNING_I_FOREBYGGANDE_SYFTE,
                BerattigadeSakfragetyper.ERSATTNING_FOR_ARBETSRESOR_ISTALLET_FOR_SJUKPENNING,
                BerattigadeSakfragetyper.SJUKPENNING_TILL_SJOMAN_OCH_ARBETSGIVARINTRADE
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_SJUKPENNING_I_SARSKILDA_FALL()
    {
        Bsptyper bsptyp = Bsptyper.SJUKPENNING_I_SARSKILDA_FALL;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.SJUKPENNING_I_SARSKILDA_FALL,
                BerattigadeSakfragetyper.SJUKPENNING_I_SARSKILDA_FALL_I_FOREBYGGANDE_SYFTE
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET()
    {
        Bsptyper bsptyp = Bsptyper.SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET,
                BerattigadeSakfragetyper.ARBETSSKADESJUKPENNING_FOR_STUDERANDE,
                BerattigadeSakfragetyper.SARSKILD_SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }

    @Test
    void createSakfragetyperBasedOnBsptyp_SJUKPENNING_FRAN_ARBETSSKADEFORSAKRINGEN()
    {
        Bsptyper bsptyp = Bsptyper.SJUKPENNING_FRAN_ARBETSSKADEFORSAKRINGEN;
        List<BerattigadeSakfragetyper> expectedBerattigadeSakfragetyper = List.of(
                BerattigadeSakfragetyper.SJUKPENNING_FRAN_ARBETSSKADEFORSAKRINGEN,
                BerattigadeSakfragetyper.ARBETSSKADESJUKPENNING_FOR_STUDERANDE
        );

        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp( bsptyp );

        List<BerattigadeSakfragetyper> actualTypes = sakfragetyper.stream()
                .map( Sakfragetyp::getBerattigadSakfragetyp )
                .toList();

        assertTrue( actualTypes.containsAll( expectedBerattigadeSakfragetyper ) );
    }
}
