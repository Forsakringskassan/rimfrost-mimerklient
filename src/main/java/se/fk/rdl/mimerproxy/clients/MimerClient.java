package se.fk.rdl.mimerproxy.clients;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient( baseUri = "http://mimer-utv.apps.fkdatadev.sfa.se/" )
public interface MimerClient
{

    @Path( "/v1/dataleveranser" )
    @POST
    void store( String data,
                @HeaderParam( "KORTNR" ) String kortnr,
                @HeaderParam( "AVSANDARE" ) String avsandare,
                @HeaderParam( "BREADCRUMB-ID" ) String breadcrumbId

    );

    @Path( "/v1/dataobjekt" )
    @GET
    String retrieve( String id,
                     @HeaderParam( "KORTNR" ) String kortnr,
                     @HeaderParam( "AVSANDARE" ) String avsandare,
                     @HeaderParam( "BREADCRUMB-ID" ) String breadcrumbId
    );

}
