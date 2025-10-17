package se.fk.rdl.mimerproxy.exceptions;

public class MimerProxyException extends RuntimeException
{
    public MimerProxyException( String message, Exception e )
    {
        super( message, e );
    }
}
