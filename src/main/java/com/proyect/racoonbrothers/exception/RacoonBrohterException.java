package com.proyect.racoonbrothers.exception;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RacoonBrohterException extends Exception{

    private ExceptionDetails details;
    private String messageDev;


    public RacoonBrohterException(String messageDev, Throwable e, ExceptionDetails details){
        super(e.getMessage());
        this.messageDev = messageDev;
        this.details = details;
    }

    public RacoonBrohterException(String messageDev, String messageException, ExceptionDetails details){
        super(messageException);
        this.messageDev = messageDev;
        this.details = details;
    }

}
