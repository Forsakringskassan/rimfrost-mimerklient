package se.fk.rdl.mimerklient.utils;

import lombok.NoArgsConstructor;
import se.fk.mimer.exceptions.MimerKlientException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@NoArgsConstructor
public class JsonReader
{

    public byte[] loadJsonAsBytes( String name )
    {
        try( InputStream is = getClass().getClassLoader().getResourceAsStream( name ) )
        {
            if( is == null )
            {
                throw new RuntimeException( "File not found in resources" );
            }
            return is.readAllBytes();
        }
        catch( IOException e )
        {
            throw new MimerKlientException( "Error loading JSON file as Byte[].", e );
        }
    }

    public String loadJsonAsString( String name )
    {
        return new String( loadJsonAsBytes( name ), StandardCharsets.UTF_8 );
    }
}