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
}
