package se.fk.rdl.mimerklient.utils;

import com.fasterxml.jackson.core.JsonParseException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class JsonValidatorTest
{
    @Test
    void isValidJson_catchesBlankJson()
    {
        assertDoesNotThrow( () -> {
                    assertFalse( JsonValidator.isValidJson( "" ) );
                    assertFalse( JsonValidator.isValidJson( null ) );
                }
        );
    }

    @Test
    void isValidJson_catchesBadJson()
    {
        assertThrows( JsonParseException.class,
                () -> assertFalse( JsonValidator.isValidJson( """
                        { jagärinte: "OK JSON", [] }}
                        """ )
                )
        );
    }
}
