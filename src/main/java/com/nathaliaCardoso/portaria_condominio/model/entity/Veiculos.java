package com.nathaliaCardoso.portaria_condominio.model.entity;

import com.nathaliaCardoso.portaria_condominio.controller.dto.VeiculosDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Veiculos extends Morador{

    private String id = getIdMoradorP() + getPlaca();
    private String marca;
    private String modelo;
    private String cor;
    private String placa;


    public static Veiculos converter(VeiculosDTO vDTO) {

        Veiculos veiculos = new Veiculos();

        veiculos.setId(vDTO.getId());
        veiculos.setMarca(vDTO.getMarca());
        veiculos.setModelo(vDTO.getModelo());
        veiculos.setCor(vDTO.getCor());
        veiculos.setPlaca(vDTO.getPlaca());

        return veiculos;

    }

}
