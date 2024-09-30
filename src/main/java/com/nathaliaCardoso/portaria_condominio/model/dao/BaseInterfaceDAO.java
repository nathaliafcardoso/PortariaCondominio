package com.nathaliaCardoso.portaria_condominio.model.dao;

import com.nathaliaCardoso.portaria_condominio.model.entity.Morador;

import java.sql.ResultSet;

public interface BaseInterfaceDAO<entity> {

    public int criar(entity e);
    public boolean atualizar(entity e);
    public boolean excluir(entity e);
    public ResultSet encontrar(entity e);
    public ResultSet listar();
    public ResultSet listarDados(Morador mp);
}
