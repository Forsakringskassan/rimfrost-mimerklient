package se.fk.mimer.model;

import lombok.Getter;

import java.util.UUID;

/**
 * Representerar metadata gällande mimeranrop.
 *
 * <p><strong>Obligatoriska fält:</strong>
 * <ul>
 *   <li>{@code avsandare} - Avsändare som motsvarar vem eller vart anropet har skickats ifrån.</li>
 *   <li>{@code kortnr} - Kortnr från den som skickat anropet (handläggarens kortnummer)</li>
 *   <li>{@code breadcrumbId} - Används för att få spårbarhet genom hela anropsflödet.</li>
 * </ul>
 *
 */
@Getter
public abstract class Metadata
{
    protected Metadata( String avsandare, String kortnr, UUID breadcrumbId )
    {
        this.avsandare = requireNonBlank( avsandare, "avsandare" );
        this.kortnr = requireNonBlank( kortnr, "kortnr" );
        this.breadcrumbId = (UUID) requireNotNull( breadcrumbId, "breadcrumbId" );
    }

    private final String avsandare;
    private final String kortnr;
    private final UUID breadcrumbId;

    protected static String requireNonBlank( String value, String fieldName )
    {
        if( value == null || value.isBlank() )
        {
            throw new IllegalArgumentException( fieldName + " must not be null or blank" );
        }
        return value;
    }

    protected static Object requireNotNull( Object value, String fieldName )
    {
        if( value == null )
        {
            throw new IllegalArgumentException( fieldName + " must not be null or blank" );
        }
        return value;
    }
}
