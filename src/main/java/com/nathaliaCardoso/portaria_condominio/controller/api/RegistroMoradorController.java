package com.nathaliaCardoso.portaria_condominio.controller.api;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorDTO;
import com.nathaliaCardoso.portaria_condominio.model.services.MoradorService;
import com.nathaliaCardoso.portaria_condominio.utils.enums.Tipo;
import com.nathaliaCardoso.portaria_condominio.viewer.CondominioAcess;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;

public class RegistroMoradorController implements Initializable{

        @FXML private Pane confirmarExclusao;
        @FXML private TextField pesquisa;
        @FXML private TableView<MoradorDTO> tabelaMoradorPrincipal;
        @FXML private TableColumn<MoradorDTO, String> columnId;
        @FXML private TableColumn<MoradorDTO, String> columnApartamento;
        @FXML private TableColumn<MoradorDTO, String> columnBloco;
        @FXML private TableColumn<MoradorDTO, String> columnCategoria;
        @FXML private TableColumn<MoradorDTO, String> columnCpf;
        @FXML private TableColumn<MoradorDTO, String> columnEmail;
        @FXML private TableColumn<MoradorDTO, String> columnNasc;
        @FXML private TableColumn<MoradorDTO, String> columnNome;
        @FXML private TableColumn<MoradorDTO, String> columnRg;
        @FXML private TableColumn<MoradorDTO, String> columnTelCelular;
        @FXML private TableColumn<MoradorDTO, String> columnTelComercial;
        @FXML private TableColumn<MoradorDTO, String> columnTelResidencial;
        @FXML private TableColumn<MoradorDTO, String> columnZap;
        private ObservableList<MoradorDTO> listaMoradoresP;
        MoradorService service = new MoradorService();

        @Override
        public void initialize(URL arg0, ResourceBundle arg1) {
            // TODO Auto-generated method stub
            listarMoradoresPrincipais();
        }

        public void listarMoradoresPrincipais() {
            List<MoradorDTO> moradoresP = service.listar();
            listaMoradoresP = FXCollections.observableArrayList(moradoresP);
            columnNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
            columnCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));
            columnId.setCellValueFactory(new PropertyValueFactory<>("id"));
            columnApartamento.setCellValueFactory(new PropertyValueFactory<>("apartamento"));
            columnBloco.setCellValueFactory(new PropertyValueFactory<>("bloco"));
            columnCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
            columnEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
            columnNasc.setCellValueFactory(new PropertyValueFactory<>("dataNasc"));
            columnRg.setCellValueFactory(new PropertyValueFactory<>("rg"));
            columnTelCelular.setCellValueFactory(new PropertyValueFactory<>("telCelular"));
            columnTelComercial.setCellValueFactory(new PropertyValueFactory<>("telComercial"));
            columnTelResidencial.setCellValueFactory(new PropertyValueFactory<>("telResidencial"));
            columnZap.setCellValueFactory(new PropertyValueFactory<>("autorizarZap"));

            tabelaMoradorPrincipal.setItems(listaMoradoresP);
        }

        @FXML
        public void telaCadastrar() {
            CondominioAcess.telaCadastroMoradorPrincipal();
        }

        public void telaEditar() {
            MoradorDTO dto = new MoradorDTO();

            dto.setIdMoradorP(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getIdMoradorP());
            dto.setNome(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getNome());
            dto.setCpf(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCpf());
            dto.setRg(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getRg());
            dto.setCasa(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCasa());
            dto.setCategoria(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCategoria());
            dto.setEmail(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getEmail());
            dto.setDataNasc(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getDataNasc());
            dto.setTelCelular(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelCelular());
            dto.setTelResidencial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelResidencial());
            dto.setTelComercial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelComercial());
            dto.setAutorizacaoWhatsApp(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().isAutorizacaoWhatsApp());

            EditarMoradorPrincipalController.telaEditar(dto);
        }

        public void confirmarExclusao() {
            confirmarExclusao.setVisible(true);
        }

        public void excluir() {

            MoradorDTO dto = new MoradorDTO();

            dto.setIdMoradorP(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getIdMoradorP());
            dto.setNome(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getNome());
            dto.setCpf(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCpf());
            dto.setRg(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getRg());
            dto.setCasa(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCasa());
            dto.setCategoria(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCategoria());
            dto.setEmail(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getEmail());
            dto.setDataNasc(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getDataNasc());
            dto.setTelCelular(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelCelular());
            dto.setTelResidencial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelResidencial());
            dto.setTelComercial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelComercial());
                dto.setAutorizacaoWhatsApp(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().isAutorizacaoWhatsApp());

           service.apagar(dto);

            confirmarExclusao.setVisible(false);
            listarMoradoresPrincipais();
        }

        public void cancelar() {
            confirmarExclusao.setVisible(false);
        }

        public void pesquisar() {
    	/*MoradorPrincipalDTO dto = new MoradorPrincipalDTO();

    	dto.setCpf(pesquisa.getText());
    	dto.setNome(pesquisa.getText());
    	dto.setApartamento(Integer.parseInt(pesquisa.getText()));
    	dto.setBloco(pesquisa.getText());

    	List<MoradorPrincipalDTO> mp = bo.listarDados(dto);

    	ConsultasController.dadosMoradorP(mp); 	 */

            MoradorDTO dto = new MoradorDTO();

            dto.setCpf(pesquisa.getText());
            dto.setNome(pesquisa.getText());
            dto.setCasa(Integer.parseInt(pesquisa.getText()));
            dto.setCategoria(Tipo.PROPRIETARIO);

            if(dto.getCpf().equals("") || dto.getCpf().equals(" ")) {
                List<MoradorDTO> todos = service.listar();
                listaMoradoresP = FXCollections.observableArrayList(todos);
            }
            else {
                List<MoradorDTO> moradores = service.listarDados(dto);
                listaMoradoresP = FXCollections.observableArrayList(moradores);
            }
            columnNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
            columnCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));
            columnId.setCellValueFactory(new PropertyValueFactory<>("id"));
            columnApartamento.setCellValueFactory(new PropertyValueFactory<>("apartamento"));
            columnBloco.setCellValueFactory(new PropertyValueFactory<>("bloco"));
            columnCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
            columnEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
            columnNasc.setCellValueFactory(new PropertyValueFactory<>("dataNasc"));
            columnRg.setCellValueFactory(new PropertyValueFactory<>("rg"));
            columnTelCelular.setCellValueFactory(new PropertyValueFactory<>("telCelular"));
            columnTelComercial.setCellValueFactory(new PropertyValueFactory<>("telComercial"));
            columnTelResidencial.setCellValueFactory(new PropertyValueFactory<>("telResidencial"));
            columnZap.setCellValueFactory(new PropertyValueFactory<>("autorizarZap"));
            tabelaMoradorPrincipal.setItems(listaMoradoresP);

        }

        public void cadastroMoradorS() {

            MoradorDTO dto = new MoradorDTO();

            dto.setIdMoradorP(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getIdMoradorP());
            dto.setNome(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getNome());
            dto.setCpf(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCpf());
            dto.setRg(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getRg());
            dto.setCasa(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCasa());
            dto.setCategoria(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCategoria());
            dto.setEmail(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getEmail());
            dto.setDataNasc(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getDataNasc());
            dto.setTelCelular(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelCelular());
            dto.setTelResidencial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelResidencial());
            dto.setTelComercial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelComercial());
            dto.setAutorizacaoWhatsApp(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().isAutorizacaoWhatsApp());

            CadastroMoradorSecundarioController.cadastroMoradorS(dto);

        }

        public void cadastroEmpregado() {
            MoradorDTO dto = new MoradorDTO();

            dto.setIdMoradorP(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getIdMoradorP());
            dto.setNome(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getNome());
            dto.setCpf(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCpf());
            dto.setRg(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getRg());
            dto.setCasa(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCasa());
            dto.setCategoria(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCategoria());
            dto.setEmail(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getEmail());
            dto.setDataNasc(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getDataNasc());
            dto.setTelCelular(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelCelular());
            dto.setTelResidencial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelResidencial());
            dto.setTelComercial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelComercial());
                dto.setAutorizacaoWhatsApp(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().isAutorizacaoWhatsApp());

           CadastroEmpregadoController.cadastroEmpregado(dto);
        }

        public void cadastroAnimal() {
            MoradorDTO dto = new MoradorDTO();

            dto.setIdMoradorP(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getIdMoradorP());
            dto.setNome(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getNome());
            dto.setCpf(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCpf());
            dto.setRg(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getRg());
            dto.setCasa(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCasa());
            dto.setCategoria(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCategoria());
            dto.setEmail(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getEmail());
            dto.setDataNasc(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getDataNasc());
            dto.setTelCelular(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelCelular());
            dto.setTelResidencial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelResidencial());
            dto.setTelComercial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelComercial());
            dto.setAutorizacaoWhatsApp(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().isAutorizacaoWhatsApp());

            CadastroAnimalController.cadastroMoradorS(dto);
        }

        public void cadastroVeiculo() {
            MoradorDTO dto = new MoradorDTO();

            dto.setIdMoradorP(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getIdMoradorP());
            dto.setNome(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getNome());
            dto.setCpf(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCpf());
            dto.setRg(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getRg());
            dto.setCasa(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCasa());
            dto.setCategoria(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getCategoria());
            dto.setEmail(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getEmail());
            dto.setDataNasc(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getDataNasc());
            dto.setTelCelular(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelCelular());
            dto.setTelResidencial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelResidencial());
            dto.setTelComercial(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().getTelComercial());
            dto.setAutorizacaoWhatsApp(tabelaMoradorPrincipal.getSelectionModel().getSelectedItem().isAutorizacaoWhatsApp());

            CadastroVeiculoController.cadastroVeiculoS(dto);
        }

        public void moradores() {
            CondominioAcess.telaRegistroMoradorSecundario();
        }

        public void empregados() {
            CondominioAcess.telaRegistroEmpregado();
        }

        public void animais() {
            CondominioAcess.telaRegistroAnimal();
        }

        public void veiculos() {
            CondominioAcess.telaRegistroVeiculo();
        }
}
