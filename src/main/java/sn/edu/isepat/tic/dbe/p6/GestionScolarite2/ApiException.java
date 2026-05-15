package sn.edu.isepat.tic.dbe.p6.GestionScolarite2;

import java.time.LocalDateTime;

import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.dto.ErrorResponse;

public class ApiException extends RuntimeException{
    private ErrorResponse errorResponse ;
    public ApiException(Integer status , String message){
        super("code : "+status+"msg"+message);
        errorResponse = new ErrorResponse(status , message , LocalDateTime.now());
    }
}
