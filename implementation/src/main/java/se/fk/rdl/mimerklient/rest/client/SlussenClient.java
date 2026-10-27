package se.fk.rdl.mimerklient.rest.client;

import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.mimer.model.dto.QueryParametrar;
import se.fk.rdl.mimerklient.rest.dto.CreateDataleveransV2Request;
import se.fk.rdl.mimerklient.rest.dto.DataleveransV2Details;
import se.fk.rdl.mimerklient.rest.dto.GetDataleveransV2Response;
import se.fk.rdl.mimerklient.rest.dto.ListaDataleveranserV2Response;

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
     * Hämtar leveranser givet ett leverans id.
     * Svaret innehåller en del information kring det som hämtats ut med själva datat i 'data'-fältet.
     * Innehållet av 'data' är en JSON.
     *
     * @return {@code GetDataleveransV2Response}
     * */
    GetDataleveransV2Response hamtaDataleveranserMedId( KonsumentMetadata metadata, String id );

    /**
     *  Hämtar leveranser filtrerade på en mängd valfria parametrar.
     *  Svaret är en lista av objekt som innehåller en del information kring det som hämtats ut med själva datat i 'data'-fältet.
     *  Innehållet av 'data' är en JSON.
     *
     *  @return {@code ListaDataleveranserV2Response}
     * */
    ListaDataleveranserV2Response listaDataleveranser( KonsumentMetadata metadata, QueryParametrar queryParameters );

    /**
     * Skickar ett leverans till Slussen för processering
     *
     * @return {@code DataleveransV2Details}
     * */
    DataleveransV2Details sparaDataleverans( ProducentMetadata metadata, CreateDataleveransV2Request request );
}