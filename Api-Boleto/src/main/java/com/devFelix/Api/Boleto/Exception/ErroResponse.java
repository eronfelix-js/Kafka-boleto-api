package com.devFelix.Api.Boleto.Exception;

import lombok.*;

import java.util.Date;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErroResponse {

    private String erro;
    private Date timeStamp;
    private int codigo;
    private String path;
}
