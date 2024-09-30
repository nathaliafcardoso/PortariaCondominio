package com.nathaliaCardoso.portaria_condominio.controller.api;

import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorDTO;
import com.nathaliaCardoso.portaria_condominio.controller.dto.VeiculosDTO;
import com.nathaliaCardoso.portaria_condominio.model.services.VeiculosService;
import com.nathaliaCardoso.portaria_condominio.viewer.CondominioAcess;
import javafx.fxml.FXML;

import java.awt.*;
import java.awt.event.ActionEvent;

public class CadastroVeiculoController {

    @FXML
    private TextField cor;
    @FXML private TextField marca;
    @FXML private TextField modelo;
    @FXML private TextField placa;
    VeiculosService bo = new VeiculosService();
    static int idMoradorP, casa;

    public static void cadastroVeiculoS(MoradorDTO vDTO) {
        CondominioAcess.telaCadastroVeiculo();
        idMoradorP = vDTO.getIdMoradorP();
        casa = vDTO.getCasa();
    }


    @FXML void cadastrar(ActionEvent event) {
        VeiculosDTO dto = new VeiculosDTO();
        dto.setCor(cor.getText());
        dto.setMarca(marca.getText());
        dto.setModelo(modelo.getText());
        dto.setPlaca(placa.getText());
        dto.setCasa(casa);
        dto.setIdMoradorP(idMoradorP);
        int id = bo.cadastrar(dto);
        dto.setId(String.valueOf(id));
        CondominioAcess.telaRegistroVeiculo();
    }

    @FXML void telaRegistros() {
        CondominioAcess.telaRegistroMoradorPrincipal();
    }
}
