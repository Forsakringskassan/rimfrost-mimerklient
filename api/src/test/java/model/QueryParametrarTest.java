package model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.dto.Param;
import se.fk.mimer.model.dto.QueryParametrar;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class QueryParametrarTest
{

    private static final ZoneId STOCKHOLM = ZoneId.of( "Europe/Stockholm" );
    private static final ZonedDateTime TIME = ZonedDateTime.of( 2026, 10, 23, 14, 30, 0, 0, STOCKHOLM );
    private static final String ENCODED_TIME = "2026-10-23T14%3A30%3A00%2B02%3A00%5BEurope%2FStockholm%5D&";
    private static final String KORRELATIONS_ID = "korr-abc-123";
    private static final String S3PREFIX = "apa/banan";
    private static final String URL_S3PREFIX = "apa%2Fbanan";

    private Param<ZonedDateTime> param = Param.zonedDateTime( "from" );

    static Stream<Arguments> validInputs()
    {
        return Stream.of(
                arguments( "2026-10-23T14:30:00+02:00[Europe/Stockholm]", TIME ),
                arguments( "2026-10-23T14:30+02:00[Europe/Stockholm]", TIME ),
                arguments( "2026-10-23T14:30:00.123456789+02:00[Europe/Stockholm]", TIME.withNano( 123_456_789 ) ),
                arguments( "2026-01-15T10:00:00+01:00[Europe/Stockholm]", ZonedDateTime.of( 2026, 1, 15, 10, 0, 0
                        , 0, STOCKHOLM ) ),
                arguments( "2026-10-23T14:30:00+02:00", TIME.withZoneSameLocal( ZoneOffset.ofHours( 2 ) ) ),
                arguments( "2026-10-23T12:30:00Z", TIME.withZoneSameInstant( ZoneOffset.UTC ) ),
                arguments( "2026-10-23T12:30:00Z[UTC]", TIME.withZoneSameInstant( ZoneId.of( "UTC" ) ) ),
                arguments( "2028-02-29T00:00:00+01:00[Europe/Stockholm]", ZonedDateTime.of( 2028, 2, 29, 0, 0, 0,
                        0, STOCKHOLM ) ) );
    }

    @ParameterizedTest( name = "{0}" )
    @MethodSource( "validInputs" )
    void parsesValidFormats( String raw, ZonedDateTime expected )
    {
        assertEquals( expected, param.decode( raw ) );
    }

    @Test
    void offsetWinsOverLocalTimeWhenItContradictsTheRegion()
    {
        // +05:00 gäller inte i Stockholm, så ögonblicket behålls och lokal tid räknas om
        var parsed = param.decode( "2026-10-23T14:30:00+05:00[Europe/Stockholm]" );
        assertEquals( ZonedDateTime.of( 2026, 10, 23, 11, 30, 0, 0, STOCKHOLM ), parsed );
    }

    @Test
    void timeInSpringGapIsShiftedForward()
    {
        // 02:30 existerar inte natten då sommartid börjar
        var parsed = param.decode( "2026-03-29T02:30:00+01:00[Europe/Stockholm]" );
        assertEquals( LocalDateTime.of( 2026, 3, 29, 3, 30 ), parsed.toLocalDateTime() );
        assertEquals( ZoneOffset.ofHours( 2 ), parsed.getOffset() );
    }

    @Test
    void offsetDisambiguatesTimeInAutumnOverlap()
    {
        // 02:30 inträffar två gånger natten då sommartid slutar
        var summer = param.decode( "2026-10-25T02:30:00+02:00[Europe/Stockholm]" );
        var winter = param.decode( "2026-10-25T02:30:00+01:00[Europe/Stockholm]" );
        assertEquals( summer.toLocalDateTime(), winter.toLocalDateTime() );
        assertEquals( summer.toInstant().plusSeconds( 3600 ), winter.toInstant() );
    }

    @ParameterizedTest( name = "\"{0}\"" )
    @ValueSource( strings = {
            "",
            "inte ett datum",
            "2026-10-23",
            "2026-10-23T14:30:00",
            "2026-10-23 14:30:00+02:00",
            "2026-13-01T10:00:00+01:00",
            "2026-02-30T10:00:00+01:00",
            "2027-02-29T10:00:00+01:00",
            "2026-10-23T25:00:00+02:00",
            "2026-10-23T14:60:00+02:00",
            "2026-10-23T14:30:00+19:00",
            "2026-10-23T14:30:00+02:00[Mars/Olympus]",
            "2026-10-23T14:30:00+02:00[Europe/Stockholm"
    } )
    void rejectsInvalidInput( String raw )
    {
        var e = assertThrows( MimerKlientException.class, () -> param.decode( raw ) );
        assertEquals( "Ogiltigt värde '%s' för parameter 'from'.".formatted( raw ), e.getMessage() );
        assertInstanceOf( DateTimeParseException.class, e.getCause() );
    }

    @Test
    void rejectsNull()
    {
        var e = assertThrows( MimerKlientException.class, () -> param.decode( null ) );
        assertInstanceOf( NullPointerException.class, e.getCause() );
    }

    static Stream<Arguments> values()
    {
        return Stream.of(
                arguments( TIME, "2026-10-23T14:30:00+02:00[Europe/Stockholm]" ),
                arguments( TIME.withNano( 123_000_000 ), "2026-10-23T14:30:00.123+02:00[Europe/Stockholm]" ),
                arguments( TIME.withZoneSameLocal( ZoneOffset.ofHours( 2 ) ), "2026-10-23T14:30:00+02:00" ),
                arguments( TIME.withZoneSameInstant( ZoneOffset.UTC ), "2026-10-23T12:30:00Z" ),
                arguments( TIME.withZoneSameInstant( ZoneId.of( "UTC" ) ), "2026-10-23T12:30:00Z[UTC]" ) );
    }

    @ParameterizedTest( name = "{1}" )
    @MethodSource( "values" )
    void encodesInIsoZonedFormat( ZonedDateTime value, String expected )
    {
        assertEquals( expected, param.encode( value ) );
    }

    @ParameterizedTest( name = "{1}" )
    @MethodSource( "values" )
    void roundTripsWithoutLoss( ZonedDateTime value, String ignored )
    {
        assertEquals( value, param.decode( param.encode( value ) ) );
    }


    @Test
    void emptyQueryGivesEmptyString()
    {
        QueryParametrar q = QueryParametrar.create();
        assertEquals( "", q.toQueryString() );
    }

    @Test
    void allParametersAreStoredAndEncodedInInsertionOrder()
    {
        var query = QueryParametrar.create()
                .from( TIME ).tom( TIME ).korrelationsId( KORRELATIONS_ID ).s3prefix( S3PREFIX );

        assertEquals( Optional.of( TIME ), query.get( QueryParametrar.FROM ) );
        assertEquals( Optional.of( TIME ), query.get( QueryParametrar.TOM ) );
        assertEquals( Optional.of( KORRELATIONS_ID ), query.get( QueryParametrar.KORRELATIONS_ID ) );
        assertEquals( Optional.of( S3PREFIX ), query.get( QueryParametrar.S3PREFIX ) );
        assertEquals( "?from=" + ENCODED_TIME + "tom=" + ENCODED_TIME + "korrelationsId=korr-abc-123&s3prefix=" + URL_S3PREFIX,
                query.toQueryString() );
    }

    @Test
    void roundTripsThroughQueryString()
    {
        var original =
                QueryParametrar.create().s3prefix( S3PREFIX ).korrelationsId( KORRELATIONS_ID ).from( TIME ).toQueryString();
        assertEquals( original, QueryParametrar.parse( original.substring( 1 ) ).toQueryString() );
    }

    @ParameterizedTest
    @ValueSource( strings = { "korrelationsId", "korrelationsId=" } )
    void parameterWithoutValueIsIgnored( String raw )
    {
        QueryParametrar q = QueryParametrar.create();
        assertEquals( Optional.empty(), q.parse( raw ).get( QueryParametrar.KORRELATIONS_ID ) );
    }

    @Test
    void unknownParameterIsRejected()
    {
        var e = assertThrows( MimerKlientException.class, () -> QueryParametrar.parse( "tem=backend" ) );
        assertEquals( "Okänd parameter: tem", e.getMessage() );
    }

    @Test
    void invalidValueIsRejected()
    {
        QueryParametrar q = QueryParametrar.create();
        var e = assertThrows( MimerKlientException.class, () -> q.parse( "from=apa" ) );
        assertEquals( "Ogiltigt värde 'apa' för parameter 'from'.", e.getMessage() );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource( strings = { " ", "\t" } )
    void nullAndBlankStringsAreIgnored( String value )
    {
        var query = QueryParametrar.create().korrelationsId( value );
        assertEquals( Optional.empty(), query.get( QueryParametrar.KORRELATIONS_ID ) );
        assertEquals( "", query.toQueryString() );
    }

    @Test
    void nullNonStringValuesAreIgnored()
    {
        QueryParametrar q = QueryParametrar.create().s3prefix( null ).korrelationsId( null );
        assertEquals( "", q.toQueryString() );
    }

    @Test
    void sameParameterTwiceKeepsLastValue()
    {
        assertEquals( Optional.of( "banan/mun" ),
                QueryParametrar.create().s3prefix( "apa/banan" ).s3prefix( "banan/mun" ).get( QueryParametrar.S3PREFIX ) );
    }

    @Test
    void rejectsValueOfWrongType()
    {
        assertThrows( ClassCastException.class, () -> param.encode( LocalDateTime.of( 2026, 10, 23, 14, 30 ) ) );
    }

    @Test
    void string()
    {
        assertEquals( "backend", Param.string( "team" ).decode( "backend" ) );
        assertEquals( "backend", Param.string( "team" ).encode( "backend" ) );
    }

    @Test
    void parsesAndConvertsAllTypes()
    {
        var query =
                QueryParametrar.parse(
                        "from=" + ENCODED_TIME +
                                "tom=" + ENCODED_TIME +
                                "korrelationsId=korr-abc-123&s3prefix=apa/banan" );

        assertEquals( Optional.of( TIME ), query.get( QueryParametrar.FROM ) );
        assertEquals( Optional.of( TIME ), query.get( QueryParametrar.TOM ) );
        assertEquals( Optional.of( "korr-abc-123" ), query.get( QueryParametrar.KORRELATIONS_ID ) );
        assertEquals( Optional.of( "apa/banan" ), query.get( QueryParametrar.S3PREFIX ) );
    }

}
