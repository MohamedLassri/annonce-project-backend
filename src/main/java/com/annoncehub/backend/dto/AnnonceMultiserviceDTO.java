package com.annoncehub.backend.dto;



import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class AnnonceMultiserviceDTO extends AnnonceDTO {
    private String typeService; // Mariage, Cours de soutien, Services divers
}