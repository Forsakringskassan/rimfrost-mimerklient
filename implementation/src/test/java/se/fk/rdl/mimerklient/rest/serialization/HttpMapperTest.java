package se.fk.rdl.mimerklient.rest.serialization;

import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.fixtures.Fixtures;
import se.fk.rdl.mimerklient.rest.dto.DataleveransRespons;
import se.fk.rdl.mimerklient.rest.dto.HttpProblem;
import se.fk.rdl.mimerklient.rest.transport.RawHttpResponse;
import se.fk.rdl.mimerklient.utils.ErrorMessages;
import se.fk.rdl.mimerklient.utils.TestUtils;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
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

    private static final TestUtils utils = new TestUtils();

    /* toJson */

    @Test
    void toJson_successful()
    {
        Yrkande yrkande = Fixtures.createYrkande();
        String json = assertDoesNotThrow( () -> httpMapper.toJson( yrkande ) );
        assertNotEquals( "", json );
        assertNotNull( json );
    }

    /* toDataleveransRespons */

    @Test
    void toDataleveransRespons_successful()
    {
        DataleveransRespons expected = Fixtures.createDataleveransRespons();
        String data = utils.toJson( expected );
        DataleveransRespons actual = httpMapper.toDataleveransRespons( data );
        assertEquals( expected, actual );
        assertTrue( actual.isValid() );
    }

    @Test
    void toDataleveransRespons_throws()
    {
        String data = """
                "this-will": "throw-an-error"
                """;
        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> httpMapper.toDataleveransRespons( data )
        );
        assertTrue( thrown.getMessage().contains( ErrorMessages.DATALEVERANS_RESPONSE_PARSE_ERROR ) );
    }

    @Test
    void toDataleveransRespons_invalid()
    {
        DataleveransRespons expected = DataleveransRespons.builder().build();
        String data = utils.toJson( expected );
        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> httpMapper.toDataleveransRespons( data )
        );
        assertTrue( thrown.getMessage().contains( ErrorMessages.DATALEVERANS_RESPONSE_INVALID_ERROR ) );
        assertFalse( expected.isValid() );
    }

    /* toBytes */

    @Test
    void toBytes_successful()
    {
        String input = """
                {
                "test": "test"
                }
                """;

        byte[] result = httpMapper.toBytes(input);

        assertArrayEquals(
                input.getBytes(StandardCharsets.UTF_8),
                result
        );
    }

    /* toListWithBytes */

    @Test
    void toListWithBytes_successful()
    {
        List<byte[]> expected = List.of(
                "item1".getBytes( StandardCharsets.UTF_8 ),
                "item2".getBytes( StandardCharsets.UTF_8 ),
                "item3".getBytes( StandardCharsets.UTF_8 ),
                "item4".getBytes( StandardCharsets.UTF_8 )
        );

        List<String> d = List.of(
                Base64.getEncoder().encodeToString( "item1".getBytes( StandardCharsets.UTF_8 ) ),
                Base64.getEncoder().encodeToString( "item2".getBytes( StandardCharsets.UTF_8 ) ),
                Base64.getEncoder().encodeToString( "item3".getBytes( StandardCharsets.UTF_8 ) ),
                Base64.getEncoder().encodeToString( "item4".getBytes( StandardCharsets.UTF_8 ) )
        );

        String data = utils.toJson( d );
        List<byte[]> actual = httpMapper.toListWithBytes( data );

        assertEquals( expected.size(), actual.size() );
        for( int i = 0; i < expected.size(); i++ )
        {
            assertArrayEquals( expected.get( i ), actual.get( i ) );
        }
    }

    @Test
    void toListWithBytes_throws()
    {
        String data = """
                {
                "this-a-valid-string-list": false
                }
                """;
        MimerKlientException thrown = assertThrows(
                MimerKlientException.class,
                () -> httpMapper.toListWithBytes( data )
        );
        assertTrue( thrown.getMessage().contains( ErrorMessages.DATALEVERANS_RESPONSE_PARSE_ERROR ) );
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
        String body = utils.toJson( problem );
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
