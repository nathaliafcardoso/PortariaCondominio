package com.nathaliaCardoso.portaria_condominio.controller.dto;

import com.nathaliaCardoso.portaria_condominio.utils.enums.Tipo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MoradorDTO {

    //private x foto; ?

    private int idMoradorP = Integer.parseInt(getCasa() + getCpf());
    private int casa;
    private Tipo categoria;
    private String nome;
    private String cpf;
    private String rg;
    private String dataNasc;
    private String email;
    private String telResidencial;
    private String telComercial;
    private String telCelular;
    private boolean autorizacaoWhatsApp;

    public MoradorDTO(int casa, Tipo categoria, String nome, String cpf,
                      String rg, String dataNasc, String email,
                      String telCelular, boolean autorizarZap) {
        setCpf(cpf);
        setNome(nome);
        setCasa(casa);
        setCategoria(categoria);
        setRg(rg);
        setDataNasc(dataNasc);
        setEmail(email);
        setTelResidencial("Não possui");
        setTelComercial("Não possui");
        setTelCelular(telCelular);
        setAutorizacaoWhatsApp(autorizarZap);

    }

    public MoradorDTO(int casa,Tipo categoria, String nome, String cpf,
                      String rg, String dataNasc, String email,
                      String telCelular) {
        setCpf(cpf);
        setNome(nome);
        setCasa(casa);
        setCategoria(categoria);
        setRg(rg);
        setDataNasc(dataNasc);
        setEmail(email);
        setTelResidencial("Não possui");
        setTelComercial("Não possui");
        setTelCelular(telCelular);
        setAutorizacaoWhatsApp(false);
    }

    public MoradorDTO(int casa, Tipo categoria, String nome, String cpf,
                      String rg, String email,
                      String telCelular) {
        setCpf(cpf);
        setNome(nome);
        setCasa(casa);
        setCategoria(categoria);
        setRg(rg);
        setDataNasc("Prefere não informar");
        setEmail(email);
        setTelResidencial("Não possui");
        setTelComercial("Não possui");
        setTelCelular(telCelular);
        setAutorizacaoWhatsApp(false);
    }

    public void setCasa(int casa) {
        if(casa <= 0) {
            System.out.println("Casa "+ casa +" não existe.");
        } else this.casa = casa;
    }


    public void setCategoria(Tipo categoria) {
        if(!(categoria.equals(Tipo.PROPRIETARIO) || categoria.equals(Tipo.LOCATARIO))) {
            System.out.println("Categoria "+ categoria +" não existe.");
        } else this.categoria = categoria;
    }


    public void setNome(String nome) {
        if(nome == null || nome.equals(" ") || nome.equals("0")) {
            System.out.println("Nome "+ nome +" não é válido.");
        } else this.nome = nome;
    }

     public void setCpf(String cpf) {
        if(cpf == null || cpf.equals(" ") || cpf.equals("0")) {
            System.out.println("CPF "+ cpf +" não é válido.");
        } else this.cpf = cpf;
    }


    public void setRg(String rg) {
        if(rg == null || rg.equals(" ") || rg.equals("0")) {
            System.out.println("RG "+ rg +" não é válido.");
        } else this.rg = rg;
    }

    public void setDataNasc(String dataNasc) {
        if(dataNasc == null || dataNasc.equals(" ") || dataNasc.equals("0")) {
            System.out.println("Data de Nascimento "+ dataNasc +" não é válida.");
        } else this.dataNasc = dataNasc;
    }


    public void setEmail(String email) {
        if(email == null || email.equals(" ") || email.equals("0")) {
            System.out.println("E-mail "+ email +" não é válido.");
        } else this.email = email;
    }


    public void setTelResidencial(String telResidencial) {
        if(telResidencial == null || telResidencial.equals(" ") || telResidencial.equals("0")) {
            System.out.println("Telefone Residencial "+ telResidencial +" não é válido.");
        } else this.telResidencial = telResidencial;
    }

    public void setTelComercial(String telComercial) {
        if(telComercial == null || telComercial.equals(" ") || telComercial.equals("0")) {
            System.out.println("Telefone Comercial "+ telComercial +" não é válido.");
        } else this.telComercial = telComercial;
    }

    public void setTelCelular(String telCelular) {
        if(telCelular == null || telCelular.equals(" ") || telCelular.equals("0")) {
            System.out.println("Telefone Celular "+ telCelular +" não é válido.");
        } else this.telCelular = telCelular;
    }
}
