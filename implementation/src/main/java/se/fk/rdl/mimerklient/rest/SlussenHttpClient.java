package se.fk.rdl.mimerklient.rest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import se.fk.mimer.codec.v1.dto.Dataleverans;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.factory.ObjectMapperFactory;
import se.fk.rdl.mimerklient.rest.common.Parameters;
import se.fk.rdl.mimerklient.rest.dto.HttpProblem;
import se.fk.rdl.mimerklient.utils.ErrorMessages;

import java.io.IOException;
import java.net.ConnectException;
import java.net.URI;
import java.net.UnknownHostException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;

public class SlussenHttpClient implements SlussenClient
{

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final URI baseURI;
    private final Duration readTimeout;

    public SlussenHttpClient( HttpClient httpClient, URI baseURI, Duration readTimeout )
    {
        this.httpClient = httpClient;
        this.objectMapper = ObjectMapperFactory.defaultMapper();
        this.baseURI = baseURI.normalize();
        this.readTimeout = readTimeout;
    }

    @Override
    public String processYrkandeDataleverans( String avsandare, String breadcrumbId, String kortNummer,
                                              Dataleverans dataLeverans )
    {
        String json = toJson( dataLeverans );
        URI uri = buildURI( "yrkanden" );
        HttpRequest request = createPostRequest( uri, avsandare, breadcrumbId, kortNummer, json );
        return send( request ).body();
    }

    @Override
    public String processHandlaggningDataleverans( String avsandare, String breadcrumbId, String kortNummer,
                                                   Dataleverans dataLeverans )
    {
        String json = toJson( dataLeverans );
        URI uri = buildURI( "handlaggningar" );
        HttpRequest request = createPostRequest( uri, avsandare, breadcrumbId, kortNummer, json );
        return send( request ).body();
    }

    @Override
    public String getDataleveransByKorrelationId( String avsandare, String kortNummer, String breadcrumbId,
                                                  String konsument, String korrelationsId )
    {
        URI uri = buildURI( "korrelationsid/" + korrelationsId );
        HttpRequest request = createGetRequest( uri, konsument, avsandare, breadcrumbId, kortNummer );
        return send( request ).body();
    }

    @Override
    public String getDataDeliveryFromS3( String avsandare, String kortNummer, String breadcrumbId, String konsument,
                                         String uuid )
    {
        URI uri = buildURI( uuid );
        HttpRequest request = createGetRequest( uri, konsument, avsandare, breadcrumbId, kortNummer );
        return send( request ).body();
    }

    private HttpRequest createPostRequest( URI uri, String avsandare, String breadcrumbId, String kortNummer,
                                           String json )
    {
        return HttpRequest.newBuilder()
                .uri( uri )
                .header( "Content-Type", "application/ld+json" )
                .header( Parameters.Headers.AVSANDARE, avsandare )
                .header( Parameters.Headers.KORTNR, kortNummer )
                .header( Parameters.Headers.BREADCRUMB, breadcrumbId )
                .POST( HttpRequest.BodyPublishers.ofString( json ) )
                .timeout( readTimeout )
                .build();
    }

    private HttpRequest createGetRequest( URI uri, String konsument, String avsandare, String breadcrumbId,
                                          String kortNummer )
    {
        return HttpRequest.newBuilder()
                .uri( uri )
                .header( "Content-Type", "application/ld+json" )
                .header( Parameters.Headers.AVSANDARE, avsandare )
                .header( Parameters.Headers.KORTNR, kortNummer )
                .header( Parameters.Headers.BREADCRUMB, breadcrumbId )
                .header( Parameters.Headers.KONSUMENT, konsument )
                .GET()
                .timeout( readTimeout )
                .build();
    }

    private HttpResponse<String> send( HttpRequest request )
    {
        try
        {
            HttpResponse<String> response =
                    httpClient.send( request, HttpResponse.BodyHandlers.ofString() );

            if( response.statusCode() < 200 || response.statusCode() >= 300 )
            {
                throw mapHttpProblem( response );
            }

            return response;

        }
        catch( HttpTimeoutException e )
        {
            throw new MimerKlientException(
                    ErrorMessages.Http.TIMEOUT,
                    504,
                    e
            );
        }
        catch( ConnectException e )
        {
            throw new MimerKlientException(
                    ErrorMessages.Http.CONNECTION,
                    503,
                    e
            );
        }
        catch( UnknownHostException e )
        {
            throw new MimerKlientException(
                    ErrorMessages.Http.UNKNOWN_HOST,
                    502,
                    e
            );
        }
        catch( InterruptedException e )
        {
            Thread.currentThread().interrupt();
            throw new MimerKlientException(
                    ErrorMessages.Http.INTERRUPTED,
                    500,
                    e
            );
        }
        catch( IOException e )
        {
            throw new MimerKlientException(
                    ErrorMessages.Http.IO,
                    502,
                    e
            );
        }
    }

    /**
     * Builds a URI containing baseURI + ROOT-PATH + Path
     *
     * @param path endpoint path. Must not start with a '/'
     * @return A new URI containing the full endpoint path
     */
    private URI buildURI( String path )
    {
        return baseURI.resolve( "dataleveranser/v1/" + path );
    }

    private String toJson( Object data )
    {
        try
        {
            return objectMapper.writeValueAsString( data );
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( "Misslyckades att parsa data till json: ", e );
        }
    }

    private MimerKlientException mapHttpProblem( HttpResponse<String> response )
    {
        try
        {
            HttpProblem problem = objectMapper.readValue( response.body(), HttpProblem.class );
            return new MimerKlientException(
                    ErrorMessages.Http.COMMON + problem.toErrorMessage(),
                    response.statusCode()
            );
        }
        catch( JsonProcessingException ignored )
        {
        }
        return new MimerKlientException(
                "Anropet mot Mimer misslyckades med statuskod: " + response.statusCode(),
                response.statusCode()
        );
    }
}
