package se.fk.rdl.mimerklient.dto;

import org.junit.jupiter.api.Test;
import se.fk.rdl.mimerklient.fixtures.Fixtures;
import se.fk.rdl.mimerklient.rest.dto.CreateDataleveransV2Request;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Details;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Metadata;
import se.fk.rdl.mimerklient.rest.dto.GetDataleveransV2Response;
import se.fk.rdl.mimerklient.rest.dto.ListaDataleveranserV2Response;

import java.time.OffsetDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DtoTest
{
    private static final DataleveransV2Metadata metadata = Fixtures.createMetadata();
    private static final String DATA = "123123";
    private static final String PREFIX = "apa/banan";
    private static final Integer STORLEK = 1024;
    private static final String LEVERANS_ID = "123";
    private static final String KORRELATIONS_ID = "321";
    private static final String URL = "test/apa/banan";
    private static final OffsetDateTime MOTTAGEN = OffsetDateTime.now();
    private static final String PRODUCENT = "MIMER_TEST_PRODUCENT";
    private static final String PUBLICERARE = "MIMER_TEST_PUBLICERARE";
    private static final String BREADCRUMB_ID = "333";
    private static final String MIMER_KLIENT_VERSION = "0.0.0";
    private static final String MIMER_DATAMODELS_VERSION = "99.99.99";

    @Test
    void createDataleveransV2Request_initializes()
    {
        CreateDataleveransV2Request res = new CreateDataleveransV2Request();
        res.setMetadata( metadata );
        res.setData( DATA );
        res.setS3Prefix( PREFIX );

        assertNotNull( res );
        assertEquals( metadata, res.getMetadata() );
        assertEquals( DATA, res.getData() );
        assertEquals( PREFIX, res.getS3Prefix() );
    }

    @Test
    void dataleveransV2Details_intitializes()
    {
        DataleveransV2Details res = new DataleveransV2Details();
        res.setUrl( URL );
        res.setStorlek( STORLEK );
        res.setObjektnyckel( PREFIX );
        res.setMottagen( MOTTAGEN );
        res.setLeveransId( LEVERANS_ID );
        res.setKorrelationsId( KORRELATIONS_ID );

        assertNotNull( res );
        assertEquals( URL, res.getUrl() );
        assertEquals( STORLEK, res.getStorlek() );
        assertEquals( KORRELATIONS_ID, res.getKorrelationsId() );
        assertEquals( LEVERANS_ID, res.getLeveransId() );
        assertEquals( PREFIX, res.getObjektnyckel() );
        assertEquals( MOTTAGEN, res.getMottagen() );
    }

    @Test
    void datalveransV2Metadata_initializes()
    {
        DataleveransV2Metadata res = new DataleveransV2Metadata();
        res.setPublicerare( PUBLICERARE );
        res.setProducent( PRODUCENT );
        res.setSkapad( MOTTAGEN );
        res.setBreadcrumbId( BREADCRUMB_ID );
        res.setKorrelationsId( KORRELATIONS_ID );
        res.setMimerDatamodelsVersion( MIMER_DATAMODELS_VERSION );
        res.setMimerklientVersion( MIMER_KLIENT_VERSION );

        assertNotNull( res );
        assertEquals( PUBLICERARE, res.getPublicerare() );
        assertEquals( PRODUCENT, res.getProducent() );
        assertEquals( MOTTAGEN, res.getSkapad() );
        assertEquals( BREADCRUMB_ID, res.getBreadcrumbId() );
        assertEquals( KORRELATIONS_ID, res.getKorrelationsId() );
        assertEquals( MIMER_DATAMODELS_VERSION, res.getMimerDatamodelsVersion() );
        assertEquals( MIMER_KLIENT_VERSION, res.getMimerklientVersion() );
    }

    @Test
    void getDataleveransV2Response_initializes()
    {
        GetDataleveransV2Response res = new GetDataleveransV2Response();
        res.setData( DATA );
        res.setKorrelationsId( KORRELATIONS_ID );
        res.setLeveransId( LEVERANS_ID );
        res.setMottagen( MOTTAGEN );
        res.setStorlek( STORLEK );

        assertNotNull( res );
        assertEquals( DATA, res.getData() );
        assertEquals( KORRELATIONS_ID, res.getKorrelationsId() );
        assertEquals( LEVERANS_ID, res.getLeveransId() );
        assertEquals( MOTTAGEN, res.getMottagen() );
        assertEquals( STORLEK, res.getStorlek() );
    }

    @Test
    void listaDataleveranserV2Response_initializes()
    {
        ListaDataleveranserV2Response res = new ListaDataleveranserV2Response();
        res.setLeveranser( List.of(
                Fixtures.createDetails(),
                Fixtures.createDetails(),
                Fixtures.createDetails()
        ) );

        assertNotNull( res );
        assertEquals( 3, res.getLeveranser().size() );
    }
}
