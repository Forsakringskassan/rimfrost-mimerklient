package se.fk.rdl.mimerklient.fixtures;

import se.fk.mimer.codec.v1.dto.Metadata;

import java.time.Instant;
import java.util.UUID;

public class MetadataFixtures
{
    private MetadataFixtures() {}

    // SJP
    public static Metadata metadataSJP() {
        String uuid = UUID.randomUUID().toString();
        return Metadata.builder()
                .producentId( "SJP" )
                .publicerareId( "sjukpenning-1234" )
                .eventId( uuid )
                .createdAt( Instant.now() )
                .breadcrumbId( "breadcrumb-" + uuid)
                .korrelationsId( "korr-" + uuid)
                .build();
    }
}
