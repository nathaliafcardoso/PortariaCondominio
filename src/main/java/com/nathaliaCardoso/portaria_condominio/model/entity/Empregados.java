package com.nathaliaCardoso.portaria_condominio.model.entity;

import com.nathaliaCardoso.portaria_condominio.controller.dto.EmpregadosDTO;
import com.nathaliaCardoso.portaria_condominio.utils.enums.Turno;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Empregados {

    private int id;
    private String nome;
    private String cargo;
    private String rg;
    private Turno turno;

    public static Empregados converter(EmpregadosDTO mpDTO) {
        Empregados empregado = new Empregados();
        empregado.setId(mpDTO.getId());
        empregado.setNome(mpDTO.getNome());
        empregado.setRg(mpDTO.getRg());
        empregado.setTurno(mpDTO.getTurno());
        empregado.setCargo(mpDTO.getCargo());

        return empregado;
    }
}
