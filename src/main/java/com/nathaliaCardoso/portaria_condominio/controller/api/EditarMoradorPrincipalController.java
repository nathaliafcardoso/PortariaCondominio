package com.nathaliaCardoso.portaria_condominio.controller.api;

import java.net.URL;
import java.util.ResourceBundle;

import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorDTO;
import com.nathaliaCardoso.portaria_condominio.model.services.MoradorService;
import com.nathaliaCardoso.portaria_condominio.utils.enums.Tipo;
import com.nathaliaCardoso.portaria_condominio.viewer.CondominioAcess;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

public class EditarMoradorPrincipalController implements Initializable {

    @FXML private TextField casa;
    @FXML private TextField cpf;
    @FXML private TextField email;
    @FXML private TextField nasc;
    @FXML private TextField nome;
    @FXML private TextField rg;
    @FXML private TextField telCelular;
    @FXML private TextField telComercial;
    @FXML private TextField telResidencial;
    @FXML private ChoiceBox<String> categoria;
    @FXML private CheckBox zap;
    private String[] categorias = {"Proprietario","Locatario"};
    private static int id;
    MoradorService service = new MoradorService();

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        // TODO Auto-generated method stub
        categoria.getItems().addAll(categorias);
    }

    public static void telaEditar(MoradorDTO mpDTO) {
        CondominioAcess.telaEdicaoMoradorPrincipal();
        id = mpDTO.getIdMoradorP();
    }

    @FXML
    public void editar() {
        MoradorDTO dto = new MoradorDTO();
        dto.setIdMoradorP(id);
        dto.setNome(nome.getText());
        dto.setCpf(cpf.getText());
        dto.setRg(rg.getText());
        dto.setEmail(email.getText());
        dto.setCasa(Integer.parseInt(casa.getText()));
        dto.setCategoria(Tipo.valueOf(categoria.getValue()));
        dto.setDataNasc(nasc.getText());
        dto.setTelCelular(telCelular.getText());
        dto.setTelComercial(telComercial.getText());
        dto.setTelResidencial(telResidencial.getText());
        dto.setAutorizacaoWhatsApp(zap.isSelected());
        service.editar(dto);
        telaRegistros();
    }

    public void telaRegistros() {
        CondominioAcess.telaRegistroMoradorPrincipal();
    }

}
