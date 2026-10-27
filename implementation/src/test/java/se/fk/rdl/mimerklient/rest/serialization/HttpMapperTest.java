package se.fk.rdl.mimerklient.rest.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.factory.ObjectMapperFactory;
import se.fk.rdl.mimerklient.fixtures.Fixtures;
import se.fk.rdl.mimerklient.rest.dto.DataleveransRespons;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Details;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Metadata;
import se.fk.rdl.mimerklient.rest.dto.GetDataleveransV2Response;
import se.fk.rdl.mimerklient.rest.dto.HttpProblem;
import se.fk.rdl.mimerklient.rest.dto.ListaDataleveranserV2Response;
import se.fk.rdl.mimerklient.rest.transport.RawHttpResponse;
import se.fk.rdl.mimerklient.utils.ErrorMessages;
import se.fk.rdl.mimerklient.utils.JsonValidator;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HttpMapperTest
{

    HttpMapper httpMapper = new HttpMapper();
    ObjectMapper mapper = ObjectMapperFactory.defaultMapper();

    /* toJson */

    @Test
    void toJson_successful()
    {
        Yrkande yrkande = Fixtures.createYrkande();
        String json = assertDoesNotThrow( () -> JsonValidator.toJson( yrkande ) );
        assertNotEquals( "", json );
        assertNotNull( json );
    }

    /* from JSON */
    @Test
    void dataleveransV2Details_fromJson()
    {
        DataleveransV2Details details = Fixtures.createDetails();
        String json = JsonValidator.toJson( details );
        assertDoesNotThrow( () -> {
            DataleveransV2Details fromJson = mapper.readValue( json, DataleveransV2Details.class );

            assertNotNull( fromJson );
            assertEquals( details.toString(), fromJson.toString() );
        } );
    }

    @Test
    void listaDataleveranserV2Response_fromJson()
    {
        ListaDataleveranserV2Response lista = Fixtures.createListResponse();
        String json = JsonValidator.toJson( lista );
        assertDoesNotThrow( () -> {
            ListaDataleveranserV2Response fromJson = mapper.readValue( json, ListaDataleveranserV2Response.class );

            assertNotNull( fromJson );
            assertEquals( lista.toString(), fromJson.toString() );
        } );
    }

    @Test
    void getDataleveransV2Response_fromJson()
    {
        GetDataleveransV2Response response = Fixtures.createGetResponse();
        String json = JsonValidator.toJson( response );
        assertDoesNotThrow( () -> {
            GetDataleveransV2Response fromJson = mapper.readValue( json, GetDataleveransV2Response.class );

            assertNotNull( fromJson );
            assertEquals( response.toString(), fromJson.toString() );
        } );
    }

    @Test
    void dataleveransV2Metadata_fromJson()
    {
        DataleveransV2Metadata meta = Fixtures.createMetadata();
        String json = JsonValidator.toJson( meta );
        assertDoesNotThrow( () -> {
            DataleveransV2Metadata fromJson = mapper.readValue( json, DataleveransV2Metadata.class );

            assertNotNull( fromJson );
            assertEquals( meta.toString(), fromJson.toString() );
        } );
    }

    /* toDataleveransRespons */

    @Test
    void toDataleveransV2Response_successful()
    {
        GetDataleveransV2Response expected = Fixtures.createGetResponse();
        String data = JsonValidator.toJson( expected );
        GetDataleveransV2Response actual = httpMapper.toDataleveransV2Respons( data );
        assertEquals( expected, actual );
        assertTrue( actual.isValid() );
    }

    @Test
    void toDataleveransV2Response_throws()
    {
        String data = """
                "this-will": "throw-an-error"
                """;
        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> httpMapper.toDataleveransV2Respons( data )
        );
        assertTrue( thrown.getMessage().contains( ErrorMessages.DATALEVERANS_RESPONSE_PARSE_ERROR ) );
    }

    @Test
    void toDataleveransRespons_invalid()
    {
        DataleveransRespons expected = DataleveransRespons.builder().build();
        String data = JsonValidator.toJson( expected );
        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> httpMapper.toDataleveransV2Respons( data )
        );
        assertTrue( thrown.getMessage().contains( ErrorMessages.DATALEVERANS_RESPONSE_INVALID_ERROR ) );
        assertFalse( expected.isValid() );
    }

    /* mapHttpProblem */

    @Test
    void mapHttpProblem_successfulParse()
    {
        HttpProblem problem = HttpProblem.builder()
                .title( "title" )
                .detail( "detail" )
                .message( "message" )
                .status( "status" )
                .statusCode( 401L )
                .build();
        String body = JsonValidator.toJson( problem );
        RawHttpResponse rawHttpResponse = new RawHttpResponse( 401, body );

        MimerKlientException ex = httpMapper.mapHttpProblem( rawHttpResponse );

        assertEquals( 401, ex.getHttpStatusCode() );
        assertTrue( ex.getMessage().contains( ErrorMessages.Http.COMMON ) );
        assertTrue( ex.getMessage().contains( problem.toErrorMessage() ) );
    }

    @Test
    void mapHttpProblem_unSuccessfulParse()
    {
        String body = "test body";
        RawHttpResponse rawHttpResponse = new RawHttpResponse( 403, body );

        MimerKlientException ex = httpMapper.mapHttpProblem( rawHttpResponse );

        assertEquals( 403, ex.getHttpStatusCode() );
        assertTrue( ex.getMessage().contains( "403" ) );
        assertFalse( ex.getMessage().contains( body ) );
    }
}
