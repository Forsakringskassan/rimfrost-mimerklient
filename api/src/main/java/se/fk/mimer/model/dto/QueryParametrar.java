package se.fk.mimer.model.dto;

import se.fk.mimer.exceptions.MimerKlientException;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.ZonedDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class QueryParametrar
{
    public static final Param<ZonedDateTime> FROM = Param.zonedDateTime( "from" );
    public static final Param<ZonedDateTime> TOM = Param.zonedDateTime( "tom" );
    public static final Param<String> KORRELATIONS_ID = Param.string( "korrelationsId" );
    public static final Param<String> S3PREFIX = Param.string( "s3prefix" );

    private static final Map<String, Param<?>> KNOWN = Stream.of( FROM, TOM, KORRELATIONS_ID, S3PREFIX )
            .collect( Collectors.toUnmodifiableMap( Param::name, Function.identity() ) );
    private final Map<Param<?>, Object> params = new LinkedHashMap<>();

    private QueryParametrar()
    {}

    public static QueryParametrar create()
    {
        return new QueryParametrar();
    }

    public QueryParametrar from( ZonedDateTime from )
    {
        return put( FROM, from);
    }

    public QueryParametrar tom( ZonedDateTime tom )
    {
        return put( TOM, tom );
    }

    public QueryParametrar korrelationsId( String korrelationsId )
    {
        return put( KORRELATIONS_ID, korrelationsId );
    }

    public QueryParametrar s3prefix( String s3prefix )
    {
        return put( S3PREFIX, s3prefix );
    }

    private <T> QueryParametrar put( Param<T> param, T value )
    {
        if( value != null && !(value instanceof String s && s.isBlank())) params.put( param, value );
        return this;
    }

    public <T> Optional<T> get( Param<T> param )
    {
        return Optional.ofNullable( param.type().cast( params.get( param ) ) );
    }

    public String toQueryString()
    {
        return params.isEmpty() ? "" : params.entrySet().stream()
                .map( e ->
                        URLEncoder.encode( e.getKey().name(), StandardCharsets.UTF_8 )
                        + "=" +
                        URLEncoder.encode( e.getKey().encode( e.getValue() ), StandardCharsets.UTF_8 ) )
                .collect( Collectors.joining( "&", "?", "" ) );
    }

    public static QueryParametrar parse( String rawQuery )
    {
        var query = create();
        if( rawQuery == null || rawQuery.isBlank() ) return query;
        for( var kvp : rawQuery.split( "&" ) )
        {
            var keyValue = kvp.split( "=", 2 );
            var key = URLDecoder.decode( keyValue[0], StandardCharsets.UTF_8 );
            var param = KNOWN.get( key );
            if( param == null ) throw new MimerKlientException( "Okänd parameter: " + key, null );
            if( keyValue.length == 2 ) query.putRaw( param, URLDecoder.decode( keyValue[1], StandardCharsets.UTF_8 ) );
        }
        return query;
    }

    private <T> void putRaw( Param<T> param, String raw )
    {
        put( param, param.decode( raw ) );
    }
}
