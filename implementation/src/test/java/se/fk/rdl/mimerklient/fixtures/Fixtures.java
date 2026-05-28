package se.fk.rdl.mimerklient.fixtures;

import se.fk.mimer.datamodel.fixtures.dto.Dataleverans;
import se.fk.mimer.datamodel.fixtures.dto.Metadata;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.rest.dto.DataleveransRespons;
import se.fk.rdl.mimerklient.rest.dto.HttpProblem;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class Fixtures
{

    public static final String PAYLOAD = """
            {}
            """;

    public static final UUID DUMMY_UUID = UUID.randomUUID();
    public static final String BREADCRUMB_ID = "5c48c816-5013-419e-8102-716979637dc5";
    public static final String KORRELATIONS_ID = "9575d9ef-f491-4f88-96ca-3cf9aa8f5d17";
    public static final String KONSUMENT = "SJP";
    public static final String PRODUCENT = "SJP";
    public static final String PUBLICERARE = "MimerKlientTest";
    public static final String AVSANDARE = "Testavsandare";
    public static final String KORTNR = "1234";

    public static final String DUMMY_BODY = """
            {
                 "data": {
                     "test": "ThisIsData"
                 },
                 "rawData": {
                    "test": "ThisIsRawData"
                 }
            }
            """;

    public static final List<String> LIST_WITH_DUMMY_BODY = List.of( DUMMY_BODY, DUMMY_BODY, DUMMY_BODY );

    public static final byte[] DUMMY_BODY_AS_BYTES = DUMMY_BODY.getBytes( StandardCharsets.UTF_8 );
    public static final List<byte[]> LIST_WITH_DUMMY_BODY_AS_BYTES = List.of( DUMMY_BODY_AS_BYTES, DUMMY_BODY_AS_BYTES, DUMMY_BODY_AS_BYTES );

    public static HttpProblem createHttpProblem(){
        return HttpProblem.builder()
                .title( "title" )
                .detail( "detail" )
                .message( "message" )
                .status( "status" )
                .statusCode( 500L )
                .build();
    }

    public static Dataleverans createDataleverans()
    {
        return Dataleverans.builder()
                .metadata( createMetadata() )
                .contentType( "application/json" )
                .payload( PAYLOAD )
                .payloadEncoding( "payloadEncoding" )
                .transportVersion( "transportVersion" )
                .build();
    }

    public static DataleveransRespons createDataleveransRespons()
    {
        return DataleveransRespons.builder()
                .url( "http://this-is-a-dummy-url" )
                .relativUrl( "/dummy-endpoint" )
                .leveransId( DUMMY_UUID )
                .build();
    }

    public static Metadata createMetadata()
    {
        return Metadata.builder()
                .eventId( "f8aa1296-8e00-4770-b733-a47142cebe0a" )
                .publicerareId( PUBLICERARE )
                .createdAt( Instant.ofEpochMilli( 1773668367288L ) )
                .korrelationsId( KORRELATIONS_ID )
                .producentId( PRODUCENT )
                .breadcrumbId( BREADCRUMB_ID )
                .build();
    }

    public static ProducentMetadata createProducentmetadata()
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
