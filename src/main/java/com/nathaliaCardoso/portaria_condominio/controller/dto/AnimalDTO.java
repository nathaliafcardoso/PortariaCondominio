package com.nathaliaCardoso.portaria_condominio.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AnimalDTO extends MoradorDTO {

    private int id;
    private String especie;
    private String nome;
    private String raca;
    private String cor;


    public void setId(int id) {
        if(id <= 0) {
            System.out.println("ID "+ id +" não é válido.");
        } else this.id = id;
    }


    public void setEspecie(String especie) {
        if(especie == null || especie.equals(" ") || especie.equals("0")) {
            System.out.println("Espécie "+ especie +" não é válido.");
        } else this.especie = especie;
    }

    public void setNome(String nome) {
        if(nome == null || nome.equals(" ") || nome.equals("0")) {
            System.out.println("Nome "+ nome +" não é válido.");
        } else this.nome = nome;
    }


    public void setRaca(String raca) {
        if(raca == null || raca.equals(" ") || raca.equals("0")) {
            System.out.println("Raça "+ raca +" não é válido.");
        } else this.raca = raca;
    }


    public void setCor(String cor) {
        if(cor == null || cor.equals(" ") || cor.equals("0")) {
            System.out.println("Cor "+ cor +" não é válido.");
        } else this.cor = cor;
    }

}
