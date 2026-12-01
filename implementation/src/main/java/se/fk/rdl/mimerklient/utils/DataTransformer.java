package se.fk.rdl.mimerklient.utils;

import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.mimer.model.dto.GetLeveransRespons;
import se.fk.mimer.model.dto.LeveransDetaljer;
import se.fk.mimer.model.dto.ListaLeveransRespons;
import se.fk.rdl.mimerklient.rest.dto.CreateDataleveransV2Request;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Details;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Metadata;
import se.fk.rdl.mimerklient.rest.dto.GetDataleveransV2Response;
import se.fk.rdl.mimerklient.rest.dto.ListaDataleveranserV2Response;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class DataTransformer
{
    public final String mimerklientVersion;
    public final String datamodelsVersion;

    public DataTransformer()
    {
        this.mimerklientVersion = ClientVersion.get();
        this.datamodelsVersion = SakfragaStallningstagande.class.getPackage().getImplementationVersion();
    }

    public CreateDataleveransV2Request toDataleveransV2Request( String data, ProducentMetadata metadata, String s3prefix )
    {
        DataleveransV2Metadata meta = new DataleveransV2Metadata();
        meta.setProducent( metadata.getProducent() );
        meta.setPublicerare( metadata.getPublicerare() );
        meta.setSkapad( OffsetDateTime.now() );
        meta.setBreadcrumbId( metadata.getBreadcrumbId().toString() );
        meta.setKorrelationsId( metadata.getKorrelationsId() );
        meta.setMimerklientVersion( mimerklientVersion );
        meta.setMimerDatamodelsVersion( datamodelsVersion );

        CreateDataleveransV2Request request = new CreateDataleveransV2Request();
        request.setMetadata( meta );
        request.setData( data );
        request.setS3Prefix( s3prefix );
        return request;
    }

    public LeveransDetaljer toLeveransDetaljer( DataleveransV2Details data )
    {
        return new LeveransDetaljer(
                data.getLeveransId(),
                data.getMottagen(),
                data.getStorlek(),
                data.getKorrelationsId(),
                data.getObjektnyckel(),
                data.getUrl()
        );
    }

    public GetLeveransRespons toLeveransRespons( GetDataleveransV2Response data )
    {
        return new GetLeveransRespons(
                data.getLeveransId(),
                data.getMottagen(),
                data.getStorlek(),
                data.getKorrelationsId(),
                data.getData()
        );
    }

    public ListaLeveransRespons toListaLeveransRespons( ListaDataleveranserV2Response data )
    {
        List<LeveransDetaljer> list = new ArrayList<>();

        data.getLeveranser().forEach( d -> list.add( toLeveransDetaljer( d ) ) );

        return new ListaLeveransRespons( list );
    }
}
