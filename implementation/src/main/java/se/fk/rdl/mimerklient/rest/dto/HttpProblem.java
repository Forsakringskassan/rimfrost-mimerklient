package se.fk.rdl.mimerklient.rest.dto;

import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder
@Jacksonized
public class HttpProblem
{
    String title;
    String detail;
    Long statusCode;
    String status;
    String message;

    public String toErrorMessage()
    {
        return String.format(
                "Status: %d %s. %s%n",
                statusCode,
                status,
                message
        );
    }
}
