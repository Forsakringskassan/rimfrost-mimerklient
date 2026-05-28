package se.fk.rdl.mimerklient.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.datamodel.fixtures.ErsattningFixtures;
import se.fk.mimer.datamodel.fixtures.SakfragaFixtures;
import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr.Bsptyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.Bidragssparr;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.Bidragssparrsgrupp;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning.Ersattning;
import se.fk.mimer.datamodel.yrkande.Yrkande;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@MockitoSettings( strictness = Strictness.LENIENT )
@ExtendWith( MockitoExtension.class )
class YrkandeEnricherTest
{
    @Mock
    private static BidragssparrMapper bidragssparrMapper;

    private static final Sakfragetyp sakfragetyp = SakfragaFixtures.createSakfragetyp();

    @BeforeEach
    void setup(){
        when(bidragssparrMapper.createSakfragetyperBasedOnBsptyp( any() ))
                .thenReturn(
                        List.of(
                                sakfragetyp,
                                sakfragetyp,
                                sakfragetyp
                        )
                );
    }

    @Test
    void isBidragssparr_true(){
        Bidragssparr bidragssparr = Bidragssparr.builder()
                .bspGrupp(
                        Bidragssparrsgrupp.builder()
                                .bspgrupp( Bsptyper.BSP_PARAGRAF_27_SJUKPENNING )
                                .build()
                )
                .build();
        YrkandeEnricher enricher = new YrkandeEnricher( bidragssparrMapper );

        assertTrue( enricher.isBidragssparr( bidragssparr ) );
    }

    @Test
    void isBidragssparr_false(){
        Ersattning ersattning = ErsattningFixtures.createErsattning();
        YrkandeEnricher enricher = new YrkandeEnricher( bidragssparrMapper );
        assertFalse( enricher.isBidragssparr( ersattning ) );
    }

    @Test
    void enrich_shouldRunOnce(){
        Yrkande yrkande = Yrkande.builder()
                .avserSakfragaStallningstagande(
                        List.of(
                                Bidragssparr.builder()
                                        .bspGrupp(
                                                Bidragssparrsgrupp.builder()
                                                        .bspgrupp( Bsptyper.BSP_PARAGRAF_27_SJUKPENNING )
                                                        .build()
                                        )
                                        .build()
                        )
                )
                .build();
        YrkandeEnricher enricher = new YrkandeEnricher( bidragssparrMapper );
        enricher.enrich( yrkande );
        verify( bidragssparrMapper, times( 1 ) ).createSakfragetyperBasedOnBsptyp( Bsptyper.BSP_PARAGRAF_27_SJUKPENNING );

        List<SakfragaStallningstagande> sakfragaStallningstagandeList = yrkande.getAvserSakfragaStallningstagande().stream().toList();
        assertEquals( 1, sakfragaStallningstagandeList.size() );

        Bidragssparr bidragssparr = (Bidragssparr) sakfragaStallningstagandeList.get( 0 );
        Bidragssparrsgrupp bspGrupp = bidragssparr.getBspGrupp();

        assertEquals( 3, bspGrupp.getAvserSakfragetyperna().size() );

        for( Sakfragetyp item : bspGrupp.getAvserSakfragetyperna() )
        {
            assertEquals( sakfragetyp.getId(), item.getId() );
        }

    }

    @Test
    void enrich_shouldRunTwice(){
        Yrkande yrkande = Yrkande.builder()
                .avserSakfragaStallningstagande(
                        List.of(
                                Bidragssparr.builder()
                                        .bspGrupp(
                                                Bidragssparrsgrupp.builder()
                                                        .bspgrupp( Bsptyper.BSP_PARAGRAF_27_SJUKPENNING )
                                                        .build()
                                        )
                                        .build(),
                                Bidragssparr.builder()
                                        .bspGrupp(
                                                Bidragssparrsgrupp.builder()
                                                        .bspgrupp( Bsptyper.BSP_PARAGRAF_27_SJUKPENNING )
                                                        .build()
                                        )
                                        .build()
                        )
                )
                .build();

        YrkandeEnricher enricher = new YrkandeEnricher( bidragssparrMapper );
        enricher.enrich( yrkande );
        verify( bidragssparrMapper, times( 2 ) ).createSakfragetyperBasedOnBsptyp( Bsptyper.BSP_PARAGRAF_27_SJUKPENNING );

        List<SakfragaStallningstagande> sakfragaStallningstagandeList = yrkande.getAvserSakfragaStallningstagande().stream().toList();
        assertEquals( 2, sakfragaStallningstagandeList.size() );

        for( SakfragaStallningstagande sakfragaStallningstagande : sakfragaStallningstagandeList )
        {
            Bidragssparr bidragssparr = (Bidragssparr) sakfragaStallningstagande;
            Bidragssparrsgrupp bspGrupp = bidragssparr.getBspGrupp();
            assertEquals( 3, bspGrupp.getAvserSakfragetyperna().size() );

            for( Sakfragetyp item : bspGrupp.getAvserSakfragetyperna() )
            {
                assertEquals( sakfragetyp.getId(), item.getId() );
            }
        }

    }

    @Test
    void enrich_shouldNotRun(){
        Yrkande yrkande = Yrkande.builder()
                .avserSakfragaStallningstagande(
                        List.of(
                                ErsattningFixtures.createErsattning()
                        )
                )
                .build();
        YrkandeEnricher enricher = new YrkandeEnricher( bidragssparrMapper );
        enricher.enrich( yrkande );
        verify( bidragssparrMapper, times( 0 ) ).createSakfragetyperBasedOnBsptyp( any() );
    }

    @Test
    void enrich_shouldNotRun_nullYrkande(){
        YrkandeEnricher enricher = new YrkandeEnricher( bidragssparrMapper );
        enricher.enrich( null );
        verify( bidragssparrMapper, times( 0 ) ).createSakfragetyperBasedOnBsptyp( any() );
    }

    @Test
    void enrich_shouldNotRun_emptyList(){
        Yrkande yrkande = Yrkande.builder()
                .avserSakfragaStallningstagande(
                        List.of()
                )
                .build();
        YrkandeEnricher enricher = new YrkandeEnricher( bidragssparrMapper );
        enricher.enrich( yrkande );
        verify( bidragssparrMapper, times( 0 ) ).createSakfragetyperBasedOnBsptyp( any() );
    }

    @Test
    void enrich_shouldNotRun_nullList(){
        Yrkande yrkande = Yrkande.builder().build();
        YrkandeEnricher enricher = new YrkandeEnricher( bidragssparrMapper );
        enricher.enrich( yrkande );
        verify( bidragssparrMapper, times( 0 ) ).createSakfragetyperBasedOnBsptyp( any() );
    }
}
