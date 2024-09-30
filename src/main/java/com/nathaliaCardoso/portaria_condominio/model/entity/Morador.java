package com.nathaliaCardoso.portaria_condominio.model.entity;

import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorDTO;
import com.nathaliaCardoso.portaria_condominio.utils.enums.Tipo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Morador {

    //private x foto; ?

    private int idMoradorP = Integer.parseInt(getCasa() + getCpf());
    private int casa;
    private Tipo categoria;
    private String nome;
    private String cpf;
    private String rg;
    private String dataNasc;
    private String email;
    private String telResidencial;
    private String telComercial;
    private String telCelular;
    private boolean autorizacaoWhatsApp;


    public static Morador converter(MoradorDTO mpDTO) {
        Morador morador = new Morador();

        morador.setIdMoradorP(mpDTO.getIdMoradorP());
        morador.setNome(mpDTO.getNome());
        morador.setCpf(mpDTO.getCpf());
        morador.setCasa(mpDTO.getCasa());
        morador.setCategoria(mpDTO.getCategoria());
        morador.setRg(mpDTO.getRg());
        morador.setDataNasc(mpDTO.getDataNasc());
        morador.setTelResidencial(mpDTO.getTelResidencial());
        morador.setTelComercial(mpDTO.getTelComercial());
        morador.setTelCelular(mpDTO.getTelCelular());
        morador.setAutorizacaoWhatsApp(mpDTO.isAutorizacaoWhatsApp());
        morador.setEmail(mpDTO.getEmail());

        return morador;
    }
}
