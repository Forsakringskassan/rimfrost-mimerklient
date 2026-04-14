package se.fk.rdl.mimerklient.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

public class ErrorMessages
{
    private ErrorMessages()
    {
        /* This utility class should not be instantiated */
    }

    @NoArgsConstructor( access = AccessLevel.PRIVATE )
    public static final class Http
    {
        public static final String IO = "I/O-fel vid anrop mot Mimer.";
        public static final String UNKNOWN_HOST = "Okänd host. Kontrollera baseUrl.";
        public static final String INTERRUPTED = "Anropet mot Mimer blev avbrutet.";
        public static final String CONNECTION = "Kunde inte ansluta till Mimer. Kontrollera baseUrl eller att " +
                "tjänsten är uppe.";
        public static final String TIMEOUT = "Timeout vid anrop mot Mimer";
        public static final String COMMON = "Anropet mot Mimer misslyckades. ";
    }

    public static final String ENCODE_DELIVERY_ERROR = "Gick inte att encoda leveransen: ";
    public static final String CODEC_CREATION_ERROR = "Kunde inte skapa instans av MimerCodec: ";
    public static final String DATALEVERANS_RESPONSE_PARSE_ERROR = "Kunde inte parsa respons från Mimer: ";
    public static final String DATALEVERANS_RESPONSE_INVALID_ERROR = "Ogiltligt svar från Mimer";
}
