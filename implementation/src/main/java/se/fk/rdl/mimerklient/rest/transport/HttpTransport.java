package se.fk.rdl.mimerklient.rest.transport;

import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.utils.ErrorMessages;

import java.io.IOException;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;

public class HttpTransport
{
    private final HttpClient httpClient;
    private final Duration readTimeout;

    public HttpTransport( HttpClient httpClient, Duration readTimeout )
    {
        this.httpClient = httpClient;
        this.readTimeout = readTimeout;
    }

    public RawHttpResponse send( RawHttpRequest request )
    {
        try
        {
            HttpRequest.Builder builder = HttpRequest.newBuilder()
                    .uri( request.uri() );

            builder.timeout( readTimeout );

            if( request.headers() != null )
            {
                request.headers().forEach( builder::header );
            }

            builder.method(
                    request.method(),
                    request.body() != null
                            ? HttpRequest.BodyPublishers.ofString( request.body() )
                            : HttpRequest.BodyPublishers.noBody()
            );

            HttpResponse<String> response = httpClient.send(
                    builder.build(),
                    HttpResponse.BodyHandlers.ofString()
            );

            return new RawHttpResponse(
                    response.statusCode(),
                    response.body()
            );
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
}
