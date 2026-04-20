package se.fk.rdl.mimerklient.rest.serialization;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.factory.ObjectMapperFactory;
import se.fk.rdl.mimerklient.rest.dto.DataleveransRespons;
import se.fk.rdl.mimerklient.rest.dto.HttpProblem;
import se.fk.rdl.mimerklient.rest.transport.RawHttpResponse;
import se.fk.rdl.mimerklient.utils.ErrorMessages;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static se.fk.rdl.mimerklient.utils.ErrorMessages.DATALEVERANS_RESPONSE_INVALID_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.DATALEVERANS_RESPONSE_PARSE_ERROR;

public class HttpMapper
{
    private static final ObjectMapper objectMapper = ObjectMapperFactory.defaultMapper();

    public HttpMapper()
    {
    }

    public String toJson( Object data )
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

    public DataleveransRespons toDataleveransRespons( String data )
    {
        try
        {
            DataleveransRespons dataleveransRespons = objectMapper.readValue( data, DataleveransRespons.class );
            if( !dataleveransRespons.isValid() )
            {
                throw new MimerKlientException( DATALEVERANS_RESPONSE_INVALID_ERROR );
            }
            return dataleveransRespons;
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( DATALEVERANS_RESPONSE_PARSE_ERROR, e );
        }
    }

    public List<byte[]> toListWithBytes( String data )
    {
        try
        {
            return objectMapper.readValue(
                    data,
                    new TypeReference<List<byte[]>>()
                    {
                    }
            );
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( DATALEVERANS_RESPONSE_PARSE_ERROR, e );
        }
    }

    public byte[] toBytes( String data )
    {
        return data.getBytes( StandardCharsets.UTF_8 );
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
