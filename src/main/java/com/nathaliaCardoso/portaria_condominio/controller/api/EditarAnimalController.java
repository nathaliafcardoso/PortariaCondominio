package com.nathaliaCardoso.portaria_condominio.controller.api;

import com.nathaliaCardoso.portaria_condominio.controller.dto.AnimalDTO;
import com.nathaliaCardoso.portaria_condominio.model.services.AnimalService;
import com.nathaliaCardoso.portaria_condominio.viewer.CondominioAcess;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class EditarAnimalController {

    @FXML
    private TextField cor;

    @FXML
    private TextField especie;

    @FXML
    private TextField nome;

    @FXML
    private TextField raca;
    static int id;
    AnimalService service = new AnimalService();


    public static void telaEditar(AnimalDTO aDTO) {
        CondominioAcess.telaEdicaoAnimal();
        id = aDTO.getId();
    }

    @FXML
    void editar(ActionEvent event) {
        AnimalDTO dto = new AnimalDTO();
        dto.setNome(nome.getText());
        dto.setRaca(raca.getText());
        dto.setCor(cor.getText());
        dto.setEspecie(especie.getText());
        dto.setId(id);
        service.editar(dto);
        telaRegistros();
    }

    @FXML
    void telaRegistros() {
        CondominioAcess.telaRegistroAnimal();
    }
}
