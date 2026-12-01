package se.fk.rdl.mimerklient.utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.mimer.model.dto.GetLeveransRespons;
import se.fk.mimer.model.dto.LeveransDetaljer;
import se.fk.mimer.model.dto.ListaLeveransRespons;
import se.fk.rdl.mimerklient.factory.DataTransformerFactory;
import se.fk.rdl.mimerklient.fixtures.Fixtures;
import se.fk.rdl.mimerklient.rest.dto.CreateDataleveransV2Request;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Details;
import se.fk.rdl.mimerklient.rest.dto.GetDataleveransV2Response;
import se.fk.rdl.mimerklient.rest.dto.ListaDataleveranserV2Response;
import se.fk.rdl.mimerklient.testmodels.ExtendedYrkande;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@MockitoSettings( strictness = Strictness.LENIENT )
@ExtendWith( MockitoExtension.class )
class DataTransformerTest
{
    private static final DataTransformer dataTransformer = DataTransformerFactory.defaultTransformer();

    private static final ProducentMetadata PRODUCENT_METADATA = Fixtures.createProducentMetadata();
    private static final String PREFIX = "testprefix";

    @Test
    void toDataleverans_successful()
    {
        UUID id = UUID.randomUUID();
        ProducentMetadata expectedMetadata = Fixtures.createProducentMetadata();
        Yrkande yrkandeBas = YrkandeFixtures.createYrkande();
        ExtendedYrkande extendedYrkande = ExtendedYrkande.builder()
                .id( id )
                .version( 10 )
                .avserBeslut( yrkandeBas.getAvserBeslut() )
                .avserSakfragaStallningstagande( yrkandeBas.getAvserSakfragaStallningstagande() )
                .yrkandeDatum( yrkandeBas.getYrkandeDatum() )
                .yrkandeStatus( yrkandeBas.getYrkandeStatus() )
                .from( yrkandeBas.getFrom() )
                .avserIngang( yrkandeBas.getAvserIngang() )
                .rollerIYrkandet( yrkandeBas.getRollerIYrkandet() )
                .hanterasIHandlaggningar( yrkandeBas.getHanterasIHandlaggningar() )
                .extendedStringField( "test" )
                .extendedIntField( 123 )
                .extendedBoolField( false )
                .build();
        String yrkandeJson = JsonValidator.toJson( extendedYrkande );

        CreateDataleveransV2Request actual = dataTransformer.toDataleveransV2Request( yrkandeJson, PRODUCENT_METADATA, PREFIX );

        //Validate metadata
        assertEquals( expectedMetadata.getProducent(), actual.getMetadata().getProducent() );
        assertEquals( expectedMetadata.getPublicerare(), actual.getMetadata().getPublicerare() );
        assertEquals( expectedMetadata.getBreadcrumbId().toString(), actual.getMetadata().getBreadcrumbId() );
        assertEquals( expectedMetadata.getKorrelationsId(), actual.getMetadata().getKorrelationsId() );

        assertNotNull( actual.getData() );
        assertNotEquals( "", actual.getData() );

        assertEquals( PREFIX, actual.getS3Prefix() );
    }

    /* Transformations */

    @Test
    void detailsToDetaljer_mapsCorrectly()
    {
        DataleveransV2Details details = Fixtures.createDetails();
        LeveransDetaljer detaljer = dataTransformer.toLeveransDetaljer( details );

        assertNotNull( detaljer );
        assertEquals( details.getLeveransId(), detaljer.leveransId() );
        assertEquals( details.getMottagen(), detaljer.mottagen() );
    }

    @Test
    void responseToRespons_mapsCorrectly()
    {
        GetDataleveransV2Response response = Fixtures.createGetResponse();
        GetLeveransRespons respons = dataTransformer.toLeveransRespons( response );

        assertNotNull( respons );
        assertEquals( response.getKorrelationsId(), respons.korrelationsId() );
        assertEquals( response.getMottagen(), respons.mottagen() );
    }

    @Test
    void listToLista_mapsCorrectly()
    {
        ListaDataleveranserV2Response list = Fixtures.createListResponse();
        ListaLeveransRespons lista = dataTransformer.toListaLeveransRespons( list );

        assertNotNull( lista );
        assertEquals( list.getLeveranser().size(), lista.leveranser().size() );
    }
}
