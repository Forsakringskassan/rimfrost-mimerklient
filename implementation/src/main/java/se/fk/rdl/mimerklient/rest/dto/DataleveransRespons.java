package se.fk.rdl.mimerklient.rest.dto;

import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.UUID;

/**
 * Svar på ett mottaget dataleverans meddelande.
 */
@Value
@Builder
@Jacksonized
public class DataleveransRespons
{
    String url;
    String relativUrl;
    UUID leveransId;

    public boolean isValid()
    {
        return url != null && relativUrl != null && leveransId != null;
    }
}
