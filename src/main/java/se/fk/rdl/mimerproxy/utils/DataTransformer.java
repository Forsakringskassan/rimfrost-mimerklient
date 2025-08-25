package se.fk.rdl.mimerproxy.utils;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DataTransformer
{

    public String serialisera( String data )
    {
        return "{" + data + "}";
    }

    public String deserialisera( String data )
    {
        return data.replace( "{", "" );
    }

}
