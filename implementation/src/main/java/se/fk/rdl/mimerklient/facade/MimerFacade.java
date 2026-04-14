package se.fk.rdl.mimerklient.facade;


import se.fk.mimer.codec.v1.dto.Dataleverans;
import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;
import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.rest.SlussenClient;
import se.fk.rdl.mimerklient.utils.DataTransformer;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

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
    public <Y extends Yrkande> UUID sparaYrkande( Y extendedYrkande, ProducentMetadata metadata )
    {
        Yrkande yrkande = dataTransformer.toYrkande( extendedYrkande );
        Dataleverans dataleverans = dataTransformer.toDataLeverans( yrkande, extendedYrkande, metadata );

        String response = slussenClient.processYrkandeDataleverans(
                metadata.getAvsandare(),
                metadata.getBreadcrumbId().toString(),
                metadata.getKortnr(),
                dataleverans
        );
        return dataTransformer.toDataleveransRespons( response ).getLeveransId();
    }

    @Override
    public <H extends Handlaggning> UUID sparaHandlaggning( H extendedHandlaggning, ProducentMetadata metadata )
    {
        Handlaggning handlaggning = dataTransformer.toHandlaggning( extendedHandlaggning );
        Dataleverans dataleverans = dataTransformer.toDataLeverans( handlaggning, extendedHandlaggning, metadata );

        String response = slussenClient.processHandlaggningDataleverans(
                metadata.getAvsandare(),
                metadata.getBreadcrumbId().toString(),
                metadata.getKortnr(),
                dataleverans
        );
        return dataTransformer.toDataleveransRespons( response ).getLeveransId();
    }

    @Override
    public List<String> hamtaLeveransByKorrelationsId( String korrelationsId, KonsumentMetadata metadata )
    {
        String response = slussenClient.getDataleveransByKorrelationId(
                metadata.getAvsandare(),
                metadata.getKortnr(),
                metadata.getBreadcrumbId().toString(),
                metadata.getKonsument(),
                korrelationsId
        );
        List<String> list = dataTransformer.toStringList( response );
        return dataTransformer.toByteArrayFromStringList( list );
    }

    @Override
    public String hamtaLeveransByUuid( UUID uuid, KonsumentMetadata metadata )
    {
        String response = slussenClient.getDataDeliveryFromS3(
                metadata.getAvsandare(),
                metadata.getKortnr(),
                metadata.getBreadcrumbId().toString(),
                metadata.getKonsument(),
                uuid.toString()
        );
        return dataTransformer.toRawDataUtf8String( response.getBytes( StandardCharsets.UTF_8 ) );
    }
}
