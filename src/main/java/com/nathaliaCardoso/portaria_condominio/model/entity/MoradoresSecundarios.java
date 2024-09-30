package com.nathaliaCardoso.portaria_condominio.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoradoresSecundarios extends Morador {

    private int id =  Integer.parseInt(getCasa() + getCpf());
    private String nome;
    private String parentesco;
    private int idMoradorP = getIdMoradorP();

}
