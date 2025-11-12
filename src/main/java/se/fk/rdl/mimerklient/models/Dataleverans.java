package se.fk.rdl.mimerklient.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Dataleverans
{
    @JsonProperty( "@context" )
    private @Valid Object atContext;
    @JsonProperty( "data" )
    private @Valid List<DataObject> dataObjects = new ArrayList<>();
}
