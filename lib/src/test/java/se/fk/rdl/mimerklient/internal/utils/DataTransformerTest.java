package se.fk.rdl.mimerklient.internal.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import se.fk.mimer.producermodels.DataObject;
import se.fk.mimer.producermodels.Kundbehov;
import se.fk.rdl.mimerklient.internal.utils.DataTransformer;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DataTransformerTest
{

    ObjectMapper objectMapper = new ObjectMapper();
    DataTransformer dataTransformer = new DataTransformer( objectMapper );


    @Test
    void serialisering()
    {
        // Given
        Kundbehov kundbehov = new Kundbehov();

        List<DataObject> listOfDataObject = new ArrayList<>();

        listOfDataObject.add( kundbehov );

        // When
        String dataleverans = dataTransformer.serialisera( listOfDataObject );

        // Then
        assertEquals(true, !dataleverans.isEmpty());

    }

    @Test
    void readJsonThrowsIllegalArgumentExceptionWhenPointingToWrongFilename()
    {
        assertThrows( RuntimeException.class, () -> dataTransformer.readJson( "" ) );
    }
}