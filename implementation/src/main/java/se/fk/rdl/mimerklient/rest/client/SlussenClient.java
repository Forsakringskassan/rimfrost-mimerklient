package se.fk.rdl.mimerklient.rest.client;

import se.fk.mimer.datamodel.fixtures.dto.Dataleverans;
import se.fk.rdl.mimerklient.rest.dto.DataleveransRespons;

import java.util.List;

/**
 * Klient interface för kommunikation med Slussens API.
 *
 * <p>
 *     Detta interface definerar kontraktet för alla nödvändiga operationer med Slussen.
 *     Implementationer så som {@code SlussenHttpClient} är ansvarig för att anropa de underliggande HTTP endpoints som exponeras av Slussen.
 * </p>
 *
 * <p>
 *     <b>Note:</b> Metoderna i detta interface är tight kopplad till de endpoints som är tillgängliga i Slussens API.
 *     Konsumenter av detta klient-interface förväntas ha kunskap gällande de nödvändiga data strukturerna och semantiken som är definerad av dessa endpoints.
 * </p>
 *
 * <p>
 *     Alla implementationer bör hantera transport-lagret så som request/response mapping, fel-hantering och serialisering.
 * </p>
 * */
public interface SlussenClient
{

    /**
     * Skickar ett Yrkande till Slussen för processering
     *
     * @return DataleveransRespons
     * */
    DataleveransRespons processYrkandeDataleverans( String avsandare, String breadcrumbId, String kortNummer,
                                                    Dataleverans dataLeverans
    );

    /**
     * Skickar en Handlaggning till Slussen för processering
     *
     * @return DataleveransRespons
     * */
    DataleveransRespons processHandlaggningDataleverans( String avsandare, String breadcrumbId, String kortNummer,
                                            Dataleverans dataLeverans
    );

    /**
     *  Hämtar leveranser givet ett korrelations id
     *
     *  @return List av byte[] där byte[] är exakta datat som är lagrat i S3. Representerar payload objektet som innehåller "data" och "rawData"
     * */
    List<byte[]> getDataleveransByKorrelationId( String avsandare, String kortNummer, String breadcrumbId,
                                                 String konsument,
                                                 String korrelationsId );

    /**
     * Hämtar leveranser givet ett leverans id
     *
     * @return byte[] där byte[] är exakta datat som är lagrat i S3. Representerar payload objektet som innehåller "data" och "rawData"
     * */
    byte[] getDataDeliveryFromS3( String avsandare, String kortNummer, String breadcrumbId,
                                  String konsument, String uuid );
}