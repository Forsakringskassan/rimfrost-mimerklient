package se.fk.rdl.mimerklient.api;

import se.fk.mimer.producermodels.DataObject;
import se.fk.rdl.mimerklient.api.model.LeveransMetadata;
import se.fk.rdl.mimerklient.api.model.QueryParams;

import java.util.List;
import java.util.UUID;

public interface MimerClient
{
    /**
     * sparaLeverans tar emot en lista med dataobjekt, skickar och sparar leveransen i Mimer samt retunerar ett UUID
     * som identifierar data.
     * <p>
     *
     * @param meta Metadata kring leveransen. Sätts som headers i anropet till Mimer
     * @param data Lista med dataobjekt som ska sparas i Mimer
     * @return Ett genererat ID för dataleveransen
     */
    UUID sparaLeverans( LeveransMetadata meta, List<DataObject> data );

    /**
     * hamtaLeveransByKorrelationsId tar emot ett korrelationsId och retunerar en lista med dataobjekt som
     * korrelerar
     * med det angivna ID't.
     * Om inga objekt hittas retuneras en tom lista.
     * <p>
     *
     * @param konsument      Vem är du som konsument, typsikt delsystemsförkortning (SJP/UFR/BOB/EXA).
     * @param korrelationsId Korrelations ID't för leveransen som ska hämtas
     * @return Den specificerade dataleveransen
     */
    List<DataObject> hamtaLeveransByKorrelationsId( String konsument, String korrelationsId );

    /**
     * hamtaLeveransByUuid tar emot ett UUID och retunerar en lista med dataobjekt som korrelerar med det angivna
     * ID't.
     * Om inga objekt hittas retuneras en tom lista.
     * <p>
     *
     * @param konsument Vem är du som konsument, typsikt delsystemsförkortning (SJP/UFR/BOB/EXA).
     * @param uuid      ID't på leveransen som ska hämtas
     * @return Den specificerade dataleveransen
     */
    List<DataObject> hamtaLeveransByUuid( String konsument, UUID uuid );

    /**
     * hamtaProduceratResultat tar emot ett kundId, resultattyp samt en period och retunerar en lista med
     * producerade
     * resultat vilket för den specificerade kunden under den angivna perioden.
     * Om inga objekt hittas retuneras en tom lista.
     * <p>
     *
     * @param konsument Vem är du som konsument, typsikt delsystemsförkortning (SJP/UFR/BOB/EXA).
     * @param query     Query parametrar som används för att filtrera hämtning från kundvyn.
     * @return De producerade resultaten gällande kunden (JSON-String)
     */
    String hamtaProduceratResultat( String konsument, QueryParams query );
}
