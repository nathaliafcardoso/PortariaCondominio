package com.nathaliaCardoso.portaria_condominio.model.entity;

import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorSecundarioDTO;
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

    public static MoradoresSecundarios converter(MoradorSecundarioDTO msDTO) {

        MoradoresSecundarios ms = new MoradoresSecundarios();

        ms.setId(msDTO.getId());
        ms.setNome(msDTO.getNome());
        ms.setCasa(msDTO.getCasa());
        ms.setDataNasc(msDTO.getDataNasc());
        ms.setParentesco(msDTO.getParentesco());
        ms.setIdMoradorP(msDTO.getIdMoradorP());

        return ms;

    }

}
