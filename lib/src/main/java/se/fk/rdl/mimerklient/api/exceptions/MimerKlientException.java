package se.fk.rdl.mimerklient.api.exceptions;

public class MimerKlientException extends RuntimeException
{
    private final int httpStatusCode;

    public MimerKlientException( String message, Exception e )
    {
        super( message, e );
        this.httpStatusCode = 500;
    }
}
