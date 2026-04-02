package se.fk.rdl.mimerklient.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.codec.v1.api.Codec;
import se.fk.mimer.codec.v1.api.CodecComponents;
import se.fk.mimer.codec.v1.dto.Dataleverans;
import se.fk.mimer.codec.v1.jsonld.PayloadInspector;
import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.v1.person.EnskildNaringsidkare;
import se.fk.mimer.datamodel.v1.person.FysiskPerson;
import se.fk.mimer.datamodel.v1.produkt.RollIProdukt;
import se.fk.mimer.datamodel.v1.referensdata.produkt.Produktroller;
import se.fk.mimer.datamodel.v1.referensdata.yrkande.YrkandeStatus;
import se.fk.mimer.datamodel.v1.yrkande.RollIYrkande;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.factory.DataTransformerFactory;
import se.fk.rdl.mimerklient.factory.ObjectMapperFactory;
import se.fk.rdl.mimerklient.testmodels.ExtendedHandlaggning;
import se.fk.rdl.mimerklient.testmodels.ExtendedYrkande;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.ENCODE_DELIVERY_ERROR;

@MockitoSettings( strictness = Strictness.LENIENT )
@ExtendWith( MockitoExtension.class )
class DataTransformerTest
{
    static JsonReader reader = new JsonReader();
    private final ObjectMapper mapper = ObjectMapperFactory.defaultMapper();
    private static final DataTransformer dataTransformer = DataTransformerFactory.defaultTransformer();
    private static final String EXPECTED = reader.loadJsonAsString("rawData.json");
    private static final byte[] BODY = reader.loadJsonAsBytes("dataleverans.json");
    private static final byte[] OLD_BODY = reader.loadJsonAsBytes("oldDataleverans.json");
    private static final List<String> LIST_BODY = List.of(
                "eyJkYXRhIjp7ImlkIjoiMzk2ODVjYjItNDdjYi00MzAzLThmOGMtY2YyMWJjN2YzMjRjIiwicmV2aXNpb24iOjEsInlya2FuZGVTdGF0dXMiOiJZUktBVCIsImF2c2lrdCI6Ik5ZIiwiYW5kcmluZ3NvcnNhayI6bnVsbCwieXJrYW5kZURhdHVtIjoxNzc0ODc4MjMwLjUyNDg3NjMwMCwicGVyaW9kIjp7ImZyb20iOjE3NzQ0NDk4MzAuNTI0ODc2MzAwLCJ0b20iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwfSwiYmVzbHV0Ijp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiYXZzZXJLdW5kYmVob3YiOm51bGwsImJlc2x1dHNkYXR1bSI6bnVsbCwiYmVzbHV0c3R5cCI6bnVsbCwiYmVzbHV0c3V0ZmFsbCI6bnVsbCwiYmVzbHV0c2ZhdHRhcmVJZCI6bnVsbCwiYmVzbHV0RW5saWd0TGFncnVtIjpudWxsLCJiZXNsdXRhbmRlT3JnYW5pc2F0aW9uIjpudWxsLCJhdnNsYWdzQW5sZWRuaW5nIjpudWxsfSwiZGVsZ2l2bmluZyI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImRlbGdpdm5pbmdzZGF0dW0iOm51bGwsImRlbGdpdm5pbmdzdHlwIjpudWxsLCJiZXNsdXRJZCI6bnVsbH0sImF2c2VyRXJianVkYW5kZSI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImVyYmp1ZGFuZGVOYW1uIjpudWxsLCJwcm9kdWt0bmFtbiI6bnVsbCwiZXJianVkYW5kZXR5cCI6bnVsbH0sInByb2R1a3QiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJwcm9kdWt0bmFtbiI6bnVsbCwicm9sbGVyIjpudWxsLCJlcmJqdWRhbmRlbiI6e319LCJwZXJzb25lciI6W3siaWQiOm51bGwsInJldmlzaW9uIjowLCJrdW5kaWQiOm51bGwsInJvbGxJS3VuZGJlaG92IjpudWxsLCJwZXJzb25udW1tZXIiOm51bGwsInJvbGxJUHJvZHVrdCI6bnVsbCwiZW5za2lsZE5hcmluZ3NpZGthcmUiOm51bGx9XSwicHJvZHVjZXJhZGVSZXN1bHRhdCI6W10sInJvbGxlciI6bnVsbH0sInJhd0RhdGEiOnsiaWQiOiIzOTY4NWNiMi00N2NiLTQzMDMtOGY4Yy1jZjIxYmM3ZjMyNGMiLCJyZXZpc2lvbiI6MSwieXJrYW5kZVN0YXR1cyI6IllSS0FUIiwiYXZzaWt0IjoiTlkiLCJhbmRyaW5nc29yc2FrIjpudWxsLCJ5cmthbmRlRGF0dW0iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwLCJwZXJpb2QiOnsiZnJvbSI6MTc3NDQ0OTgzMC41MjQ4NzYzMDAsInRvbSI6MTc3NDg3ODIzMC41MjQ4NzYzMDB9LCJiZXNsdXQiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJhdnNlckt1bmRiZWhvdiI6bnVsbCwiYmVzbHV0c2RhdHVtIjpudWxsLCJiZXNsdXRzdHlwIjpudWxsLCJiZXNsdXRzdXRmYWxsIjpudWxsLCJiZXNsdXRzZmF0dGFyZUlkIjpudWxsLCJiZXNsdXRFbmxpZ3RMYWdydW0iOm51bGwsImJlc2x1dGFuZGVPcmdhbmlzYXRpb24iOm51bGwsImF2c2xhZ3NBbmxlZG5pbmciOm51bGx9LCJkZWxnaXZuaW5nIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZGVsZ2l2bmluZ3NkYXR1bSI6bnVsbCwiZGVsZ2l2bmluZ3N0eXAiOm51bGwsImJlc2x1dElkIjpudWxsfSwiYXZzZXJFcmJqdWRhbmRlIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZXJianVkYW5kZU5hbW4iOm51bGwsInByb2R1a3RuYW1uIjpudWxsLCJlcmJqdWRhbmRldHlwIjpudWxsfSwicHJvZHVrdCI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsInByb2R1a3RuYW1uIjpudWxsLCJyb2xsZXIiOm51bGwsImVyYmp1ZGFuZGVuIjp7fX0sInBlcnNvbmVyIjpbeyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImt1bmRpZCI6bnVsbCwicm9sbElLdW5kYmVob3YiOm51bGwsInBlcnNvbm51bW1lciI6bnVsbCwicm9sbElQcm9kdWt0IjpudWxsLCJlbnNraWxkTmFyaW5nc2lka2FyZSI6bnVsbH1dLCJwcm9kdWNlcmFkZVJlc3VsdGF0IjpbXSwicm9sbGVyIjpudWxsfX0=",
                "eyJkYXRhIjp7ImlkIjoiMzk2ODVjYjItNDdjYi00MzAzLThmOGMtY2YyMWJjN2YzMjRjIiwicmV2aXNpb24iOjEsInlya2FuZGVTdGF0dXMiOiJZUktBVCIsImF2c2lrdCI6Ik5ZIiwiYW5kcmluZ3NvcnNhayI6bnVsbCwieXJrYW5kZURhdHVtIjoxNzc0ODc4MjMwLjUyNDg3NjMwMCwicGVyaW9kIjp7ImZyb20iOjE3NzQ0NDk4MzAuNTI0ODc2MzAwLCJ0b20iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwfSwiYmVzbHV0Ijp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiYXZzZXJLdW5kYmVob3YiOm51bGwsImJlc2x1dHNkYXR1bSI6bnVsbCwiYmVzbHV0c3R5cCI6bnVsbCwiYmVzbHV0c3V0ZmFsbCI6bnVsbCwiYmVzbHV0c2ZhdHRhcmVJZCI6bnVsbCwiYmVzbHV0RW5saWd0TGFncnVtIjpudWxsLCJiZXNsdXRhbmRlT3JnYW5pc2F0aW9uIjpudWxsLCJhdnNsYWdzQW5sZWRuaW5nIjpudWxsfSwiZGVsZ2l2bmluZyI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImRlbGdpdm5pbmdzZGF0dW0iOm51bGwsImRlbGdpdm5pbmdzdHlwIjpudWxsLCJiZXNsdXRJZCI6bnVsbH0sImF2c2VyRXJianVkYW5kZSI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImVyYmp1ZGFuZGVOYW1uIjpudWxsLCJwcm9kdWt0bmFtbiI6bnVsbCwiZXJianVkYW5kZXR5cCI6bnVsbH0sInByb2R1a3QiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJwcm9kdWt0bmFtbiI6bnVsbCwicm9sbGVyIjpudWxsLCJlcmJqdWRhbmRlbiI6e319LCJwZXJzb25lciI6W3siaWQiOm51bGwsInJldmlzaW9uIjowLCJrdW5kaWQiOm51bGwsInJvbGxJS3VuZGJlaG92IjpudWxsLCJwZXJzb25udW1tZXIiOm51bGwsInJvbGxJUHJvZHVrdCI6bnVsbCwiZW5za2lsZE5hcmluZ3NpZGthcmUiOm51bGx9XSwicHJvZHVjZXJhZGVSZXN1bHRhdCI6W10sInJvbGxlciI6bnVsbH0sInJhd0RhdGEiOnsiaWQiOiIzOTY4NWNiMi00N2NiLTQzMDMtOGY4Yy1jZjIxYmM3ZjMyNGMiLCJyZXZpc2lvbiI6MSwieXJrYW5kZVN0YXR1cyI6IllSS0FUIiwiYXZzaWt0IjoiTlkiLCJhbmRyaW5nc29yc2FrIjpudWxsLCJ5cmthbmRlRGF0dW0iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwLCJwZXJpb2QiOnsiZnJvbSI6MTc3NDQ0OTgzMC41MjQ4NzYzMDAsInRvbSI6MTc3NDg3ODIzMC41MjQ4NzYzMDB9LCJiZXNsdXQiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJhdnNlckt1bmRiZWhvdiI6bnVsbCwiYmVzbHV0c2RhdHVtIjpudWxsLCJiZXNsdXRzdHlwIjpudWxsLCJiZXNsdXRzdXRmYWxsIjpudWxsLCJiZXNsdXRzZmF0dGFyZUlkIjpudWxsLCJiZXNsdXRFbmxpZ3RMYWdydW0iOm51bGwsImJlc2x1dGFuZGVPcmdhbmlzYXRpb24iOm51bGwsImF2c2xhZ3NBbmxlZG5pbmciOm51bGx9LCJkZWxnaXZuaW5nIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZGVsZ2l2bmluZ3NkYXR1bSI6bnVsbCwiZGVsZ2l2bmluZ3N0eXAiOm51bGwsImJlc2x1dElkIjpudWxsfSwiYXZzZXJFcmJqdWRhbmRlIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZXJianVkYW5kZU5hbW4iOm51bGwsInByb2R1a3RuYW1uIjpudWxsLCJlcmJqdWRhbmRldHlwIjpudWxsfSwicHJvZHVrdCI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsInByb2R1a3RuYW1uIjpudWxsLCJyb2xsZXIiOm51bGwsImVyYmp1ZGFuZGVuIjp7fX0sInBlcnNvbmVyIjpbeyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImt1bmRpZCI6bnVsbCwicm9sbElLdW5kYmVob3YiOm51bGwsInBlcnNvbm51bW1lciI6bnVsbCwicm9sbElQcm9kdWt0IjpudWxsLCJlbnNraWxkTmFyaW5nc2lka2FyZSI6bnVsbH1dLCJwcm9kdWNlcmFkZVJlc3VsdGF0IjpbXSwicm9sbGVyIjpudWxsfX0=",
                "eyJkYXRhIjp7ImlkIjoiMzk2ODVjYjItNDdjYi00MzAzLThmOGMtY2YyMWJjN2YzMjRjIiwicmV2aXNpb24iOjEsInlya2FuZGVTdGF0dXMiOiJZUktBVCIsImF2c2lrdCI6Ik5ZIiwiYW5kcmluZ3NvcnNhayI6bnVsbCwieXJrYW5kZURhdHVtIjoxNzc0ODc4MjMwLjUyNDg3NjMwMCwicGVyaW9kIjp7ImZyb20iOjE3NzQ0NDk4MzAuNTI0ODc2MzAwLCJ0b20iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwfSwiYmVzbHV0Ijp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiYXZzZXJLdW5kYmVob3YiOm51bGwsImJlc2x1dHNkYXR1bSI6bnVsbCwiYmVzbHV0c3R5cCI6bnVsbCwiYmVzbHV0c3V0ZmFsbCI6bnVsbCwiYmVzbHV0c2ZhdHRhcmVJZCI6bnVsbCwiYmVzbHV0RW5saWd0TGFncnVtIjpudWxsLCJiZXNsdXRhbmRlT3JnYW5pc2F0aW9uIjpudWxsLCJhdnNsYWdzQW5sZWRuaW5nIjpudWxsfSwiZGVsZ2l2bmluZyI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImRlbGdpdm5pbmdzZGF0dW0iOm51bGwsImRlbGdpdm5pbmdzdHlwIjpudWxsLCJiZXNsdXRJZCI6bnVsbH0sImF2c2VyRXJianVkYW5kZSI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImVyYmp1ZGFuZGVOYW1uIjpudWxsLCJwcm9kdWt0bmFtbiI6bnVsbCwiZXJianVkYW5kZXR5cCI6bnVsbH0sInByb2R1a3QiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJwcm9kdWt0bmFtbiI6bnVsbCwicm9sbGVyIjpudWxsLCJlcmJqdWRhbmRlbiI6e319LCJwZXJzb25lciI6W3siaWQiOm51bGwsInJldmlzaW9uIjowLCJrdW5kaWQiOm51bGwsInJvbGxJS3VuZGJlaG92IjpudWxsLCJwZXJzb25udW1tZXIiOm51bGwsInJvbGxJUHJvZHVrdCI6bnVsbCwiZW5za2lsZE5hcmluZ3NpZGthcmUiOm51bGx9XSwicHJvZHVjZXJhZGVSZXN1bHRhdCI6W10sInJvbGxlciI6bnVsbH0sInJhd0RhdGEiOnsiaWQiOiIzOTY4NWNiMi00N2NiLTQzMDMtOGY4Yy1jZjIxYmM3ZjMyNGMiLCJyZXZpc2lvbiI6MSwieXJrYW5kZVN0YXR1cyI6IllSS0FUIiwiYXZzaWt0IjoiTlkiLCJhbmRyaW5nc29yc2FrIjpudWxsLCJ5cmthbmRlRGF0dW0iOjE3NzQ4NzgyMzAuNTI0ODc2MzAwLCJwZXJpb2QiOnsiZnJvbSI6MTc3NDQ0OTgzMC41MjQ4NzYzMDAsInRvbSI6MTc3NDg3ODIzMC41MjQ4NzYzMDB9LCJiZXNsdXQiOnsiaWQiOm51bGwsInJldmlzaW9uIjowLCJhdnNlckt1bmRiZWhvdiI6bnVsbCwiYmVzbHV0c2RhdHVtIjpudWxsLCJiZXNsdXRzdHlwIjpudWxsLCJiZXNsdXRzdXRmYWxsIjpudWxsLCJiZXNsdXRzZmF0dGFyZUlkIjpudWxsLCJiZXNsdXRFbmxpZ3RMYWdydW0iOm51bGwsImJlc2x1dGFuZGVPcmdhbmlzYXRpb24iOm51bGwsImF2c2xhZ3NBbmxlZG5pbmciOm51bGx9LCJkZWxnaXZuaW5nIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZGVsZ2l2bmluZ3NkYXR1bSI6bnVsbCwiZGVsZ2l2bmluZ3N0eXAiOm51bGwsImJlc2x1dElkIjpudWxsfSwiYXZzZXJFcmJqdWRhbmRlIjp7ImlkIjpudWxsLCJyZXZpc2lvbiI6MCwiZXJianVkYW5kZU5hbW4iOm51bGwsInByb2R1a3RuYW1uIjpudWxsLCJlcmJqdWRhbmRldHlwIjpudWxsfSwicHJvZHVrdCI6eyJpZCI6bnVsbCwicmV2aXNpb24iOjAsInByb2R1a3RuYW1uIjpudWxsLCJyb2xsZXIiOm51bGwsImVyYmp1ZGFuZGVuIjp7fX0sInBlcnNvbmVyIjpbeyJpZCI6bnVsbCwicmV2aXNpb24iOjAsImt1bmRpZCI6bnVsbCwicm9sbElLdW5kYmVob3YiOm51bGwsInBlcnNvbm51bW1lciI6bnVsbCwicm9sbElQcm9kdWt0IjpudWxsLCJlbnNraWxkTmFyaW5nc2lka2FyZSI6bnVsbH1dLCJwcm9kdWNlcmFkZVJlc3VsdGF0IjpbXSwicm9sbGVyIjpudWxsfX0="
    );

    /* toYrkande() */

    @Test
    void toYrkande_successful()
    {
        UUID id = UUID.randomUUID();
        YrkandeStatus status = YrkandeStatus.YRKAT;

        ExtendedYrkande extendedYrkande = new ExtendedYrkande( "test", 123, false );
        extendedYrkande.setId( id );
        extendedYrkande.setYrkandeStatus( status );
        extendedYrkande.setPersoner( List.of(
                        new FysiskPerson(
                                UUID.randomUUID(),
                                UUID.randomUUID().toString(),
                                1,
                                "12312412312",
                                new RollIProdukt( UUID.randomUUID(), 1, "kundid", UUID.randomUUID(),
                                        Produktroller.PRODUKTAGARE ),
                                new EnskildNaringsidkare(),
                                Map.of( UUID.randomUUID(), new RollIYrkande() )
                        )
                )
        );

        Yrkande result = dataTransformer.toYrkande( extendedYrkande );

        assertNotNull( result );
        assertEquals( id, result.getId() );
        assertEquals( status, result.getYrkandeStatus().orElseThrow() );

        assertEquals( Yrkande.class, result.getClass() );
        assertNotEquals( ExtendedYrkande.class, result.getClass() );
    }

    /* toHandlaggning() */

    @Test
    void toHandlaggning_successful()
    {
        UUID id = UUID.randomUUID();

        ExtendedHandlaggning extendedHandlaggning = new ExtendedHandlaggning( "test", 123, false );
        extendedHandlaggning.setId( id );
        extendedHandlaggning.setArendeId( id.toString() );

        Handlaggning result = dataTransformer.toHandlaggning( extendedHandlaggning );

        assertNotNull( result );
        assertEquals( id, result.getId() );
        assertEquals( id.toString(), result.getArendeId().orElseThrow() );

        assertEquals( Handlaggning.class, result.getClass() );
        assertNotEquals( ExtendedHandlaggning.class, result.getClass() );
    }

    /* toDataleverans() */

    @Test
    void toDataleverans_successful()
    {
        UUID id = UUID.randomUUID();

        ExtendedYrkande extendedYrkande = new ExtendedYrkande( "test", 123, false );
        Yrkande yrkande = dataTransformer.toYrkande( extendedYrkande );

        ProducentMetadata metadata = new ProducentMetadata();
        metadata.setPublicerare( "abc" );
        metadata.setProducent( "abc" );
        metadata.setBreadcrumbId( id );
        metadata.setKorrelationsId( id.toString() );

        Dataleverans actual = dataTransformer.toDataLeverans( yrkande, extendedYrkande, metadata );

        //Validate metadata
        assertEquals( "abc", actual.getMetadata().getProducentId() );
        assertEquals( "abc", actual.getMetadata().getPublicerareId() );
        assertEquals( id.toString(), actual.getMetadata().getBreadcrumbId() );
        assertEquals( id.toString(), actual.getMetadata().getKorrelationsId() );

        assertNotNull( actual.getPayload() );
        assertNotEquals( "", actual.getPayload() );

        assertNotEquals( "", actual.getContentType() );
        assertNotEquals( "", actual.getPayloadEncoding() );
        assertNotEquals( "", actual.getTransportVersion() );
    }

    @Test
    void toDataleverans_throws()
    {
        Codec codec = mock( Codec.class );
        PayloadInspector inspector = mock ( PayloadInspector.class );
        CodecComponents components = new CodecComponents( codec, inspector );
        DataTransformer transformer = new DataTransformer( components );

        ExtendedYrkande extendedYrkande = new ExtendedYrkande( "test", 123, false );
        Yrkande yrkande = dataTransformer.toYrkande( extendedYrkande );
        ProducentMetadata metadata = new ProducentMetadata();
        metadata.setPublicerare( "abc" );
        metadata.setProducent( "abc" );
        metadata.setBreadcrumbId( UUID.randomUUID() );
        metadata.setKorrelationsId( UUID.randomUUID().toString() );

        when( codec.encode( any() ) )
                .thenThrow( new IllegalArgumentException( "BOOM!" ) );

        MimerKlientException ex = assertThrows(
                MimerKlientException.class,
                () -> transformer.toDataLeverans( yrkande, extendedYrkande, metadata )
        );

        assertTrue( ex.getMessage().contains( ENCODE_DELIVERY_ERROR ) );
    }

    @Test
    void toRawDataUtf8ParsesNewFormatCorrectly() throws JsonProcessingException {
        String result = dataTransformer.toRawDataUtf8String( BODY );
        assertNotNull( result );
        assertFalse( result.isEmpty() );
        assertFalse( result.isBlank() );
        JsonNode resultNode = mapper.readTree( result );
        JsonNode expectedNode = mapper.readTree( EXPECTED );
        assertEquals( expectedNode, resultNode );
    }

    @Test
    void toRawDataUtf8ParsesOldFormatCorrectly() throws JsonProcessingException
    {
        String result = dataTransformer.toRawDataUtf8String( OLD_BODY );
        assertNotNull( result );
        assertFalse( result.isEmpty() );
        assertFalse( result.isBlank() );
        JsonNode resultNode = mapper.readTree( result );
        JsonNode expectedNode = mapper.readTree( EXPECTED );
        assertEquals( expectedNode, resultNode );
    }

    @Test
    void toByteArrayFromStringListParsesCorrectly() throws JsonProcessingException
    {
        List<String> result = dataTransformer.toByteArrayFromStringList( LIST_BODY );
        assertNotNull( result );
        assertFalse( result.isEmpty() );
        assertEquals( 3, result.size() );
        JsonNode expectedNode = mapper.readTree( EXPECTED );
        JsonNode firstNode = mapper.readTree( result.get( 0 ) );
        JsonNode secondNode = mapper.readTree( result.get( 1 ) );
        JsonNode thirdNode = mapper.readTree( result.get( 2 ) );
        assertEquals( expectedNode, firstNode );
        assertEquals( expectedNode, secondNode );
        assertEquals( expectedNode, thirdNode );
    }

}
