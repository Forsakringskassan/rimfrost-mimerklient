package se.fk.rdl.mimerklient.api;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.net.URI;
import java.time.Duration;
import java.time.temporal.ChronoUnit;

@Getter
@Setter
@AllArgsConstructor
public class MimerClientConfig
{
    private URI baseUri;
    private Duration connectTimeout;
    private Duration readTimeout;

    public MimerClientConfig( URI baseUri )
    {
        this.baseUri = baseUri;
        this.connectTimeout = Duration.of( 5, ChronoUnit.SECONDS );
        this.readTimeout = Duration.of( 10, ChronoUnit.SECONDS );
    }
}
