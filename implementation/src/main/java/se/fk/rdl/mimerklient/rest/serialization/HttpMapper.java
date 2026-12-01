package se.fk.rdl.mimerklient.rest.serialization;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.factory.ObjectMapperFactory;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Details;
import se.fk.rdl.mimerklient.rest.dto.GetDataleveransV2Response;
import se.fk.rdl.mimerklient.rest.dto.HttpProblem;
import se.fk.rdl.mimerklient.rest.dto.ListaDataleveranserV2Response;
import se.fk.rdl.mimerklient.rest.transport.RawHttpResponse;
import se.fk.rdl.mimerklient.utils.ErrorMessages;

import static se.fk.rdl.mimerklient.utils.ErrorMessages.DATALEVERANS_RESPONSE_INVALID_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.DATALEVERANS_RESPONSE_PARSE_ERROR;

public class HttpMapper
{
    private static final ObjectMapper objectMapper = ObjectMapperFactory.defaultMapper();

    public HttpMapper()
    {
    }
    public GetDataleveransV2Response toDataleveransV2Respons( String data )
    {
        try
        {
            GetDataleveransV2Response respons = objectMapper.readValue( data, GetDataleveransV2Response.class );
            if( !respons.isValid() )
            {
                throw new MimerKlientException( DATALEVERANS_RESPONSE_INVALID_ERROR );
            }
            return respons;
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( DATALEVERANS_RESPONSE_PARSE_ERROR + e.getMessage(), e );
        }
    }

    public ListaDataleveranserV2Response toDataleveransV2ListResponse( String data )
    {
        try
        {
            return objectMapper.readValue( data, ListaDataleveranserV2Response.class );
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( DATALEVERANS_RESPONSE_PARSE_ERROR + e.getMessage(), e );
        }
    }

    public DataleveransV2Details toDataleveransV2Details( String data )
    {
        try
        {
            return objectMapper.readValue( data, DataleveransV2Details.class );
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( DATALEVERANS_RESPONSE_PARSE_ERROR + e.getMessage(), e );
        }
    }

    public MimerKlientException mapHttpProblem( RawHttpResponse response )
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
