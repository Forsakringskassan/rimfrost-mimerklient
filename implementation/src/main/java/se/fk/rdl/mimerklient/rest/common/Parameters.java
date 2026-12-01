package se.fk.rdl.mimerklient.rest.common;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor( access = AccessLevel.PRIVATE )
public class Parameters
{
    @NoArgsConstructor( access = AccessLevel.PRIVATE )
    public static final class Headers
    {
        public static final String BREADCRUMB = "BREADCRUMB-ID";
        public static final String KORTNR = "KORTNR";
        public static final String AVSANDARE = "AVSANDARE";
        public static final String KONSUMENT = "KONSUMENT";
    }
}
