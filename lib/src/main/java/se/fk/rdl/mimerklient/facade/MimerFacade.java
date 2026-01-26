package se.fk.rdl.mimerklient.facade;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import lombok.NoArgsConstructor;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import se.fk.rdl.mimerklient.DTO.DataleveransSvar;
import se.fk.rdl.mimerklient.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.models.metadata.LeveransMetadata;
import se.fk.rdl.mimerklient.models.DataObject;
import se.fk.rdl.mimerklient.utils.DataTransformer;
import se.fk.rdl.slussen.api.DataleveransApi;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
@NoArgsConstructor
public class MimerFacade {
    @Inject
    @RestClient
    DataleveransApi slussenClient;

    private final DataTransformer dataTransformer = new DataTransformer( new ObjectMapper()
            .registerModule( new JavaTimeModule() )
            .registerModule( new Jdk8Module() )
            .enable( DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY )
            .configure( SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false )
            .disable( DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES ));

    //ToDo: Klienten ska kunna ta emot ett Kundbehov (Yrkande) eller ett Kundbehovsflöde. Dessa är modell-objekten som ska vara startpunkten i framtiden. - RR 20/1-2026

    /**
     * sparaLeverans tar emot en lista med dataobjekt, skickar och sparar leveransen i Mimer samt retunerar ett UUID som identifierar data.
     * <p>
     * @param meta Metadata som kring leveransen. Sätts som headers i anropet till Mimer
     * @param data Lista med dataobjekt som ska sparas i Mimer

     * @return Ett genererat ID för dataleveransen
     */
    public UUID sparaLeverans( LeveransMetadata meta, List<DataObject> data) {
        String leverans = dataTransformer.serialisera(data);
        Response response;
        try {
            response = slussenClient.processDataleveransV1(leverans,
                    meta.getProducent(),
                    meta.getPublicerare(),
                    meta.getBeskrivning(),
                    meta.getLeveransDatum().toString(),
                    meta.getBreadcrumbId().toString(),
                    meta.getGallringsDatum() != null ? meta.getGallringsDatum().toString() : null,
                    meta.getKorrelationsId() != null ? meta.getKorrelationsId() : null
            );
        } catch (Exception e) {
            throw new MimerKlientException("Failed to save data delivery in Mimer: ", e);
        }

        DataleveransSvar svar;
        try {
            svar = response.readEntity(DataleveransSvar.class);
        } catch (Exception e) {
            throw new MimerKlientException("Failed to parse response from Mimer", e);
        }
        return svar.getUuid();
    }


    /**
     * hamtaLeveransByKorrelationsId tar emot ett korrelationsId och retunerar en lista med dataobjekt som korrelerar med det angivna ID't.
     * Om inga objekt hittas retuneras en tom lista.
     * <p>
     * @param meta Metadata som kring leveransen. Sätts som headers i anropet till Mimer
     * @param korrelationsId Korrelations ID't för leveransen som ska hämtas
     * @return Den specificerade dataleveransen
     */
    public List<DataObject> hamtaLeveransByKorrelationsId(LeveransMetadata meta, String korrelationsId) {
        Response response;
        try {
            response = slussenClient.getDataleveransByKorrelationIdV1(meta.getKonsument(), korrelationsId);
        } catch (Exception e) {
            throw new MimerKlientException("Failed to fetch delivery from Mimer: ", e);
        }
        String entity = response.readEntity(String.class);
        if (entity.isEmpty()) {
            return new ArrayList<>();
        }
        return dataTransformer.deserialisera(entity);
    }

    /**
     * hamtaLeveransByUuid tar emot ett UUID och retunerar en lista med dataobjekt som korrelerar med det angivna ID't.
     * Om inga objekt hittas retuneras en tom lista.
     * <p>
     * @param meta Metadata som kring leveransen. Sätts som headers i anropet till Mimer
     * @param uuid ID't på leveransen som ska hämtas
     * @return Den specificerade dataleveransen
    */
    public List<DataObject> hamtaLeveransByUuid(LeveransMetadata meta, UUID uuid) {
        Response response;
        try {
            response = slussenClient.getDataDeliveryFromS3V1(meta.getKonsument(), uuid.toString());
        } catch (Exception e) {
            throw new MimerKlientException("Failed to fetch delivery from Mimer: ", e);
        }
        String entity = response.readEntity(String.class);
        if (entity.isEmpty()) {
            return new ArrayList<>();
        }
        return dataTransformer.deserialisera(entity) != null ? dataTransformer.deserialisera(entity) : new ArrayList<>();
    }

}
