package com.greentracker.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;

@Data
@Document(collection = "empresas")
public class Empresa {
    @Id
    private String id;
    private String nome;
    private String sector;
    private String localizacao;
    private String data_registro;
}
