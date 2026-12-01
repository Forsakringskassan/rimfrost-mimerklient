package se.fk.rdl.mimerklient.utils;

import java.net.URI;

public class HttpHelper
{
    private final URI baseURI;

    public HttpHelper( URI baseURI )
    {
        this.baseURI = baseURI;
    }
    /**
     * Builds a URI containing baseURI + ROOT-PATH + Path suffix
     *
     * @param suffix endpoint path. Must not start with a '/'
     * @return A new URI containing the full endpoint path
     */
    public URI buildURI( String suffix )
    {
        return baseURI.resolve( "v2/dataleveranser/" + suffix );
    }
}
