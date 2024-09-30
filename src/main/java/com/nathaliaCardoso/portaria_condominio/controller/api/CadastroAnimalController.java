package com.nathaliaCardoso.portaria_condominio.controller.api;

import java.awt.*;
import java.awt.event.ActionEvent;

import com.nathaliaCardoso.portaria_condominio.controller.dto.AnimalDTO;
import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorDTO;
import com.nathaliaCardoso.portaria_condominio.model.services.AnimalService;
import com.nathaliaCardoso.portaria_condominio.viewer.CondominioAcess;
import javafx.fxml.FXML;

public class CadastroAnimalController {

    @FXML private TextField raca;
    @FXML private TextField nome;
    @FXML private TextField cor;
    @FXML private TextField especie;
    AnimalService service = new AnimalService();
    static int idMoradorP, casa;

    public static void cadastroMoradorS(MoradorDTO mpDTO) {
        CondominioAcess.telaCadastroAnimal();
        idMoradorP = mpDTO.getIdMoradorP();
        casa = mpDTO.getCasa();
    }

    @FXML
    void cadastrar(ActionEvent event) {
        AnimalDTO dto = new AnimalDTO();
        dto.setNome(nome.getText());
        dto.setCasa(casa);
        dto.setRaca(raca.getText());
        dto.setCor(cor.getText());
        dto.setIdMoradorP(idMoradorP);
        dto.setEspecie(especie.getText());
        int id = service.cadastrar(dto);
        dto.setId(id);
        CondominioAcess.telaRegistroAnimal();
    }

    @FXML
    public void telaRegistros() {
        CondominioAcess.telaRegistroMoradorPrincipal();
    }
}
