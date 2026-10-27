package se.fk.mimer.model.dto;

import java.time.OffsetDateTime;

public record LeveransDetaljer(String leveransId, OffsetDateTime mottagen, Integer storlek, String korrelationsId,
                               String objektnyckel, String url)
{
}
