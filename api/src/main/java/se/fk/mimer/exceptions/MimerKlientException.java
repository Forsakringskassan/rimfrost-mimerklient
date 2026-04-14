package se.fk.mimer.exceptions;

import lombok.Getter;

@Getter
public class MimerKlientException extends RuntimeException
{
    private static final long serialVersionUID = 8864568905912412405L;
    private final int httpStatusCode;

    public MimerKlientException( String message, Exception e )
    {
        super( message, e );
        this.httpStatusCode = 500;
    }

    public MimerKlientException( String message, Throwable cause )
    {
        super( message, cause );
        this.httpStatusCode = 500;
    }

    public MimerKlientException( String message, int httpStatusCode, Exception e )
    {
        super( message, e );
        this.httpStatusCode = httpStatusCode;
    }

    public MimerKlientException( String message, int httpStatusCode )
    {
        super( message );
        this.httpStatusCode = httpStatusCode;
    }

    public MimerKlientException( String message )
    {
        super( message );
        this.httpStatusCode = 500;
    }
}
