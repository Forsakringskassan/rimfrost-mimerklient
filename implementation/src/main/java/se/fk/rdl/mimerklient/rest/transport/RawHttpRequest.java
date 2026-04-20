package se.fk.rdl.mimerklient.rest.transport;

import java.net.URI;
import java.util.Map;

public record RawHttpRequest(
        String method,
        URI uri,
        Map<String, String> headers,
        String body
)
{
}
