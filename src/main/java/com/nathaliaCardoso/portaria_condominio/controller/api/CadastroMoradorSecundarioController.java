package com.nathaliaCardoso.portaria_condominio.controller.api;

import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorDTO;
import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorSecundarioDTO;
import com.nathaliaCardoso.portaria_condominio.model.services.MoradoresSecundariosService;
import com.nathaliaCardoso.portaria_condominio.viewer.CondominioAcess;
import javafx.fxml.FXML;

import java.awt.*;
import java.awt.event.ActionEvent;

public class CadastroMoradorSecundarioController {

    @FXML
    private TextField nascimento;
    @FXML private TextField nome;
    @FXML private TextField parentesco;
    MoradoresSecundariosService bo = new MoradoresSecundariosService();
    static int idMoradorP, casa;

    public static void cadastroMoradorS(MoradorDTO mpDTO) {
        CondominioAcess.telaCadastroMoradorSecundario();
        idMoradorP = mpDTO.getIdMoradorP();
        casa = mpDTO.getCasa();
    }

    @FXML
    void cadastrar(ActionEvent event) {
        MoradorSecundarioDTO dto = new MoradorSecundarioDTO();
        dto.setNome(nome.getText());
        dto.setParentesco(parentesco.getText());
        dto.setDataNasc(nascimento.getText());
        dto.setCasa(casa);
        dto.setIdMoradorP(idMoradorP);
        int id = bo.cadastrar(dto);
        dto.setId(id);
        CondominioAcess.telaRegistroMoradorSecundario();
    }

    @FXML
    public void telaRegistros() {
        CondominioAcess.telaRegistroMoradorPrincipal();
    }
}
