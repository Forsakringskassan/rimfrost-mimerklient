package se.fk.rdl.mimerklient.internal.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import jakarta.enterprise.context.ApplicationScoped;
import se.fk.mimer.producermodels.DataObject;
import se.fk.rdl.mimerklient.api.exceptions.MimerKlientException;
import se.fk.rdl.slussen.model.Dataleverans;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@ApplicationScoped
public class DataTransformer {

    ObjectMapper objectMapper;

    public DataTransformer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.objectMapper.registerModule(new Jdk8Module());
    }

    public String serialisera(List<DataObject> dataObjectList) {
        Object ctx = readJson("context.json");
        Dataleverans dataleverans = new Dataleverans(ctx, dataObjectList);
        return parseDataleveransToString(dataleverans);
    }

    public List<DataObject> deserialisera(String dataleverans) {
        Dataleverans dl = parseDataleveransFromString(dataleverans);
        return dl.getDataObjects();
    }

    Dataleverans parseDataleveransFromString(String dataleverans) {
        try {
            return objectMapper.readValue(dataleverans, Dataleverans.class);
        } catch (IOException e) {
            throw new MimerKlientException("Error parsing dataleverans from string", e);
        }
    }

    String parseDataleveransToString(Dataleverans dataDelivery) {
        ObjectWriter ow = objectMapper.writer().withDefaultPrettyPrinter();
        try {
            return ow.writeValueAsString(dataDelivery);
        } catch (JsonProcessingException e) {
            throw new MimerKlientException("Failed to parse dataleverans to string", e);
        }
    }

    Object readJson(String fileName) {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("File not found: " + fileName);
            }
            return objectMapper.readValue(inputStream, Object.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read JSON file: " + fileName, e);
        }
    }
}
