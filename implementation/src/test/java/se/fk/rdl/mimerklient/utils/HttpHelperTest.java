package se.fk.rdl.mimerklient.utils;

import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HttpHelperTest
{
    private static final HttpHelper helper = new HttpHelper( URI.create( "test/endpoint/" ) );
    private static final String expectedBaseUri = "test/endpoint/v2/dataleveranser/";


    @Test
    void buildURI_successful()
    {
        String uri = helper.buildURI( "Babana" ).toString();
        assertEquals( expectedBaseUri + "Babana", uri );
    }

}
