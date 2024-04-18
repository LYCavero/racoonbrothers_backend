package com.proyect.racoonbrothers.exception;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ExceptionDetails {

    private Integer status;
    private String severity = "error";
    private String messageUser = "Ha ocurrido un error inesperado, por favor contacte al administrador";

    public ExceptionDetails(String messageUser, String severity){
        super();
        this.messageUser = messageUser;
        this.severity = severity;
    }

}
