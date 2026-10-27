package se.fk.rdl.mimerklient.facade;

public enum ObjectKeyPrefixes
{
    HANDLAGGNINGAR( "handlaggningar" ),
    YRKANDEN( "yrkanden" ),
    UNDERLAG( "underlag" );

    ObjectKeyPrefixes( String prefix )
    {
        this.prefix = prefix;
    }

    private final String prefix;

    public String prefix()
    {
        return this.prefix;
    }

    public String prefix( String s3prefix )
    {
        return s3prefix.startsWith( "/" ) ?
                this.prefix + s3prefix :
                this.prefix + "/" + s3prefix;
    }

}
