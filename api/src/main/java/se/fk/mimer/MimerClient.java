package se.fk.mimer;

import se.fk.mimer.datamodel.v1.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.v1.yrkande.Yrkande;
import se.fk.mimer.model.ProducentMetadata;

import java.util.UUID;

public interface MimerClient
{
    /**
     * sparaYrkande tar emot ett Yrkande (som kan vara utökat), skickar och sparar leveransen i Mimer samt retunerar
     * ett UUID
     * som identifierar data.
     * <p>
     * <p>
     * Vid lyckat anrop retuneras ett UUID och inget exception kastas. Mimer tar nu hand om leveransen och ser till
     * att spara och tillgängliggöra datat.
     *
     * <p>
     *
     * @param extendedYrkande Utökat Yrkande objekt
     * @param metadata        Metadata kring leveransen
     * @return Ett genererat ID för dataleveransen
     */
    <Y extends Yrkande> UUID sparaYrkande( Y extendedYrkande, ProducentMetadata metadata );


    /**
     * sparaHandlaggning tar emot en Handlaggning (som kan vara utökat), skickar och sparar leveransen i Mimer samt
     * retunerar ett UUID
     * som identifierar data.
     * <p>
     * <p>
     * Vid lyckat anrop retuneras ett UUID och inget exception kastas. Mimer tar nu hand om leveransen och ser till
     * att spara och tillgängliggöra datat.
     *
     * <p>
     *
     * @param extendedHandlaggning Utökat Yrkande objekt
     * @param metadata             Metadata kring leveransen
     * @return Ett genererat ID för dataleveransen
     */
    <H extends Handlaggning> UUID sparaHandlaggning( H extendedHandlaggning, ProducentMetadata metadata );

    /**
     * hamtaLeveransByKorrelationsId tar emot ett korrelationsId och retunerar en lista med dataobjekt som
     * korrelerar
     * med det angivna ID't.
     * Om inga objekt hittas retuneras en tom lista.
     * <p>
     *
     * @param konsument      Vem är du som konsument, typsikt delsystemsförkortning (SJP/UFR/BOB/EXA).
     * @param korrelationsId Korrelations ID't för leveransen som ska hämtas
     * @return Den specificerade dataleveransen som en JSON (på strängformat)
     */
    String hamtaLeveransByKorrelationsId( String konsument, String korrelationsId );

    /**
     * hamtaLeveransByUuid tar emot ett UUID och retunerar en lista med dataobjekt som korrelerar med det angivna
     * ID't.
     * Om inga objekt hittas retuneras en tom lista.
     * <p>
     *
     * @param konsument Vem är du som konsument, typsikt delsystemsförkortning (SJP/UFR/BOB/EXA).
     * @param uuid      ID't på leveransen som ska hämtas
     * @return Den specificerade dataleveransen som en JSON (på strängformat)
     */
    String hamtaLeveransByUuid( String konsument, UUID uuid );
}
