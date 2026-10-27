package se.fk.mimer;

import se.fk.mimer.datamodel.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;
import se.fk.mimer.model.dto.GetLeveransRespons;
import se.fk.mimer.model.dto.LeveransDetaljer;
import se.fk.mimer.model.dto.ListaLeveransRespons;
import se.fk.mimer.model.dto.QueryParametrar;

public interface MimerClient
{
    /**
     * sparaYrkande tar emot ett Yrkande (som kan vara utökat), skickar och sparar leveransen i Mimer samt retunerar
     * metadata om leveransen som svar.
     * <p>
     * @param yrkande Yrkande eller utökat yrkande
     * @param metadata Metadata kring leveransen
     * @return {@code LeveransDetaljer}
     */
    <Y extends Yrkande> LeveransDetaljer sparaYrkande( Y  yrkande, ProducentMetadata metadata );

    /**
     * sparaHandlaggning tar emot en Handlaggning (som kan vara utökat), skickar och sparar leveransen i Mimer samt retunerar
     * metadata om leveransen som svar.
     * <p>
     * @param handlaggning Handlaggning eller utökad handlaggning
     * @param metadata Metadata kring leveransen
     * @return {@code LeveransDetaljer}
     */
    <H extends Handlaggning> LeveransDetaljer sparaHandlaggning( H handlaggning, ProducentMetadata metadata );

    /**
     * sparaUnderlag tar emot en JSON av ett Underlag, skickar och sparar leveransen i Mimer samt retunerar
     * metadata om leveransen som svar.
     * <p>
     * Mimer tar nu hand om leveransen och ser till att spara och tillgängliggöra datat.
     * <p>
     * @param underlag JSON av ett Underlag objekt
     * @param metadata Metadata kring leveransen
     * @return {@code LeveransDetaljer}
     */
    LeveransDetaljer sparaUnderlag( String underlag, ProducentMetadata metadata );

    /**
     * sparaUnderlag tar emot en JSON av ett Underlag, skickar och sparar leveransen i Mimer samt retunerar
     * metadata om leveransen som svar.
     * <p>
     * Mimer tar nu hand om leveransen och ser till att spara och tillgängliggöra datat.
     * <p>
     * @param underlag JSON av ett Underlag objekt
     * @param metadata Metadata kring leveransen
     * @param s3prefix Path för var i S3 leveransen ska sparas
     * @return {@code LeveransDetaljer}
     */
    LeveransDetaljer sparaUnderlag( String underlag, ProducentMetadata metadata, String s3prefix );

    /**
     * listaLeveranser är en samlad endpoint för att hämta en lista av alla leveranser som uppfyller query-parametrarna.
     * <p>
     * Svaret innehåller information kring just de leveranser, t.ex. när leveransen togs emot,
     * storleken av leveransen, korrelations id, objektnyckel och URL.
     * <p>
     * URLen är det fältet som är mest av intresse då denna pekar på var man hittar det faktiska objektet.
     * <p>
     * @param queryParams Ett QueryParametrar-objekt. Använd t.ex. .create().korrelationsId( DITT_KORRELATIONS_ID ) för att lägga till endast de parametrar som du önskar filtrera med.
     * @return {@code ListsaLeveransRespons}
     */
    ListaLeveransRespons listaLeveranser( KonsumentMetadata metadata, QueryParametrar queryParams );

    /**
     * listaLeveranser är en samlad endpoint för att hämta en lista av alla leveranser som uppfyller query-parametrarna.
     * <p>
     * Svaret innehåller information kring just de leveranser, t.ex. när leveransen togs emot,
     * storleken av leveransen, korrelations id, objektnyckel och URL.
     * <p>
     * URLen är det fältet som är mest av intresse då denna pekar på var man hittar det faktiska objektet.
     * <p>
     * @return {@code ListsaLeveransRespons}
     */
    ListaLeveransRespons listaLeveranser( KonsumentMetadata metadata );

    /**
     * hamtaLeveranser hämtar ut objektet med den ID som skickas med i Path.
     * Svaret innehåller information om objektet och dess leverans. Objektet hittas i fältet 'data' som JSON.
     * <p>
     * @param id String, UUID av objektet som ska hämtas.
     * @return {@code GetLeveransRespons}
     */
    GetLeveransRespons hamtaLeverans( KonsumentMetadata metadata, String id );
}
