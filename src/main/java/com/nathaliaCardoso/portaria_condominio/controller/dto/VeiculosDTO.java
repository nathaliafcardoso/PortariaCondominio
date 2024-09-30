package com.nathaliaCardoso.portaria_condominio.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VeiculosDTO extends MoradorDTO {

    private String id = getIdMoradorP() + getPlaca();
    private String marca;
    private String modelo;
    private String cor;
    private String placa;


    public void setMarca(String marca) {
        if (marca == null || marca.equals(" ") || marca.equals("0")) {
            System.out.println("Marca " + marca + " não é valido.");
        } else this.marca = marca;
    }


    public void setModelo(String modelo) {
        if (modelo == null || modelo.equals(" ") || modelo.equals("0")) {
            System.out.println("Modelo " + modelo + " não é valido.");
        } else this.modelo = modelo;
    }

    public void setCor(String cor) {
        if (cor == null || cor.equals(" ") || cor.equals("0")) {
            System.out.println("Cor " + cor + " não é valido.");
        } else this.cor = cor;
    }

    public void setPlaca(String placa) {
        if (placa == null || placa.equals(" ") || placa.equals("0")) {
            System.out.println("Placa " + placa + " não é valido.");
        } else this.placa = placa;
    }
}
