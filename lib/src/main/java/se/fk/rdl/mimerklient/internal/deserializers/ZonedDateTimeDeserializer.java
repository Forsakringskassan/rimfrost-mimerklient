package se.fk.rdl.mimerklient.internal.deserializers;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ZonedDateTimeDeserializer extends JsonDeserializer<ZonedDateTime>
{
    //TODO: DONT LIKE HAVING 2 DESERIALISERS FOR THE SAME THING (SEE TIMEDESERIALIZER IN UTILS)
    // PROBLEM HERE IS THAT I DO NOT HAVE ACCESS TO THE DESERIALIZER AND MIMER EXCEPTIONS IN DATAMODELS.
    @Override
    public ZonedDateTime deserialize( JsonParser p, DeserializationContext ctxt ) throws IOException
    {
        String dateString = p.getText();
        try
        {
            return ZonedDateTime.parse( dateString, DateTimeFormatter.ISO_ZONED_DATE_TIME );
        }
        catch( DateTimeParseException e )
        {
            try
            {
                return LocalDateTime.parse( dateString ).atZone( ZoneId.of( "Europe/Stockholm" ) );
            }
            catch( DateTimeParseException e2 )
            {
                return LocalDate.parse( dateString ).atStartOfDay().atZone( ZoneId.of( "Europe/Stockholm" ) );
            }
        }
    }
}
