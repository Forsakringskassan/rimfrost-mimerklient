package se.fk.rdl.mimerklient.rest.client;

import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.mimer.model.dto.QueryParametrar;
import se.fk.rdl.mimerklient.rest.common.Parameters;
import se.fk.rdl.mimerklient.rest.dto.CreateDataleveransV2Request;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Details;
import se.fk.rdl.mimerklient.rest.dto.GetDataleveransV2Response;
import se.fk.rdl.mimerklient.rest.dto.ListaDataleveranserV2Response;
import se.fk.rdl.mimerklient.rest.serialization.HttpMapper;
import se.fk.rdl.mimerklient.rest.transport.HttpTransport;
import se.fk.rdl.mimerklient.rest.transport.RawHttpRequest;
import se.fk.rdl.mimerklient.rest.transport.RawHttpResponse;
import se.fk.rdl.mimerklient.utils.HttpHelper;
import se.fk.rdl.mimerklient.utils.JsonValidator;

import java.net.URI;
import java.util.Map;

public class SlussenHttpClient implements SlussenClient
{

    private final HttpTransport httpTransport;
    private final HttpMapper mapper;
    private final HttpHelper helper;

    public SlussenHttpClient( HttpTransport httpTransport, HttpMapper mapper, URI baseURI )
    {
        this.httpTransport = httpTransport;
        this.mapper = mapper;
        this.helper = new HttpHelper( baseURI.normalize() );
    }

    @Override
    public GetDataleveransV2Response hamtaDataleveranserMedId( KonsumentMetadata metadata, String id )
    {
        URI path = helper.buildURI( id );
        RawHttpResponse response = sendGetToHttp( metadata, path );
        if( response.isSuccessful() )
        {
            return mapper.toDataleveransV2Respons( response.body() );
        }
        else
        {
            throw mapper.mapHttpProblem( response );
        }
    }

    @Override
    public ListaDataleveranserV2Response listaDataleveranser( KonsumentMetadata metadata, QueryParametrar queryParameters )
    {
        URI path = URI.create( helper.buildURI( "" ).toString() + queryParameters.toQueryString() );
        RawHttpResponse response = sendGetToHttp( metadata, path);
        if( response.isSuccessful() )
        {
            return mapper.toDataleveransV2ListResponse( response.body() );
        }
        else
        {
            throw mapper.mapHttpProblem( response );
        }
    }

    @Override
    public DataleveransV2Details sparaDataleverans( ProducentMetadata metadata, CreateDataleveransV2Request delivery )
    {
        URI path = helper.buildURI( "" );
        RawHttpResponse response = sendPostToHttp( metadata, path, delivery );

        if( response.isSuccessful() )
        {
            return mapper.toDataleveransV2Details( response.body() );
        }
        else
        {
            throw mapper.mapHttpProblem( response );
        }
    }

    private RawHttpResponse sendGetToHttp( KonsumentMetadata metadata, URI path )
    {
        RawHttpRequest request = new RawHttpRequest(
                "GET",
                path,
                Map.of(
                        "Content-Type",
                        "application/json",
                        Parameters.Headers.AVSANDARE, metadata.getAvsandare(),
                        Parameters.Headers.KORTNR, metadata.getKortnr(),
                        Parameters.Headers.BREADCRUMB, metadata.getBreadcrumbId().toString(),
                        Parameters.Headers.KONSUMENT, metadata.getKonsument()
                ),
                null );

        return httpTransport.send( request );
    }

    private RawHttpResponse sendPostToHttp( ProducentMetadata metadata, URI path, CreateDataleveransV2Request delivery)
    {
        String json = JsonValidator.toJson( delivery );
        RawHttpRequest request = new RawHttpRequest(
                "POST",
                path,
                Map.of(
                        "Content-Type",
                        "application/json",
                        Parameters.Headers.AVSANDARE, metadata.getAvsandare(),
                        Parameters.Headers.KORTNR, metadata.getKortnr(),
                        Parameters.Headers.BREADCRUMB, metadata.getBreadcrumbId().toString()
                ),
                json
        );
        return httpTransport.send( request );
    }
}
