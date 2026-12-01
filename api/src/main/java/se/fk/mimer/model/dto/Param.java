package se.fk.mimer.model.dto;

import se.fk.mimer.exceptions.MimerKlientException;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;

public record Param<T>( String name, Class<T> type, Function<String, T> parser, Function<T, String> formatter )
{
    public static Param<String> string( String name )
    {
        return new Param<>( name, String.class, Function.identity(), Function.identity());
    }

    public static Param<ZonedDateTime> zonedDateTime( String name )
    {
        return new Param<>( name, ZonedDateTime.class, ZonedDateTime::parse, DateTimeFormatter.ISO_ZONED_DATE_TIME::format );
    }

    public T decode( String raw )
    {
        try
        {
            return parser.apply( raw );
        }
        catch( RuntimeException e )
        {
            throw new MimerKlientException( "Ogiltigt värde '%s' för parameter '%s'.".formatted( raw, name ), e  );
        }
    }

    public String encode( Object value )
    {
        return formatter.apply( type.cast( value ) );
    }
}
