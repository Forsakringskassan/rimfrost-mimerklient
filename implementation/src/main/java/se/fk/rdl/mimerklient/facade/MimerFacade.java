package se.fk.rdl.mimerklient.facade;


import se.fk.mimer.datamodel.fixtures.dto.Dataleverans;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.rdl.mimerklient.rest.client.SlussenClient;
import se.fk.rdl.mimerklient.rest.dto.DataleveransRespons;
import se.fk.rdl.mimerklient.utils.DataTransformer;
import se.fk.rdl.mimerklient.utils.YrkandeEnricher;

import java.util.List;
import java.util.UUID;

public class MimerFacade implements se.fk.mimer.MimerClient
{
    private final DataTransformer dataTransformer;
    private final SlussenClient slussenClient;
    private final YrkandeEnricher yrkandeEnricher;

    public MimerFacade( SlussenClient slussenClient, DataTransformer dataTransformer, YrkandeEnricher yrkandeEnricher )
    {
        this.slussenClient = slussenClient;
        this.dataTransformer = dataTransformer;
        this.yrkandeEnricher = yrkandeEnricher;
    }

    @Override
    public <Y extends Yrkande> UUID sparaYrkande( Y extendedYrkande, ProducentMetadata metadata )
    {
        Yrkande yrkande = dataTransformer.toYrkande( extendedYrkande );
        yrkandeEnricher.enrich( yrkande );

        Dataleverans dataleverans = dataTransformer.toDataLeverans( yrkande, extendedYrkande, metadata );

        DataleveransRespons response = slussenClient.processYrkandeDataleverans(
                metadata.getAvsandare(),
                metadata.getBreadcrumbId().toString(),
                metadata.getKortnr(),
                dataleverans
        );
        return response.getLeveransId();
    }


    @Override
    public <H extends Handlaggning> UUID sparaHandlaggning( H extendedHandlaggning, ProducentMetadata metadata )
    {
        Handlaggning handlaggning = dataTransformer.toHandlaggning( extendedHandlaggning );
        Dataleverans dataleverans = dataTransformer.toDataLeverans( handlaggning, extendedHandlaggning, metadata );

        DataleveransRespons response = slussenClient.processHandlaggningDataleverans(
                metadata.getAvsandare(),
                metadata.getBreadcrumbId().toString(),
                metadata.getKortnr(),
                dataleverans
        );
        return response.getLeveransId();
    }

    @Override
    public List<String> hamtaLeveransByKorrelationsId( String korrelationsId, KonsumentMetadata metadata )
    {
        List<byte[]> response = slussenClient.getDataleveransByKorrelationId(
                metadata.getAvsandare(),
                metadata.getKortnr(),
                metadata.getBreadcrumbId().toString(),
                metadata.getKonsument(),
                korrelationsId
        );
        return dataTransformer.convertToListWithRawDataJson( response );
    }

    @Override
    public String hamtaLeveransByUuid( UUID uuid, KonsumentMetadata metadata )
    {
        byte[] response = slussenClient.getDataDeliveryFromS3(
                metadata.getAvsandare(),
                metadata.getKortnr(),
                metadata.getBreadcrumbId().toString(),
                metadata.getKonsument(),
                uuid.toString()
        );
        return dataTransformer.extractRawDataJson( response );
    }
}
