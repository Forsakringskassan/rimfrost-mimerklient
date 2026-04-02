package se.fk.rdl.mimerklient.facade;

import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.Response;
import se.fk.mimer.codec.v1.dto.Dataleverans;
import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.utils.DataTransformer;
import se.fk.rdl.slussen.api.inreloop.DataleveransApi;
import se.fk.rdl.slussen.model.DataleveransRespons;

import java.util.List;
import java.util.UUID;

import static se.fk.rdl.mimerklient.utils.ErrorMessages.DATALEVERANS_RESPONSE_PARSE_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.DELIVERY_TRANSPORT_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.FETCH_ERROR;

public class MimerFacade implements se.fk.mimer.MimerClient
{
    private final DataTransformer dataTransformer;
    private final DataleveransApi leveransClient;

    public MimerFacade( DataleveransApi leveransClient, DataTransformer dataTransformer )
    {
        this.leveransClient = leveransClient;
        this.dataTransformer = dataTransformer;
    }

    @Override
    public <Y extends Yrkande> UUID sparaYrkande( Y extendedYrkande, ProducentMetadata metadata )
    {
        Yrkande yrkande = dataTransformer.toYrkande( extendedYrkande );
        Dataleverans dataleverans = dataTransformer.toDataLeverans( yrkande, extendedYrkande, metadata );
        return leveransClient.processYrkandeDataleverans(
                        metadata.getAvsandare(),
                        metadata.getBreadcrumbId().toString(),
                        metadata.getKortnr(),
                        dataleverans
                )
                .onFailure()
                .transform( e -> new MimerKlientException( DELIVERY_TRANSPORT_ERROR, e ) )

                .map( this::extractUUIDFromDataleveransRespons )
                .await().indefinitely();
    }

    @Override
    public <H extends Handlaggning> UUID sparaHandlaggning( H extendedHandlaggning, ProducentMetadata metadata )
    {
        Handlaggning handlaggning = dataTransformer.toHandlaggning( extendedHandlaggning );
        Dataleverans dataleverans = dataTransformer.toDataLeverans( handlaggning, extendedHandlaggning, metadata );
        return leveransClient.processHandlaggningDataleverans(
                        metadata.getAvsandare(),
                        metadata.getBreadcrumbId().toString(),
                        metadata.getKortnr(),
                        dataleverans
                )
                .onFailure()
                .transform( e -> new MimerKlientException( DELIVERY_TRANSPORT_ERROR, e ) )
                .map( this::extractUUIDFromDataleveransRespons )
                .await().indefinitely();
    }

    @Override
    public List<String> hamtaLeveransByKorrelationsId( String korrelationsId, KonsumentMetadata metadata )
    {
        return leveransClient.getDataleveransByKorrelationId( metadata.getKonsument(),
                        metadata.getAvsandare(),
                        metadata.getKortnr(),
                        metadata.getBreadcrumbId().toString(),
                        korrelationsId )
                .map( r -> dataTransformer.toByteArrayFromStringList( r.readEntity(new GenericType<List<String>>() {} ) ) )
                .onFailure().transform( e -> new MimerKlientException( FETCH_ERROR, e ) )
                .await().indefinitely();
    }

    @Override
    public String hamtaLeveransByUuid( UUID uuid, KonsumentMetadata metadata )
    {
        return leveransClient.getDataDeliveryFromS3( metadata.getKonsument(),
                        metadata.getAvsandare(),
                        metadata.getKortnr(),
                        metadata.getBreadcrumbId().toString() ,
                        uuid.toString() )
                 .map( r -> dataTransformer.toRawDataUtf8String( r.readEntity(byte[].class ) ) )
                .onFailure().transform( e -> new MimerKlientException( FETCH_ERROR, e ) )
                .await().indefinitely();
    }

    private UUID extractUUIDFromDataleveransRespons( Response response ){
        try{
            DataleveransRespons dataleveransRespons = response.readEntity( DataleveransRespons.class );
            return dataleveransRespons.getLeveransId();
        }
        catch( Exception e )
        {
            throw new MimerKlientException( DATALEVERANS_RESPONSE_PARSE_ERROR, e );
        }
    }
}
