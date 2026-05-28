package se.fk.rdl.mimerklient.utils;


import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr.Bsptyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.Bidragssparr;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.Bidragssparrsgrupp;
import se.fk.mimer.datamodel.yrkande.Yrkande;

import java.util.List;

public class YrkandeEnricher
{

    private final BidragssparrMapper bidragssparrMapper;

    public YrkandeEnricher(BidragssparrMapper bidragssparrMapper){
        this.bidragssparrMapper = bidragssparrMapper;
    }

    public void enrich( Yrkande yrkande ){
        if( yrkande == null ) return;
        if( yrkande.getAvserSakfragaStallningstagande() == null || yrkande.getAvserSakfragaStallningstagande().isEmpty() ) return;

        yrkande.getAvserSakfragaStallningstagande()
                .stream()
                .filter( this::isBidragssparr )
                .map( Bidragssparr.class::cast)
                .forEach( this::enrichBidragssparr );
    }

    public boolean isBidragssparr( SakfragaStallningstagande sakfragaStallningstagande ){
        return sakfragaStallningstagande instanceof Bidragssparr;
    }

    private void enrichBidragssparr( Bidragssparr bidragssparr ) {
        Bidragssparrsgrupp bspGrupp = bidragssparr.getBspGrupp();
        Bsptyper bsptyp = bspGrupp.getBspgrupp();
        List<Sakfragetyp> sakfragetyper = bidragssparrMapper.createSakfragetyperBasedOnBsptyp(bsptyp);
        bspGrupp.setAvserSakfragetyperna(sakfragetyper);
        bidragssparr.setBspGrupp( bspGrupp );
    }

}
