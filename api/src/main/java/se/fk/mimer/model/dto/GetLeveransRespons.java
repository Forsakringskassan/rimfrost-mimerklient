package se.fk.mimer.model.dto;

import java.time.OffsetDateTime;

public record GetLeveransRespons(String leveransId, OffsetDateTime mottagen, Integer storlek, String korrelationsId,
                                 String data)
{
}
