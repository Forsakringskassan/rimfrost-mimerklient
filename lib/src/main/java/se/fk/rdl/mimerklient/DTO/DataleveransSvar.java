package se.fk.rdl.mimerklient.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Value;

import java.util.UUID;

@Value
@Getter
@AllArgsConstructor
@NoArgsConstructor(force = true)
@JsonTypeName( "DataleveransSvar" )
/**
 * Information om var dataleveransen går att hämta i sin originalform.
 *
 * @param url    The url where the dataleverans can be retrieved.
 * @param uuid   The uuid for the dataleverans.
 */
public class DataleveransSvar
{
    @NotNull
    @JsonProperty( "url" )
    String url;// Full URL

    @NotNull
    @JsonProperty("relativeUrl")
    String relativeUrl;

    @NotNull
    @JsonProperty( "uuid" )
    UUID uuid;
}