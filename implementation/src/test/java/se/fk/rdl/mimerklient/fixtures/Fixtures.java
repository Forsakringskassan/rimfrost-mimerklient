package se.fk.rdl.mimerklient.fixtures;

import se.fk.mimer.datamodel.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.mimer.model.dto.GetLeveransRespons;
import se.fk.mimer.model.dto.LeveransDetaljer;
import se.fk.mimer.model.dto.ListaLeveransRespons;
import se.fk.rdl.mimerklient.rest.dto.CreateDataleveransV2Request;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Details;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Metadata;
import se.fk.rdl.mimerklient.rest.dto.GetDataleveransV2Response;
import se.fk.rdl.mimerklient.rest.dto.HttpProblem;
import se.fk.rdl.mimerklient.rest.dto.ListaDataleveranserV2Response;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public class Fixtures
{


    public static final UUID DUMMY_UUID = UUID.randomUUID();
    public static final String BREADCRUMB_ID = "5c48c816-5013-419e-8102-716979637dc5";
    public static final String KORRELATIONS_ID = "9575d9ef-f491-4f88-96ca-3cf9aa8f5d17";
    public static final String KONSUMENT = "SJP";
    public static final String PRODUCENT = "SJP";
    public static final String PUBLICERARE = "MimerKlientTest";
    public static final String AVSANDARE = "Testavsandare";
    public static final String KORTNR = "1234";

    public static final String DUMMY_DATA = """
            {
                "apa": "banan"
            }
            """;

    public static CreateDataleveransV2Request createRequest()
    {
        CreateDataleveransV2Request request = new CreateDataleveransV2Request();
        request.setS3Prefix( "djungel/apa" );
        request.setData( DUMMY_DATA );
        request.setMetadata( createMetadata() );
        return request;
    }

    public static DataleveransV2Details createDetails()
    {
        DataleveransV2Details details = new DataleveransV2Details();
        details.setKorrelationsId( KORRELATIONS_ID );
        details.setLeveransId( DUMMY_UUID.toString() );
        details.setMottagen( OffsetDateTime.now().minusDays( 15 ) );
        details.setObjektnyckel( "djungel/apa" );
        details.setStorlek( 1024 );
        details.setUrl( "djungel/apa/" + DUMMY_UUID );
        return details;
    }

    public static LeveransDetaljer createLeveransDetaljer()
    {
        return new LeveransDetaljer(
                DUMMY_UUID.toString(),
                OffsetDateTime.now().minusDays( 15 ),
                1024,
                KORRELATIONS_ID,
                "djungel/apa",
                "djungel/apa/" + DUMMY_UUID
        );
    }

    public static GetDataleveransV2Response createGetResponse()
    {
        GetDataleveransV2Response response = new GetDataleveransV2Response();
        response.setStorlek( 1024 );
        response.setMottagen( OffsetDateTime.now() );
        response.setLeveransId( DUMMY_UUID.toString() );
        response.setKorrelationsId( KORRELATIONS_ID );
        response.setData( DUMMY_DATA );
        return response;
    }

    public static GetLeveransRespons createGetLeveransRespons()
    {
        return new GetLeveransRespons(
                DUMMY_UUID.toString(),
                OffsetDateTime.now().minusDays( 15 ),
                1024,
                KORRELATIONS_ID,
                DUMMY_DATA
        );
    }

    public static ListaDataleveranserV2Response createListResponse()
    {
        ListaDataleveranserV2Response response = new ListaDataleveranserV2Response();
        response.setLeveranser( List.of( createDetails(), createDetails(), createDetails() ) );
        return response;
    }

    public static ListaLeveransRespons createListaLeveransRespons()
    {
        return new ListaLeveransRespons(
                List.of( createLeveransDetaljer(), createLeveransDetaljer(), createLeveransDetaljer() )
        );
    }

    public static DataleveransV2Metadata createMetadata()
    {
        DataleveransV2Metadata metadata = new DataleveransV2Metadata();
        metadata.setMimerDatamodelsVersion( "0.0.0" );
        metadata.setMimerDatamodelsVersion( "0.0.0" );
        metadata.setKorrelationsId( "corr-abc-123" );
        metadata.setBreadcrumbId( "breaccrumb-123" );
        metadata.setProducent( "TEST_PRODUCENT" );
        metadata.setSkapad( OffsetDateTime.now() );
        metadata.setPublicerare( "TEST_PUBLICERARE" );
        return metadata;
    }

    public static HttpProblem createHttpProblem(){
        return HttpProblem.builder()
                .title( "title" )
                .detail( "detail" )
                .message( "message" )
                .status( "status" )
                .statusCode( 500L )
                .build();
    }

    public static ProducentMetadata createProducentMetadata()
    {
        return new ProducentMetadata( AVSANDARE, KORTNR, UUID.fromString( BREADCRUMB_ID ), PRODUCENT, PUBLICERARE,
                KORRELATIONS_ID );
    }

    public static KonsumentMetadata createKonsumentMetadata()
    {
        return new KonsumentMetadata( AVSANDARE, KORTNR, UUID.fromString( BREADCRUMB_ID ), KONSUMENT );
    }

    public static Yrkande createYrkande()
    {
        return Yrkande.builder()
                .id( DUMMY_UUID )
                .build();
    }

    public static Handlaggning createHandlaggning()
    {
        return Handlaggning.builder()
                .id( DUMMY_UUID )
                .build();
    }
}
