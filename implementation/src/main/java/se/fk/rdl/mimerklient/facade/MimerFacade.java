package se.fk.rdl.mimerklient.facade;

import com.fasterxml.jackson.core.JsonProcessingException;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.mimer.model.dto.GetLeveransRespons;
import se.fk.mimer.model.dto.LeveransDetaljer;
import se.fk.mimer.model.dto.ListaLeveransRespons;
import se.fk.mimer.model.dto.QueryParametrar;
import se.fk.rdl.mimerklient.rest.client.SlussenClient;
import se.fk.rdl.mimerklient.rest.dto.CreateDataleveransV2Request;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Details;
import se.fk.rdl.mimerklient.utils.DataTransformer;
import se.fk.rdl.mimerklient.utils.JsonValidator;

import static se.fk.rdl.mimerklient.utils.ErrorMessages.JSON_PARSE_ERROR;

public class MimerFacade implements se.fk.mimer.MimerClient
{
    private final DataTransformer dataTransformer;
    private final SlussenClient slussenClient;

    public MimerFacade( SlussenClient slussenClient, DataTransformer dataTransformer )
    {
        this.slussenClient = slussenClient;
        this.dataTransformer = dataTransformer;
    }

    @Override
    public <Y extends Yrkande> LeveransDetaljer sparaYrkande( Y yrkande, ProducentMetadata metadata )
    {
        String objectKey = ObjectKeyPrefixes.YRKANDEN.prefix();
        return dataTransformer.toLeveransDetaljer( skickaLeveransTillSlussen( yrkande, metadata, objectKey ) );
    }

    @Override
    public <H extends Handlaggning> LeveransDetaljer sparaHandlaggning( H handlaggning, ProducentMetadata metadata )
    {
        String objectKey = ObjectKeyPrefixes.HANDLAGGNINGAR.prefix();
        return dataTransformer.toLeveransDetaljer( skickaLeveransTillSlussen( handlaggning, metadata, objectKey ) );
    }

    @Override
    public LeveransDetaljer sparaUnderlag( String underlag, ProducentMetadata metadata )
    {
        String objectKey = ObjectKeyPrefixes.UNDERLAG.prefix();
        return dataTransformer.toLeveransDetaljer( skickaLeveransTillSlussen( underlag, metadata, objectKey ) );
    }

    @Override
    public LeveransDetaljer sparaUnderlag( String underlag, ProducentMetadata metadata, String s3prefix )
    {
        String objectKey = ObjectKeyPrefixes.UNDERLAG.prefix( s3prefix );
        return dataTransformer.toLeveransDetaljer( skickaLeveransTillSlussen( underlag, metadata, objectKey ) );
    }

    @Override
    public ListaLeveransRespons listaLeveranser( KonsumentMetadata metadata )
    {
        return listaLeveranser( metadata, QueryParametrar.create() );
    }

    @Override
    public ListaLeveransRespons listaLeveranser( KonsumentMetadata metadata, QueryParametrar queryParameters )
    {
        return dataTransformer.toListaLeveransRespons( slussenClient.listaDataleveranser( metadata, queryParameters ) );
    }

    @Override
    public GetLeveransRespons hamtaLeverans( KonsumentMetadata metadata, String id )
    {
        return dataTransformer.toLeveransRespons( slussenClient.hamtaDataleveranserMedId( metadata, id ) );
    }

    private DataleveransV2Details skickaLeveransTillSlussen( Object data, ProducentMetadata metadata, String s3prefix )
    {
        String json;

        try
        {
            if( data instanceof String )
            {
                JsonValidator.isValidJson( (String)data );
                json = (String)data;
            }
            else
            {
                json = JsonValidator.toJson( data );
                JsonValidator.isValidJson( json );
            }
        }
        catch( JsonProcessingException e )
        {
            throw new MimerKlientException( JSON_PARSE_ERROR + e.getMessage(), e );
        }
        CreateDataleveransV2Request dataleverans = dataTransformer.toDataleveransV2Request( json, metadata, s3prefix );

        return slussenClient.sparaDataleverans(
                metadata,
                dataleverans
        );
    }
}
