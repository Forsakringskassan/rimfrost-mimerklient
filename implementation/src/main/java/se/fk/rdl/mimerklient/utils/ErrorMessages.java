package se.fk.rdl.mimerklient.utils;

public class ErrorMessages
{
    private ErrorMessages()
    {
        /* This utility class should not be instantiated */
    }

    public static final String ENCODE_DELIVERY_ERROR = "Gick inte att encoda leveransen: ";
    public static final String DELIVERY_TRANSPORT_ERROR = "Gick inte att spara leverans i Mimer: ";
    public static final String FETCH_ERROR = "Gick inte att hämta leverans från Mimer: ";
    public static final String CODEC_CREATION_ERROR = "Kunde inte skapa instans av MimerCodec: ";
    public static final String DATALEVERANS_RESPONSE_PARSE_ERROR = "Kunde inte parsa respons från Mimer: ";
}
