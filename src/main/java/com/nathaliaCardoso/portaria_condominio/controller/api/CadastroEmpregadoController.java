package com.nathaliaCardoso.portaria_condominio.controller.api;

import java.net.URL;
import java.util.ResourceBundle;

import com.nathaliaCardoso.portaria_condominio.controller.dto.EmpregadosDTO;
import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorDTO;
import com.nathaliaCardoso.portaria_condominio.model.services.EmpregadoService;
import com.nathaliaCardoso.portaria_condominio.utils.enums.Turno;
import com.nathaliaCardoso.portaria_condominio.viewer.CondominioAcess;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

public class CadastroEmpregadoController implements Initializable {

    @FXML
    private TextField cargo;

    @FXML
    private TextField nome;

    @FXML
    private TextField rg;

    @FXML
    private ChoiceBox<String> turno;
    EmpregadoService service = new EmpregadoService();
    private String[] turnos = {"Manhã","Tarde","Noite","Integral"};
    static int idMoradorP, apartamento;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        // TODO Auto-generated method stub
        turno.getItems().addAll(turnos);
    }

    public static void cadastroEmpregado(MoradorDTO mpDTO) {
        CondominioAcess.telaCadastroEmpregado();
        idMoradorP = mpDTO.getIdMoradorP();
        apartamento = mpDTO.getCasa();
    }

    @FXML
    void cadastrar(ActionEvent event) {
        EmpregadosDTO dto = new EmpregadosDTO();
        dto.setNome(nome.getText());
        dto.setCargo(cargo.getText());
        dto.setRg(rg.getText());
        dto.setTurno(Turno.valueOf(turno.getValue()));
        int id = service.cadastrar(dto);
        dto.setId(id);
        CondominioAcess.telaRegistroEmpregado();
    }

    @FXML
    void telaRegistros(ActionEvent event) {
        CondominioAcess.telaRegistroMoradorPrincipal();
    }
}
