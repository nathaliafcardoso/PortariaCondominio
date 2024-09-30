package com.nathaliaCardoso.portaria_condominio.controller.api;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import com.nathaliaCardoso.portaria_condominio.controller.dto.EmpregadosDTO;
import com.nathaliaCardoso.portaria_condominio.model.services.EmpregadoService;
import com.nathaliaCardoso.portaria_condominio.viewer.CondominioAcess;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;

public class RegistroEmpregadoController  implements Initializable {

    @FXML
    private TableColumn<EmpregadosDTO, String> columnApartamento;

    @FXML
    private TableColumn<EmpregadosDTO, String> columnCargo;

    @FXML
    private TableColumn<EmpregadosDTO, String> columnId;

    @FXML
    private TableColumn<EmpregadosDTO, String> columnIdMoradorP;

    @FXML
    private TableColumn<EmpregadosDTO, String> columnNome;

    @FXML
    private TableColumn<EmpregadosDTO, String> columnRg;

    @FXML
    private TableColumn<EmpregadosDTO, String> columnTurno;

    @FXML
    private Pane confirmarExclusao;
    @FXML private TableView<EmpregadosDTO> tabelaMoradorSecundario;
    EmpregadoService service = new EmpregadoService();
    private ObservableList<EmpregadosDTO> listaMoradoresS;

    public void initialize(URL arg0, ResourceBundle arg1) {
        // TODO Auto-generated method stub
        listarEmpregados();
    }

    public void listarEmpregados() {
        List<EmpregadosDTO> moradoresS = service.listar();
        listaMoradoresS = FXCollections.observableArrayList(moradoresS);
        columnNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        columnCargo.setCellValueFactory(new PropertyValueFactory<>("cargo"));
        columnTurno.setCellValueFactory(new PropertyValueFactory<>("turno"));
        columnRg.setCellValueFactory(new PropertyValueFactory<>("rg"));
        columnId.setCellValueFactory(new PropertyValueFactory<>("id"));

        tabelaMoradorSecundario.setItems(listaMoradoresS);
    }

    @FXML
    public void cancelar(ActionEvent event) {
        confirmarExclusao.setVisible(false);
    }

    @FXML
    public void confirmarExclusao(ActionEvent event) {
        confirmarExclusao.setVisible(true);
    }

    @FXML
    public void excluir(ActionEvent event) {
        EmpregadosDTO dto = new EmpregadosDTO();

        dto.setId(tabelaMoradorSecundario.getSelectionModel().getSelectedItem().getId());
        dto.setNome(tabelaMoradorSecundario.getSelectionModel().getSelectedItem().getNome());;
        dto.setCargo(tabelaMoradorSecundario.getSelectionModel().getSelectedItem().getCargo());
        dto.setTurno(tabelaMoradorSecundario.getSelectionModel().getSelectedItem().getTurno());
        dto.setRg(tabelaMoradorSecundario.getSelectionModel().getSelectedItem().getRg());

        service.apagar(dto);

        confirmarExclusao.setVisible(false);
        listarEmpregados();
    }

    @FXML
    public void telaCadastrar(ActionEvent event) {
        CondominioAcess.telaCadastroEmpregado();
    }

    @FXML
    public void telaEditar(ActionEvent event) {
        EmpregadosDTO dto = new EmpregadosDTO();

        dto.setId(tabelaMoradorSecundario.getSelectionModel().getSelectedItem().getId());
        dto.setNome(tabelaMoradorSecundario.getSelectionModel().getSelectedItem().getNome());;
        dto.setTurno(tabelaMoradorSecundario.getSelectionModel().getSelectedItem().getTurno());
        dto.setCargo(tabelaMoradorSecundario.getSelectionModel().getSelectedItem().getCargo());
        dto.setRg(tabelaMoradorSecundario.getSelectionModel().getSelectedItem().getRg());

        EditarEmpregadoController.telaEditar(dto);
    }

    @FXML
    public void telaMain() {
        CondominioAcess.telaRegistroMoradorPrincipal();
    }
}
