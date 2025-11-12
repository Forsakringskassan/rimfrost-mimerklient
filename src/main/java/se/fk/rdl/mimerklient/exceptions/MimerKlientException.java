package se.fk.rdl.mimerklient.exceptions;

public class MimerKlientException extends RuntimeException
{
    public MimerKlientException( String message, Exception e )
    {
        super( message, e );
    }
}
