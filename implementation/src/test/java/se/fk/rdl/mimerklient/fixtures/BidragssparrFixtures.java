package se.fk.rdl.mimerklient.fixtures;

import se.fk.mimer.datamodel.v1.referensdata.sakfraga.medanknytningtillformaner.Bidragssparrgrund;
import se.fk.mimer.datamodel.v1.referensdata.sakfraga.medanknytningtillformaner.IngenSparrAnledning;
import se.fk.mimer.datamodel.v1.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.bidragssparr.AnledningIngenBidragssparr;
import se.fk.mimer.datamodel.v1.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.bidragssparr.Bidragssparr;
import se.fk.mimer.datamodel.v1.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.bidragssparr.GrundForBidragssparrutredning;

import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class BidragssparrFixtures
{
    public BidragssparrFixtures()
    {
    }

    public static AnledningIngenBidragssparr createAnledningIngenBidragssparr()
    {
        return AnledningIngenBidragssparr.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .ingenSparrAnledning( IngenSparrAnledning.OSKALIGT_PGA_BARNETS_BASTA )
                .build();
    }

    public static GrundForBidragssparrutredning createGrundForBidragssparrutredning()
    {
        return GrundForBidragssparrutredning.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .bidragssparrgrund( Bidragssparrgrund.BROTTSMISSTANKE )
                .build();
    }

    public static Bidragssparr createBidragssparr()
    {
        return Bidragssparr.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .from( ZonedDateTime.now() )
                .tom( ZonedDateTime.now().plusDays( 1 ) )
                .yrkandestatus( YrkandeFixtures.createYrkandestatus() )
                .avserPersontyper( List.of( PersonFixtures.createPerson() ) )
                .godkandRegler( Collections.emptyList() )
                .avslagPaGrundAvRegler( Collections.emptyList() )
                .faststallsForYrkande( UUID.randomUUID() )
                .avserSakfraga( SakfragaFixtures.createSakfraga() )
                .formanssparr( UUID.randomUUID() )
                .grundForBidragssparrutredning( createGrundForBidragssparrutredning() )
                .anledningIngenBidragssparr( createAnledningIngenBidragssparr() )
                .build();

    }
}
