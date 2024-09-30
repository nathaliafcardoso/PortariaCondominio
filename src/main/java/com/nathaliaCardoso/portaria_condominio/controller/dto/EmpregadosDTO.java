package com.nathaliaCardoso.portaria_condominio.controller.dto;

import com.nathaliaCardoso.portaria_condominio.utils.enums.Turno;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpregadosDTO {

    private int id;
    private String nome;
    private String cargo;
    private String rg;
    private Turno turno;


    public void setNome(String nome) {
        if(nome == null || nome.equals(" ") || nome.equals("0")) {
            System.out.println("Nome "+ nome +" não é válido.");
        } else this.nome = nome;
    }


    public void setCargo(String cargo) {
        if(cargo == null || cargo.equals(" ") || cargo.equals("0")) {
            System.out.println("Cargo "+ cargo +" não é válido.");
        } else this.cargo = cargo;
    }

    public void setRg(String rg) {
        if(rg == null || rg.equals(" ") || rg.equals("0")) {
            System.out.println("RG "+ rg +" não é válido.");
        } else this.rg = rg;
    }

    public void setTurno(Turno turno) {
        if(turno == null)  {
            System.out.println("Turno "+ turno +" não é válido.");
        } else this.turno = turno;
    }
}
