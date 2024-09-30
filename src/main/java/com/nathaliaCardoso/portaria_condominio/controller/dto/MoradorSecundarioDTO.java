package com.nathaliaCardoso.portaria_condominio.controller.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class MoradorSecundarioDTO extends MoradorDTO{

    private int id =  Integer.parseInt(getCasa() + getCpf());
    private String nome;
    private String parentesco;

    public MoradorSecundarioDTO(int id, String parentesco, String dataNasc) {
        setId(id);
        setNome(parentesco + " do morador ID: " + getIdMoradorP());
        setParentesco(parentesco);
        setDataNasc(dataNasc);
    }


    public void setId(int id) {
        if(id <= 0) {
            System.out.println("ID "+ id +" não é válido.");
        } else this.id = id;
    }

    public void setNome(String nome) {
        if(nome == null || nome.equals(" ") || nome.equals("0")) {
            System.out.println("Nome "+ nome +" não é válido.");
        } else this.nome = nome;
    }


    public void setParentesco(String parentesco) {
        if(parentesco == null || parentesco.equals(" ") || parentesco.equals("0")) {
            System.out.println("Parentesco "+ parentesco +" não é válido.");
        } else this.parentesco = parentesco;
    }
}
