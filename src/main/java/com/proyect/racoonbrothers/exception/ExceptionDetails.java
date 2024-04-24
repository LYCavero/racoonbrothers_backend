package com.proyect.racoonbrothers.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExceptionDetails {

    private Integer status;
    private String severity = "error";
    private String messageUser = "Ha ocurrido un error inesperado, por favor contacte al administrador";

    public ExceptionDetails(String severity, String messageUser){
        this.messageUser = messageUser;
        this.severity = severity;
    }

}
