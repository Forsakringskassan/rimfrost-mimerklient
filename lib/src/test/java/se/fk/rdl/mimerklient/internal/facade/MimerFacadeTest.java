package se.fk.rdl.mimerklient.internal.facade;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.fk.mimer.producermodels.DataObject;
import se.fk.mimer.producermodels.Kundbehov;
import se.fk.mimer.producermodels.Period;
import se.fk.mimer.producermodels.RollIKundbehov;
import se.fk.rdl.mimerklient.api.model.QueryParams;
import se.fk.rdl.mimerklient.api.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.api.model.LeveransMetadata;

import java.io.IOException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.configureFor;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

@QuarkusTest
public class MimerFacadeTest
{
    private static final String KONSUMENT = "TestKonsument";
    private static final String KORRELATIONSID = "TestKorrelationsId-5";
    private static final String DUMMY_UUID = "11111111-1111-1111-1111-111111111111";

    //PATHS
    private final String PATH_DATALEVERANS = "/v1/dataleveranser";
    private final String PATH_DATALEVERANS_WITH_UUID = "/v1/dataleveranser/" + DUMMY_UUID;
    private final String PATH_DATALEVERANS_WITH_KORRELATIONSID = "/v1/dataleveranser/korrelationsid/" + KORRELATIONSID;


    private List<DataObject> testList;
    private LeveransMetadata meta;
    private LeveransMetadata badMeta;
    private QueryParams queryParams;

    private static WireMockServer wm;

    @Inject
    MimerFacade mimerClient;

    @Test
    void clientIsNotNull()
    {
        assertNotNull( mimerClient );
    }

    @BeforeAll
    static void startWireMock()
    {
        wm = new WireMockServer( WireMockConfiguration.options().port( 9999 ) );
        wm.start();
        configureFor( "localhost", 9999 );
    }

    @BeforeEach
    void setUp()
    {
        wm.resetAll(); //Reset WireMock stubs
        testList = new ArrayList<>();
        ZonedDateTime date = ZonedDateTime.of( 2025, 1, 1, 11, 0, 0, 0, ZoneId.systemDefault() );
        Period period = new Period( date, date.plusYears( 1 ) );
        List<RollIKundbehov> roller = List.of();
        Kundbehov kundbehov = new Kundbehov( UUID.randomUUID(), "kundid", "", "", date, period, "", roller, 1 );
        testList.add( kundbehov );
        meta = new LeveransMetadata( "Testproducent", "Testpublicerare", "Testleverans", ZonedDateTime.now(),
                UUID.randomUUID(), ZonedDateTime.now().plusDays( 5 ), KORRELATIONSID );
        badMeta = new LeveransMetadata( "Failingtestproducent", "Failingtestpublicerare", "Testleverans",
                ZonedDateTime.now(), UUID.randomUUID(), ZonedDateTime.now().plusDays( 5 ), KORRELATIONSID );
        queryParams = new QueryParams( "apa", "babianbidrag", new Period( ZonedDateTime.now().minusDays( 30 ),
                ZonedDateTime.now() ) );
    }

    @AfterAll
    static void stopWireMock()
    {
        if( wm != null )
        {
            wm.stop();
        }
    }

    @Test
    void sparaLeveransSavesProperly()
    {
        String body = """
                {
                    "url": "http://localhost:9999",
                    "relativeUrl": "/v1/dataleverans",
                    "uuid": "11111111-1111-1111-1111-111111111111"
                }
                """;

        wm.stubFor( post( urlEqualTo( PATH_DATALEVERANS ) ).willReturn( aResponse()
                .withStatus( 201 )
                .withHeader( "Content-Type", "application/json" )
                .withBody( body ) ) );

        UUID result = mimerClient.sparaLeverans( meta, testList );
        assertNotNull( result );
    }

    @Test
    void sparaLeveransFailsToSaveDataDeliveryAndThrowsException()
    {
        wm.stubFor( post( urlEqualTo( PATH_DATALEVERANS ) ).willReturn( aResponse()
                .withStatus( 500 ) ) );

        assertThrows( MimerKlientException.class, () -> mimerClient.sparaLeverans( null, testList ) );
    }

    @Test
    void sparaLeveransFailsToParseResponseAndThrowsException()
    {
        String body = """
                {"thisShould": "throwParsingError"
                """;

        wm.stubFor( post( urlEqualTo( PATH_DATALEVERANS ) ).willReturn( aResponse()
                .withStatus( 200 )
                .withHeader( "Content-Type", "application/json" )
                .withBody( body ) ) );
        assertThrows( MimerKlientException.class, () -> mimerClient.sparaLeverans( badMeta, testList ) );
    }

    @Test
    void hamtaLeveransByKorrelationsIdFetchesProperly()
    {

        String body = """
                     {"@context":{"@vocab":"http://data.sfa.se/","Beslut":{"@id":"http://data.sfa.se/Beslut"},"Ersattning":{"@id":"http://data.sfa.se/Ersattning"},"id":"@id","Kundbehov":{"@id":"http://data.sfa.se/Kundbehov"},"Kundbehovsflode":{"@id":"http://data.sfa.se/Kundbehovsflode"},"type":"@type","Utforare":{"@id":"http://data.sfa.se/Utforare"}},"data":[{"@type":"Utforare","avserPerson":"123123123","betaltjanstkonto":null,"faststallsForKundbehov":"4e7fd0b3-59d6-4c96-a41e-56389980563e","id":"f8008158-e3e5-42fa-8092-ba2b7d0d6a0d","period":{"from":"2025-03-31T12:34:36.4303375","tom":null},"utforarkonto":{"kontonummer":"123123123","kontotyp":"BG","tillatUtbetalning": "true"},"utforartyp":"fritidskort","version":"1"},{"@type":"Beslut","avserKundbehov":"4e7fd0b3-59d6-4c96-a41e-56389980563e","beslutandeOrganisation":"FK","beslutEnligtLagrum":"Förordning om register över vissa utförare av fritidsaktiviteter för barn","beslutsdatum":"2025-03-31T12:34:36.4303375","beslutsfattareId":"1293871239871","beslutstyp":"SLUTLIGT","beslutsutfall":"Beviljat","id":"2707781f-6eeb-41fb-979c-094883a18a5b","version":"1"},{"@type":"Kundbehov","andringsorsak":null,"avserErbjudande":"registrera-utforare-fritidskort","avsikt":"ny","id":"4e7fd0b3-59d6-4c96-a41e-56389980563e","kundbehovsdatum":"2025-03-31T12:34:36.4303375","kundbehovsstatus":"faststallt","period":{"from":"2025-03-31T12:34:36.4303375","tom":null},"roller":[{"kundid":"123123123","roll":"utforarorganisation","yrkande":"true"}]}]}
                """;

        wm.stubFor( get( urlEqualTo( PATH_DATALEVERANS_WITH_KORRELATIONSID ) ).willReturn( aResponse()
                .withStatus( 200 ).withHeader( "Content-Type", "application/json" )
                .withBody( body ) ) );
        List<DataObject> result = mimerClient.hamtaLeveransByKorrelationsId( KONSUMENT, KORRELATIONSID );
        assertNotNull( result );
        assertNotEquals( 0, result.size() );
    }

    @Test
    void hamtaLeveransByKorrelationsIdFetchesEmptyProperly()
    {
        wm.stubFor( get( urlEqualTo( PATH_DATALEVERANS_WITH_KORRELATIONSID ) ).willReturn( aResponse()
                .withStatus( 200 ).withHeader( "Content-Type", "application/json" ) ) );
        List<DataObject> result = mimerClient.hamtaLeveransByKorrelationsId( KONSUMENT, KORRELATIONSID );
        assertNotNull( result );
        assertEquals( 0, result.size() );
    }

    @Test
    void hamtaLeveransByKorrelationsIdThrowsException()
    {
        wm.stubFor( get( urlEqualTo( PATH_DATALEVERANS_WITH_KORRELATIONSID ) ).willReturn( aResponse()
                .withStatus( 500 ) ) );
        assertThrows( MimerKlientException.class, () -> mimerClient.hamtaLeveransByKorrelationsId( KONSUMENT,
                KORRELATIONSID ) );
    }


    @Test
    void hamtaLeveransByUuidFetchesProperly()
    {
        String body = """
                     {"@context":{"@vocab":"http://data.sfa.se/","Beslut":{"@id":"http://data.sfa.se/Beslut"},"Ersattning":{"@id":"http://data.sfa.se/Ersattning"},"id":"@id","Kundbehov":{"@id":"http://data.sfa.se/Kundbehov"},"Kundbehovsflode":{"@id":"http://data.sfa.se/Kundbehovsflode"},"type":"@type","Utforare":{"@id":"http://data.sfa.se/Utforare"}},"data":[{"@type":"Utforare","avserPerson":"123123123","betaltjanstkonto":null,"faststallsForKundbehov":"4e7fd0b3-59d6-4c96-a41e-56389980563e","id":"f8008158-e3e5-42fa-8092-ba2b7d0d6a0d","period":{"from":"2025-03-31T12:34:36.4303375","tom":null},"utforarkonto":{"kontonummer":"123123123","kontotyp":"BG","tillatUtbetalning": "true"},"utforartyp":"fritidskort","version":"1"},{"@type":"Beslut","avserKundbehov":"4e7fd0b3-59d6-4c96-a41e-56389980563e","beslutandeOrganisation":"FK","beslutEnligtLagrum":"Förordning om register över vissa utförare av fritidsaktiviteter för barn","beslutsdatum":"2025-03-31T12:34:36.4303375","beslutsfattareId":"1293871239871","beslutstyp":"SLUTLIGT","beslutsutfall":"Beviljat","id":"2707781f-6eeb-41fb-979c-094883a18a5b","version":"1"},{"@type":"Kundbehov","andringsorsak":null,"avserErbjudande":"registrera-utforare-fritidskort","avsikt":"ny","id":"4e7fd0b3-59d6-4c96-a41e-56389980563e","kundbehovsdatum":"2025-03-31T12:34:36.4303375","kundbehovsstatus":"faststallt","period":{"from":"2025-03-31T12:34:36.4303375","tom":null},"roller":[{"kundid":"123123123","roll":"utforarorganisation","yrkande":"true"}]}]}
                """;

        wm.stubFor( get( urlEqualTo( PATH_DATALEVERANS_WITH_UUID ) ).willReturn( aResponse()
                .withStatus( 200 ).withHeader( "Content-Type", "application/json" )
                .withBody( body ) ) );
        List<DataObject> result = mimerClient.hamtaLeveransByUuid( KONSUMENT, UUID.fromString( DUMMY_UUID ) );
        assertNotNull( result );
        assertNotEquals( 0, result.size() );
    }

    @Test
    void hamtaLeveransByUuidFetchesEmptyProperly()
    {
        wm.stubFor( get( urlEqualTo( PATH_DATALEVERANS_WITH_UUID ) ).willReturn( aResponse()
                .withStatus( 200 ).withHeader( "Content-Type", "application/json" ) ) );
        List<DataObject> result = mimerClient.hamtaLeveransByUuid( KONSUMENT, UUID.fromString( DUMMY_UUID ) );
        assertNotNull( result );
        assertEquals( 0, result.size() );
    }

    @Test
    void hamtaLeveransByUuidThrowsException()
    {
        wm.stubFor( get( urlEqualTo( PATH_DATALEVERANS_WITH_UUID ) ).willReturn( aResponse()
                .withStatus( 500 ) ) );
        assertThrows( MimerKlientException.class, () -> mimerClient.hamtaLeveransByUuid( KONSUMENT,
                UUID.fromString( DUMMY_UUID ) ) );
    }

    @Test
    void hamtaProduceratResultatFetchesProperly()
    {
        String result = mimerClient.hamtaProduceratResultat( KONSUMENT, queryParams );
        assertNotNull( result );

        if( !isJSONValid( result ) ){
            fail("Not a valid json");
        }
    }

    @Test
    void hamtaProduceratResultatThrowsException()
    {
        assertThrows( MimerKlientException.class, () -> mimerClient.hamtaProduceratResultat( "", queryParams ) );
    }

    //Helpers

    public static boolean isJSONValid(String jsonInString ) {
        try {
            final ObjectMapper mapper = new ObjectMapper();
            mapper.readTree(jsonInString);
            return true;
        } catch ( IOException e) {
            return false;
        }
    }
}