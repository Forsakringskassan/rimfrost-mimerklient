package se.fk.rdl.mimerklient.rest.client;

import se.fk.mimer.datamodel.fixtures.dto.Dataleverans;
import se.fk.rdl.mimerklient.rest.common.Parameters;
import se.fk.rdl.mimerklient.rest.dto.DataleveransRespons;
import se.fk.rdl.mimerklient.rest.serialization.HttpMapper;
import se.fk.rdl.mimerklient.rest.transport.HttpTransport;
import se.fk.rdl.mimerklient.rest.transport.RawHttpRequest;
import se.fk.rdl.mimerklient.rest.transport.RawHttpResponse;

import java.net.URI;
import java.util.List;
import java.util.Map;

public class SlussenHttpClient implements SlussenClient
{

    private final HttpTransport httpTransport;
    private final HttpMapper mapper;
    private final URI baseURI;

    public SlussenHttpClient( HttpTransport httpTransport, HttpMapper mapper, URI baseURI )
    {
        this.httpTransport = httpTransport;
        this.mapper = mapper;
        this.baseURI = baseURI.normalize();
    }

    @Override
    public DataleveransRespons processYrkandeDataleverans( String avsandare, String breadcrumbId, String kortNummer,
                                                           Dataleverans dataLeverans )
    {
        String json = mapper.toJson( dataLeverans );

        RawHttpRequest request = new RawHttpRequest(
                "POST",
                buildURI( "yrkanden" ),
                Map.of(
                        "Content-Type", "application/ld+json",
                        Parameters.Headers.AVSANDARE, avsandare,
                        Parameters.Headers.KORTNR, kortNummer,
                        Parameters.Headers.BREADCRUMB, breadcrumbId
                ),
                json
        );

        RawHttpResponse response = httpTransport.send( request );
        if( !response.isSuccessful() )
        {
            throw mapper.mapHttpProblem( response );
        }

        return mapper.toDataleveransRespons( response.body() );
    }

    @Override
    public DataleveransRespons processHandlaggningDataleverans( String avsandare, String breadcrumbId,
                                                                String kortNummer,
                                                                Dataleverans dataLeverans )
    {
        String json = mapper.toJson( dataLeverans );

        RawHttpRequest request = new RawHttpRequest(
                "POST",
                buildURI( "handlaggningar" ),
                Map.of(
                        "Content-Type", "application/ld+json",
                        Parameters.Headers.AVSANDARE, avsandare,
                        Parameters.Headers.KORTNR, kortNummer,
                        Parameters.Headers.BREADCRUMB, breadcrumbId
                ),
                json
        );

        RawHttpResponse response = httpTransport.send( request );
        if( !response.isSuccessful() )
        {
            throw mapper.mapHttpProblem( response );
        }

        return mapper.toDataleveransRespons( response.body() );
    }

    @Override
    public List<byte[]> getDataleveransByKorrelationId( String avsandare, String kortNummer, String breadcrumbId,
                                                        String konsument, String korrelationsId )
    {
        RawHttpRequest request = new RawHttpRequest(
                "GET",
                buildURI( "korrelationsid/" + korrelationsId ),
                Map.of(
                        "Content-Type", "application/ld+json",
                        Parameters.Headers.AVSANDARE, avsandare,
                        Parameters.Headers.KORTNR, kortNummer,
                        Parameters.Headers.BREADCRUMB, breadcrumbId,
                        Parameters.Headers.KONSUMENT, konsument
                ),
                null
        );

        RawHttpResponse response = httpTransport.send( request );
        if( !response.isSuccessful() )
        {
            throw mapper.mapHttpProblem( response );
        }

        return mapper.toListWithBytes( response.body() );
    }

    @Override
    public byte[] getDataDeliveryFromS3( String avsandare, String kortNummer, String breadcrumbId, String konsument,
                                         String uuid )
    {
        RawHttpRequest request = new RawHttpRequest(
                "GET",
                buildURI( uuid ),
                Map.of(
                        "Content-Type", "application/ld+json",
                        Parameters.Headers.AVSANDARE, avsandare,
                        Parameters.Headers.KORTNR, kortNummer,
                        Parameters.Headers.BREADCRUMB, breadcrumbId,
                        Parameters.Headers.KONSUMENT, konsument
                ),
                null
        );

        RawHttpResponse response = httpTransport.send( request );
        if( !response.isSuccessful() )
        {
            throw mapper.mapHttpProblem( response );
        }

        return mapper.toBytes( response.body() );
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
}
