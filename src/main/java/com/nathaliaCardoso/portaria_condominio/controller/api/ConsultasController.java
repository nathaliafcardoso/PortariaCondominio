package com.nathaliaCardoso.portaria_condominio.controller.api;

import com.nathaliaCardoso.portaria_condominio.controller.dto.ConsultasDTO;
import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorDTO;
import com.nathaliaCardoso.portaria_condominio.model.services.MoradorService;
import com.nathaliaCardoso.portaria_condominio.viewer.CondominioAcess;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ConsultasController implements Initializable {

    @FXML
    private javafx.scene.control.TableColumn<ConsultasDTO, String> columMoradorS;

    @FXML
    private javafx.scene.control.TableColumn<ConsultasDTO, String> columnAnimal;

    @FXML
    private javafx.scene.control.TableColumn<ConsultasDTO, String> columnEmpregado;

    @FXML
    private javafx.scene.control.TableColumn<ConsultasDTO, String> columnId;

    @FXML
    private javafx.scene.control.TableColumn<ConsultasDTO, String> columnNome;

    @FXML
    private TableColumn<ConsultasDTO, String> columnVeiculo;

    @FXML
    private Pane confirmarExclusao;

    @FXML
    private TextField pesquisa;

    @FXML
    private TableView<ConsultasDTO> tabelaConsultas;

    private ObservableList<ConsultasDTO> consultasMP;

    MoradorService boMP = new MoradorService();

    static int id;
    static String nome, moradorS, empregado, veiculo, animal;

    public static void dadosMoradorP(List<MoradorDTO> dto) {

        id = dto.get(1).getIdMoradorP();
        nome = dto.get(1).getNome();

    }
    public static void dadosMoradorS(MoradorDTO dto) {



    }
    public static void dadosEmpregado(MoradorDTO dto) {

    }
    public static void dadosVeiculo(MoradorDTO dto) {

    }
    public static void dadosAnimal(MoradorDTO dto) {

    }

    public void initialize(URL arg0, ResourceBundle arg1) {
        // TODO Auto-generated method stub
        listarConsultas();
    }

    public void listarConsultas() {
		 List<MoradorDTO> moradoresP = boMP.listar();
//	        consultasMP = (ObservableList<ConsultasDTO>) FXCollections.observableArrayList(moradoresP);
	        columnNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
	        columnId.setCellValueFactory(new PropertyValueFactory<>("id"));
	        columMoradorS.setCellValueFactory(new PropertyValueFactory<>("moradorS"));

	        tabelaConsultas.setItems(consultasMP);
    }

    @FXML
    void cancelar(ActionEvent event) {

    }

    @FXML
    void excluir(ActionEvent event) {

    }

    @FXML
    void pesquisar(ActionEvent event) {

    }

    @FXML
    void telaMain(ActionEvent event) {
        CondominioAcess.telaRegistroMoradorPrincipal();
    }
}
