package com.nathaliaCardoso.portaria_condominio.model.services;

import com.nathaliaCardoso.portaria_condominio.controller.dto.EmpregadosDTO;
import com.nathaliaCardoso.portaria_condominio.model.dao.BaseInterfaceDAO;
import com.nathaliaCardoso.portaria_condominio.model.dao.EmpregadosDAO;
import com.nathaliaCardoso.portaria_condominio.model.entity.Empregados;
import com.nathaliaCardoso.portaria_condominio.utils.enums.Turno;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpregadoService {

    BaseInterfaceDAO<Empregados> dao = new EmpregadosDAO();

    public int cadastrar(EmpregadosDTO msDTO) {

        Empregados ms = Empregados.converter(msDTO);

        ResultSet rs = dao.encontrar(ms);
        try {
            if(rs==null || !(rs.next())) {
                int id = dao.criar(ms);
                System.out.println(id);
                if(id >= 0)
                    return id;
                else return 0;
            }
            else return 0;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return 0;
        }

    }

    public boolean editar(EmpregadosDTO mpDTO) {
        Empregados mp = Empregados.converter(mpDTO);

        ResultSet rs = dao.encontrar(mp);
        dao.atualizar(mp);
        try {
            if(rs!=null || (rs.next())) {
                if(dao.atualizar(mp) == true)
                    return true;
                else return false;
            }
            else return false;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return false;
        }
    }

    public boolean apagar(EmpregadosDTO mpDTO) {
        Empregados mp = Empregados.converter(mpDTO);

        ResultSet rs = dao.encontrar(mp);
        try {
            if(rs!=null || (rs.next())) {
                if(dao.excluir(mp) == true)
                    return true;
                else return false;
            }
            else return false;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return false;
        }
    }

    public List<EmpregadosDTO> listar() {
        List<EmpregadosDTO> moradoresPrincipais = new ArrayList<EmpregadosDTO>();
        ResultSet rs = dao.listar();

        try {

            while(rs.next()) {
                EmpregadosDTO empregadosDTO = new EmpregadosDTO();
                empregadosDTO.setId(rs.getInt("id"));
                empregadosDTO.setNome(rs.getString("nome"));
                empregadosDTO.setCargo(rs.getString("cargo"));
                empregadosDTO.setTurno(Turno.valueOf(rs.getString("turno")));
                empregadosDTO.setRg(rs.getString("rg"));

                moradoresPrincipais.add(empregadosDTO);
            }
            return moradoresPrincipais;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return null;
        }
    }
}
