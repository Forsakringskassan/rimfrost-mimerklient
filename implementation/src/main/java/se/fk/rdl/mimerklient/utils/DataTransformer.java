package se.fk.rdl.mimerklient.utils;

import se.fk.mimer.codec.v1.api.Codec;
import se.fk.mimer.codec.v1.api.EncodeRequest;
import se.fk.mimer.codec.v1.dto.Dataleverans;
import se.fk.mimer.codec.v1.dto.Metadata;
import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;
import se.fk.mimer.exceptions.MimerKlientException;
import se.fk.mimer.model.ProducentMetadata;

import java.time.Instant;
import java.util.ArrayList;
import java.util.UUID;

import static se.fk.rdl.mimerklient.utils.ErrorMessages.ENCODE_DELIVERY_ERROR;

public class DataTransformer
{

    private final Codec codec;

    public DataTransformer( Codec codec )
    {
        this.codec = codec;
    }

    public <H extends Handlaggning> Handlaggning toHandlaggning( H extendedHandlaggning )
    {
        return new Handlaggning(
                extendedHandlaggning.getId(),
                extendedHandlaggning.getRevision(),
                extendedHandlaggning.getAvslutad().orElse( null ),
                extendedHandlaggning.getSkapad().orElse( null ),
                extendedHandlaggning.getYrkandeIds(),
                extendedHandlaggning.getYrkanden(),
                extendedHandlaggning.getArendeId().orElse( null )

        );
    }

    public <Y extends Yrkande> Yrkande toYrkande( Y extendedYrkande )
    {
        return new Yrkande(
                extendedYrkande.getId(),
                extendedYrkande.getRevision(),
                extendedYrkande.getYrkandeStatus().orElse( null ),
                extendedYrkande.getAvsikt().orElse( null ),
                extendedYrkande.getAndringsorsak().orElse( null ),
                extendedYrkande.getyrkandeDatum().orElse( null ),
                extendedYrkande.getPeriod().orElse( null ),
                extendedYrkande.getBeslut().orElse( null ),
                extendedYrkande.getDelgivning().orElse( null ),
                extendedYrkande.getAvserErbjudande().orElse( null ),
                extendedYrkande.getProdukt().orElse( null ),
                extendedYrkande.getPersoner().orElse( new ArrayList<>() ),
                extendedYrkande.getProduceradeResultat().orElse( new ArrayList<>() ),
                extendedYrkande.getRoller()
        );
    }

    public Dataleverans toDataLeverans( Object data, Object rawData, ProducentMetadata metadata )
    {
        Metadata meta = Metadata.builder()
                .breadcrumbId( metadata.getBreadcrumbId().toString() )
                .createdAt( Instant.now() )
                .eventId( UUID.randomUUID().toString() )
                .korrelationsId( metadata.getKorrelationsId() == null ? "" : metadata.getKorrelationsId() )
                .producentId( metadata.getProducent() )
                .publicerareId( metadata.getPublicerare() )
                .build();

        EncodeRequest request = EncodeRequest.builder()
                .data( data )
                .rawData( rawData )
                .metadata( meta )
                .build();

        try
        {
            return codec.encode( request );
        }
        catch( Exception e )
        {
            throw new MimerKlientException( ENCODE_DELIVERY_ERROR, e );
        }
    }
}
