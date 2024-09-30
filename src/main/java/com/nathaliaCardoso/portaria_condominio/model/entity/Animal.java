package com.nathaliaCardoso.portaria_condominio.model.entity;

import com.nathaliaCardoso.portaria_condominio.controller.dto.AnimalDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Animal extends Morador {

    private String id = getIdMoradorP() + getNome();
    private String especie;
    private String nome;
    private String raca;
    private String cor;

    public static Animal converter(AnimalDTO dto) {
        Animal animal = new Animal();
        animal.setCasa(dto.getCasa());
        animal.setCor(dto.getCor());
        animal.setEspecie(dto.getEspecie());
        animal.setId(String.valueOf(dto.getId()));
        animal.setIdMoradorP(dto.getIdMoradorP());
        animal.setNome(dto.getNome());
        animal.setRaca(dto.getRaca());
        return animal;
    }
}
