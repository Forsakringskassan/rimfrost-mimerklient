package se.fk.rdl.mimerklient.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.datamodel.dto.Dataleverans;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.factory.DataTransformerFactory;
import se.fk.rdl.mimerklient.factory.ObjectMapperFactory;
import se.fk.rdl.mimerklient.fixtures.Fixtures;
import se.fk.rdl.mimerklient.testmodels.ExtendedYrkande;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

@MockitoSettings( strictness = Strictness.LENIENT )
@ExtendWith( MockitoExtension.class )
class DataTransformerTest
{
    static JsonReader reader = new JsonReader();
    private final ObjectMapper mapper = ObjectMapperFactory.defaultMapper();
    private static final DataTransformer dataTransformer = DataTransformerFactory.defaultTransformer();

    private static final ProducentMetadata PRODUCENT_METADATA = Fixtures.createProducentmetadata();

    private static final String EXPECTED_RAW_DATA_JSON_STRING = reader.loadJsonAsString( "rawData.json" );
    private static final byte[] DATALEVERANS_BODY = reader.loadJsonAsBytes( "dataleverans.json" );
    private static final byte[] OLD_DATALEVERANS_BODY = reader.loadJsonAsBytes( "oldDataleverans.json" );

    private static final List<byte[]> LIST_BODY_BYTES = List.of(
            Base64.getDecoder().decode(
                    "eyJkYXRhIjp7ImlkIjoiMzk2ODVjYjItNDdjYi00MzAzLThmOGMtY2YyMWJjN2YzMjRjIiwicmV2aXNpb24iOjEsInlya2FuZGVTdGF0dXMiOiJZUktBVCIsImF2c2lrdCI6Ik5ZIiwiYW5kcmluZ3NvcnNhayI6bnVsbCwieXJrYW5kZURhdHVtIjoxNzc0ODc4MjMwLjUyNDg3NjMwMCwicGVyaW9kIjp7ImZyb20iOjE3NzQ0NDk4MzAuNTI0ODc2MzAwLCJ0b20iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwfSwiYmVzbHV0Ijp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiYXZzZXJLdW5kYmVob3YiOm51bGwsImJlc2x1dHNkYXR1bSI6bnVsbCwiYmVzbHV0c3R5cCI6bnVsbCwiYmVzbHV0c3V0ZmFsbCI6bnVsbCwiYmVzbHV0c2ZhdHRhcmVJZCI6bnVsbCwiYmVzbHV0RW5saWd0TGFncnVtIjpudWxsLCJiZXNsdXRhbmRlT3JnYW5pc2F0aW9uIjpudWxsLCJhdnNsYWdzQW5sZWRuaW5nIjpudWxsfSwiZGVsZ2l2bmluZyI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImRlbGdpdm5pbmdzZGF0dW0iOm51bGwsImRlbGdpdm5pbmdzdHlwIjpudWxsLCJiZXNsdXRJZCI6bnVsbH0sImF2c2VyRXJianVkYW5kZSI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImVyYmp1ZGFuZGVOYW1uIjpudWxsLCJwcm9kdWt0bmFtbiI6bnVsbCwiZXJianVkYW5kZXR5cCI6bnVsbH0sInByb2R1a3QiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJwcm9kdWt0bmFtbiI6bnVsbCwicm9sbGVyIjpudWxsLCJlcmJqdWRhbmRlbiI6e319LCJwZXJzb25lciI6W3siaWQiOm51bGwsInJldmlzaW9uIjowLCJrdW5kaWQiOm51bGwsInJvbGxJS3VuZGJlaG92IjpudWxsLCJwZXJzb25udW1tZXIiOm51bGwsInJvbGxJUHJvZHVrdCI6bnVsbCwiZW5za2lsZE5hcmluZ3NpZGthcmUiOm51bGx9XSwicHJvZHVjZXJhZGVSZXN1bHRhdCI6W10sInJvbGxlciI6bnVsbH0sInJhd0RhdGEiOnsiaWQiOiIzOTY4NWNiMi00N2NiLTQzMDMtOGY4Yy1jZjIxYmM3ZjMyNGMiLCJyZXZpc2lvbiI6MSwieXJrYW5kZVN0YXR1cyI6IllSS0FUIiwiYXZzaWt0IjoiTlkiLCJhbmRyaW5nc29yc2FrIjpudWxsLCJ5cmthbmRlRGF0dW0iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwLCJwZXJpb2QiOnsiZnJvbSI6MTc3NDQ0OTgzMC41MjQ4NzYzMDAsInRvbSI6MTc3NDg3ODIzMC41MjQ4NzYzMDB9LCJiZXNsdXQiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJhdnNlckt1bmRiZWhvdiI6bnVsbCwiYmVzbHV0c2RhdHVtIjpudWxsLCJiZXNsdXRzdHlwIjpudWxsLCJiZXNsdXRzdXRmYWxsIjpudWxsLCJiZXNsdXRzZmF0dGFyZUlkIjpudWxsLCJiZXNsdXRFbmxpZ3RMYWdydW0iOm51bGwsImJlc2x1dGFuZGVPcmdhbmlzYXRpb24iOm51bGwsImF2c2xhZ3NBbmxlZG5pbmciOm51bGx9LCJkZWxnaXZuaW5nIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZGVsZ2l2bmluZ3NkYXR1bSI6bnVsbCwiZGVsZ2l2bmluZ3N0eXAiOm51bGwsImJlc2x1dElkIjpudWxsfSwiYXZzZXJFcmJqdWRhbmRlIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZXJianVkYW5kZU5hbW4iOm51bGwsInByb2R1a3RuYW1uIjpudWxsLCJlcmJqdWRhbmRldHlwIjpudWxsfSwicHJvZHVrdCI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsInByb2R1a3RuYW1uIjpudWxsLCJyb2xsZXIiOm51bGwsImVyYmp1ZGFuZGVuIjp7fX0sInBlcnNvbmVyIjpbeyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImt1bmRpZCI6bnVsbCwicm9sbElLdW5kYmVob3YiOm51bGwsInBlcnNvbm51bW1lciI6bnVsbCwicm9sbElQcm9kdWt0IjpudWxsLCJlbnNraWxkTmFyaW5nc2lka2FyZSI6bnVsbH1dLCJwcm9kdWNlcmFkZVJlc3VsdGF0IjpbXSwicm9sbGVyIjpudWxsfX0=" ),
            Base64.getDecoder().decode(
                    "eyJkYXRhIjp7ImlkIjoiMzk2ODVjYjItNDdjYi00MzAzLThmOGMtY2YyMWJjN2YzMjRjIiwicmV2aXNpb24iOjEsInlya2FuZGVTdGF0dXMiOiJZUktBVCIsImF2c2lrdCI6Ik5ZIiwiYW5kcmluZ3NvcnNhayI6bnVsbCwieXJrYW5kZURhdHVtIjoxNzc0ODc4MjMwLjUyNDg3NjMwMCwicGVyaW9kIjp7ImZyb20iOjE3NzQ0NDk4MzAuNTI0ODc2MzAwLCJ0b20iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwfSwiYmVzbHV0Ijp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiYXZzZXJLdW5kYmVob3YiOm51bGwsImJlc2x1dHNkYXR1bSI6bnVsbCwiYmVzbHV0c3R5cCI6bnVsbCwiYmVzbHV0c3V0ZmFsbCI6bnVsbCwiYmVzbHV0c2ZhdHRhcmVJZCI6bnVsbCwiYmVzbHV0RW5saWd0TGFncnVtIjpudWxsLCJiZXNsdXRhbmRlT3JnYW5pc2F0aW9uIjpudWxsLCJhdnNsYWdzQW5sZWRuaW5nIjpudWxsfSwiZGVsZ2l2bmluZyI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImRlbGdpdm5pbmdzZGF0dW0iOm51bGwsImRlbGdpdm5pbmdzdHlwIjpudWxsLCJiZXNsdXRJZCI6bnVsbH0sImF2c2VyRXJianVkYW5kZSI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImVyYmp1ZGFuZGVOYW1uIjpudWxsLCJwcm9kdWt0bmFtbiI6bnVsbCwiZXJianVkYW5kZXR5cCI6bnVsbH0sInByb2R1a3QiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJwcm9kdWt0bmFtbiI6bnVsbCwicm9sbGVyIjpudWxsLCJlcmJqdWRhbmRlbiI6e319LCJwZXJzb25lciI6W3siaWQiOm51bGwsInJldmlzaW9uIjowLCJrdW5kaWQiOm51bGwsInJvbGxJS3VuZGJlaG92IjpudWxsLCJwZXJzb25udW1tZXIiOm51bGwsInJvbGxJUHJvZHVrdCI6bnVsbCwiZW5za2lsZE5hcmluZ3NpZGthcmUiOm51bGx9XSwicHJvZHVjZXJhZGVSZXN1bHRhdCI6W10sInJvbGxlciI6bnVsbH0sInJhd0RhdGEiOnsiaWQiOiIzOTY4NWNiMi00N2NiLTQzMDMtOGY4Yy1jZjIxYmM3ZjMyNGMiLCJyZXZpc2lvbiI6MSwieXJrYW5kZVN0YXR1cyI6IllSS0FUIiwiYXZzaWt0IjoiTlkiLCJhbmRyaW5nc29yc2FrIjpudWxsLCJ5cmthbmRlRGF0dW0iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwLCJwZXJpb2QiOnsiZnJvbSI6MTc3NDQ0OTgzMC41MjQ4NzYzMDAsInRvbSI6MTc3NDg3ODIzMC41MjQ4NzYzMDB9LCJiZXNsdXQiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJhdnNlckt1bmRiZWhvdiI6bnVsbCwiYmVzbHV0c2RhdHVtIjpudWxsLCJiZXNsdXRzdHlwIjpudWxsLCJiZXNsdXRzdXRmYWxsIjpudWxsLCJiZXNsdXRzZmF0dGFyZUlkIjpudWxsLCJiZXNsdXRFbmxpZ3RMYWdydW0iOm51bGwsImJlc2x1dGFuZGVPcmdhbmlzYXRpb24iOm51bGwsImF2c2xhZ3NBbmxlZG5pbmciOm51bGx9LCJkZWxnaXZuaW5nIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZGVsZ2l2bmluZ3NkYXR1bSI6bnVsbCwiZGVsZ2l2bmluZ3N0eXAiOm51bGwsImJlc2x1dElkIjpudWxsfSwiYXZzZXJFcmJqdWRhbmRlIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZXJianVkYW5kZU5hbW4iOm51bGwsInByb2R1a3RuYW1uIjpudWxsLCJlcmJqdWRhbmRldHlwIjpudWxsfSwicHJvZHVrdCI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsInByb2R1a3RuYW1uIjpudWxsLCJyb2xsZXIiOm51bGwsImVyYmp1ZGFuZGVuIjp7fX0sInBlcnNvbmVyIjpbeyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImt1bmRpZCI6bnVsbCwicm9sbElLdW5kYmVob3YiOm51bGwsInBlcnNvbm51bW1lciI6bnVsbCwicm9sbElQcm9kdWt0IjpudWxsLCJlbnNraWxkTmFyaW5nc2lka2FyZSI6bnVsbH1dLCJwcm9kdWNlcmFkZVJlc3VsdGF0IjpbXSwicm9sbGVyIjpudWxsfX0=" ),
            Base64.getDecoder().decode(
                    "eyJkYXRhIjp7ImlkIjoiMzk2ODVjYjItNDdjYi00MzAzLThmOGMtY2YyMWJjN2YzMjRjIiwicmV2aXNpb24iOjEsInlya2FuZGVTdGF0dXMiOiJZUktBVCIsImF2c2lrdCI6Ik5ZIiwiYW5kcmluZ3NvcnNhayI6bnVsbCwieXJrYW5kZURhdHVtIjoxNzc0ODc4MjMwLjUyNDg3NjMwMCwicGVyaW9kIjp7ImZyb20iOjE3NzQ0NDk4MzAuNTI0ODc2MzAwLCJ0b20iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwfSwiYmVzbHV0Ijp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiYXZzZXJLdW5kYmVob3YiOm51bGwsImJlc2x1dHNkYXR1bSI6bnVsbCwiYmVzbHV0c3R5cCI6bnVsbCwiYmVzbHV0c3V0ZmFsbCI6bnVsbCwiYmVzbHV0c2ZhdHRhcmVJZCI6bnVsbCwiYmVzbHV0RW5saWd0TGFncnVtIjpudWxsLCJiZXNsdXRhbmRlT3JnYW5pc2F0aW9uIjpudWxsLCJhdnNsYWdzQW5sZWRuaW5nIjpudWxsfSwiZGVsZ2l2bmluZyI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImRlbGdpdm5pbmdzZGF0dW0iOm51bGwsImRlbGdpdm5pbmdzdHlwIjpudWxsLCJiZXNsdXRJZCI6bnVsbH0sImF2c2VyRXJianVkYW5kZSI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImVyYmp1ZGFuZGVOYW1uIjpudWxsLCJwcm9kdWt0bmFtbiI6bnVsbCwiZXJianVkYW5kZXR5cCI6bnVsbH0sInByb2R1a3QiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJwcm9kdWt0bmFtbiI6bnVsbCwicm9sbGVyIjpudWxsLCJlcmJqdWRhbmRlbiI6e319LCJwZXJzb25lciI6W3siaWQiOm51bGwsInJldmlzaW9uIjowLCJrdW5kaWQiOm51bGwsInJvbGxJS3VuZGJlaG92IjpudWxsLCJwZXJzb25udW1tZXIiOm51bGwsInJvbGxJUHJvZHVrdCI6bnVsbCwiZW5za2lsZE5hcmluZ3NpZGthcmUiOm51bGx9XSwicHJvZHVjZXJhZGVSZXN1bHRhdCI6W10sInJvbGxlciI6bnVsbH0sInJhd0RhdGEiOnsiaWQiOiIzOTY4NWNiMi00N2NiLTQzMDMtOGY4Yy1jZjIxYmM3ZjMyNGMiLCJyZXZpc2lvbiI6MSwieXJrYW5kZVN0YXR1cyI6IllSS0FUIiwiYXZzaWt0IjoiTlkiLCJhbmRyaW5nc29yc2FrIjpudWxsLCJ5cmthbmRlRGF0dW0iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwLCJwZXJpb2QiOnsiZnJvbSI6MTc3NDQ0OTgzMC41MjQ4NzYzMDAsInRvbSI6MTc3NDg3ODIzMC41MjQ4NzYzMDB9LCJiZXNsdXQiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJhdnNlckt1bmRiZWhvdiI6bnVsbCwiYmVzbHV0c2RhdHVtIjpudWxsLCJiZXNsdXRzdHlwIjpudWxsLCJiZXNsdXRzdXRmYWxsIjpudWxsLCJiZXNsdXRzZmF0dGFyZUlkIjpudWxsLCJiZXNsdXRFbmxpZ3RMYWdydW0iOm51bGwsImJlc2x1dGFuZGVPcmdhbmlzYXRpb24iOm51bGwsImF2c2xhZ3NBbmxlZG5pbmciOm51bGx9LCJkZWxnaXZuaW5nIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZGVsZ2l2bmluZ3NkYXR1bSI6bnVsbCwiZGVsZ2l2bmluZ3N0eXAiOm51bGwsImJlc2x1dElkIjpudWxsfSwiYXZzZXJFcmJqdWRhbmRlIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZXJianVkYW5kZU5hbW4iOm51bGwsInByb2R1a3RuYW1uIjpudWxsLCJlcmJqdWRhbmRldHlwIjpudWxsfSwicHJvZHVrdCI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsInByb2R1a3RuYW1uIjpudWxsLCJyb2xsZXIiOm51bGwsImVyYmp1ZGFuZGVuIjp7fX0sInBlcnNvbmVyIjpbeyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImt1bmRpZCI6bnVsbCwicm9sbElLdW5kYmVob3YiOm51bGwsInBlcnNvbm51bW1lciI6bnVsbCwicm9sbElQcm9kdWt0IjpudWxsLCJlbnNraWxkTmFyaW5nc2lka2FyZSI6bnVsbH1dLCJwcm9kdWNlcmFkZVJlc3VsdGF0IjpbXSwicm9sbGVyIjpudWxsfX0=" )
    );


    /* toDataleverans()*/

    @Test
    void toDataleverans_successful()
    {
        UUID id = UUID.randomUUID();
        ProducentMetadata expectedMetadata = Fixtures.createProducentmetadata();
        Yrkande yrkandeBas = YrkandeFixtures.createYrkande();
        ExtendedYrkande extendedYrkande = ExtendedYrkande.builder()
                .id( id )
                .version( 10 )
                .avserBeslut( yrkandeBas.getAvserBeslut() )
                .avserSakfragaStallningstagande( yrkandeBas.getAvserSakfragaStallningstagande() )
                .yrkandeDatum( yrkandeBas.getYrkandeDatum() )
                .yrkandeStatus( yrkandeBas.getYrkandeStatus() )
                .from( yrkandeBas.getFrom() )
                .avserIngang( yrkandeBas.getAvserIngang() )
                .rollerIYrkandet( yrkandeBas.getRollerIYrkandet() )
                .hanterasIHandlaggningar( yrkandeBas.getHanterasIHandlaggningar() )
                .extendedStringField( "test" )
                .extendedIntField( 123 )
                .extendedBoolField( false )
                .build();

        Dataleverans actual = dataTransformer.toDataLeverans( extendedYrkande, PRODUCENT_METADATA );

        //Validate metadata
        assertEquals( expectedMetadata.getProducent(), actual.getMetadata().getProducentId() );
        assertEquals( expectedMetadata.getPublicerare(), actual.getMetadata().getPublicerareId() );
        assertEquals( expectedMetadata.getBreadcrumbId().toString(), actual.getMetadata().getBreadcrumbId() );
        assertEquals( expectedMetadata.getKorrelationsId(), actual.getMetadata().getKorrelationsId() );

        assertNotNull( actual.getPayload() );
        assertNotEquals( "", actual.getPayload() );

        assertEquals( "application/json", actual.getContentType() );
        assertNull( actual.getPayloadEncoding() );
        assertNotEquals( "", actual.getTransportVersion() );
    }

    /* extractRawDataJson */

    @Test
    void extractRawDataJson_ParsesNewFormatCorrectly() throws JsonProcessingException
    {
        String result = dataTransformer.extractRawDataJson( DATALEVERANS_BODY );
        assertNotNull( result );
        assertFalse( result.isEmpty() );
        assertFalse( result.isBlank() );
        JsonNode resultNode = mapper.readTree( result );
        JsonNode expectedNode = mapper.readTree( EXPECTED_RAW_DATA_JSON_STRING );
        assertEquals( expectedNode, resultNode );
    }

    @Test
    void extractRawDataJson_ParsesOldFormatCorrectly() throws JsonProcessingException
    {
        String result = dataTransformer.extractRawDataJson( OLD_DATALEVERANS_BODY );
        assertNotNull( result );
        assertFalse( result.isEmpty() );
        assertFalse( result.isBlank() );
        JsonNode resultNode = mapper.readTree( result );
        JsonNode expectedNode = mapper.readTree( EXPECTED_RAW_DATA_JSON_STRING );
        assertEquals( expectedNode, resultNode );
    }

    /* convertToListWithRawDataJson */

    @Test
    void convertToListWithRawDataJson_ParsesCorrectly() throws JsonProcessingException
    {
        List<String> result = dataTransformer.convertToListWithRawDataJson( LIST_BODY_BYTES );
        assertNotNull( result );
        assertFalse( result.isEmpty() );
        assertEquals( 3, result.size() );
        JsonNode expectedNode = mapper.readTree( EXPECTED_RAW_DATA_JSON_STRING );
        JsonNode firstNode = mapper.readTree( result.get( 0 ) );
        JsonNode secondNode = mapper.readTree( result.get( 1 ) );
        JsonNode thirdNode = mapper.readTree( result.get( 2 ) );
        assertEquals( expectedNode, firstNode );
        assertEquals( expectedNode, secondNode );
        assertEquals( expectedNode, thirdNode );
    }


    @Test
    void extractRawDataJson_parses_rawdata_and_ignores_radata() throws JsonProcessingException
    {
        String payload = """
                {
                    "field": "value",
                    "rawData": {
                        "apa": "banan"
                    },
                    "radata": {
                        "frukt": "päron"
                    }
                }
                """;
        String expected = """
                {
                    "apa": "banan"
                }
                """;
        String result = dataTransformer.extractRawDataJson( payload.getBytes( StandardCharsets.UTF_8 ) );

        assertNotNull( result );
        assertFalse( result.isEmpty() );
        assertFalse( result.isBlank() );

        JsonNode resultNode = mapper.readTree( result );
        JsonNode expectedNode = mapper.readTree( expected );
        assertEquals( expectedNode, resultNode );
    }

    @Test
    void extractRawDataJson_parses_radata() throws JsonProcessingException
    {
        String payload = """
                {
                    "field": "value",
                    "radata": {
                        "frukt": "päron"
                    }
                }
                """;
        String expected = """
                {
                    "frukt": "päron"
                }
                """;
        String result = dataTransformer.extractRawDataJson( payload.getBytes( StandardCharsets.UTF_8 ) );

        assertNotNull( result );
        assertFalse( result.isEmpty() );
        assertFalse( result.isBlank() );

        JsonNode resultNode = mapper.readTree( result );
        JsonNode expectedNode = mapper.readTree( expected );
        assertEquals( expectedNode, resultNode );
    }

    @Test
    void extractRawDataJson_parses_root() throws JsonProcessingException
    {
        String payload = """
                {
                    "field": "value",
                    "field2": {
                        "field": "value"
                    }
                }
                """;
        String result = dataTransformer.extractRawDataJson( payload.getBytes( StandardCharsets.UTF_8 ) );

        assertNotNull( result );
        assertFalse( result.isEmpty() );
        assertFalse( result.isBlank() );

        JsonNode resultNode = mapper.readTree( result );
        JsonNode expectedNode = mapper.readTree( payload );
        assertEquals( expectedNode, resultNode );
    }

}
