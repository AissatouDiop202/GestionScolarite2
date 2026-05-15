package sn.edu.isepat.tic.dbe.p6.GestionScolarite2.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
        Integer status ,
        String message ,
        LocalDateTime timesStamp
) {}

