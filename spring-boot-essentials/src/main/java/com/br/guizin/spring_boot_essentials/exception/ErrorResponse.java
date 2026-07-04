package com.br.guizin.spring_boot_essentials.exception;

import lombok.*;

import java.awt.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ErrorResponse {

    private String message;
    private Integer status;
}
