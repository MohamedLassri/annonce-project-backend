package com.annoncehub.backend.dto;

import lombok.Data;

@Data
public class AnnonceImmoDTO extends AnnonceDTO {
    private String typeTransaction;
    private String typeBien;
    private Double surface;
    private Integer nombreChambres;
}
