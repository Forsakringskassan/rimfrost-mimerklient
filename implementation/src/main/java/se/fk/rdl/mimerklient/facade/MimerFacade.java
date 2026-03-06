package se.fk.rdl.mimerklient.facade;

import se.fk.mimer.codec.v1.api.Codec;
import se.fk.mimer.codec.v1.api.EncodeRequest;
import se.fk.mimer.codec.v1.dto.Dataleverans;
import se.fk.mimer.codec.v1.dto.Metadata;
import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.factory.DataTransformerFactory;
import se.fk.rdl.mimerklient.utils.DataTransformer;
import se.fk.rdl.slussen.api.DataleveransApi;
import se.fk.rdl.slussen.model.DataleveransSvar;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.UUID;

import static se.fk.rdl.mimerklient.utils.ErrorMessages.DELIVERY_TRANSPORT_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.ENCODE_DELIVERY_ERROR;
import static se.fk.rdl.mimerklient.utils.ErrorMessages.FETCH_ERROR;

public class MimerFacade implements se.fk.mimer.MimerClient
{
    private final DataTransformer dataTransformer = DataTransformerFactory.defaultTransformer();

    private final DataleveransApi leveransClient;
    private final Codec codec;

    public MimerFacade( DataleveransApi leveransClient, Codec codec )
    {
        this.leveransClient = leveransClient;
        this.codec = codec;
    }

    @Override
    public <Y extends Yrkande> UUID sparaYrkande( Y extendedYrkande, ProducentMetadata metadata )
    {
        return skickaLeverans( extendedYrkande, metadata ).getUuid();
    }

    @Override
    public <H extends Handlaggning> UUID sparaHandlaggning( H extendedHandlaggning, ProducentMetadata metadata )
    {
        return skickaLeverans( extendedHandlaggning, metadata ).getUuid();
    }

    private DataleveransSvar skickaLeverans( Object o, ProducentMetadata metadata )
    {
        Metadata meta = Metadata.builder()
                .breadcrumbId( metadata.getBreadcrumbId().toString() )
                .createdAt( Instant.now() )
                .eventId( UUID.randomUUID().toString() )
                .korrelationsId( metadata.getKorrelationsId() == null ? "" : metadata.getKorrelationsId() )
                .producentId( metadata.getProducentId() )
                .publicerareId( metadata.getPublicerareId() )
                .build();

        EncodeRequest request = EncodeRequest.builder()
                .data( o )
                .rawData( o )
                .metadata( meta )
                .build();

        // Encode
        Dataleverans dataleverans;
        try
        {
            dataleverans = codec.encode( request );
        }
        catch( Exception e )
        {
            throw new MimerKlientException( ENCODE_DELIVERY_ERROR, e );
        }

        String payload = dataTransformer.parseDataleveransToString( dataleverans );

        return leveransClient.processDataleverans(
                        payload,
                        meta.getProducentId(),
                        meta.getPublicerareId(),
                        "dataleverans skickats från MimerKlient",
                        ZonedDateTime.now().toString(),
                        meta.getBreadcrumbId(),
                        null,
                        meta.getKorrelationsId()
                )
                .map( r -> r.readEntity( DataleveransSvar.class ) )
                .onFailure()
                .transform( e -> new MimerKlientException( DELIVERY_TRANSPORT_ERROR, e ) )
                .await().indefinitely();
    }

    @Override
    public String hamtaLeveransByKorrelationsId( String konsument, String korrelationsId )
    {
        return leveransClient.getDataleveransByKorrelationId( konsument, korrelationsId )
                .map( r -> r.readEntity( String.class ) )
                .onFailure().transform( e -> new MimerKlientException( FETCH_ERROR, e ) )
                .await().indefinitely();
    }

    @Override
    public String hamtaLeveransByUuid( String konsument, UUID uuid )
    {
        return leveransClient.getDataDeliveryFromS3( konsument, uuid.toString() )
                .map( r -> r.readEntity( String.class ) )
                .onFailure().transform( e -> new MimerKlientException( FETCH_ERROR, e ) )
                .await().indefinitely();
    }
}
