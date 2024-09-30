package com.nathaliaCardoso.portaria_condominio.model.services;

import com.nathaliaCardoso.portaria_condominio.controller.dto.VeiculosDTO;
import com.nathaliaCardoso.portaria_condominio.model.dao.BaseInterfaceDAO;
import com.nathaliaCardoso.portaria_condominio.model.dao.VeiculosDAO;
import com.nathaliaCardoso.portaria_condominio.model.entity.Veiculos;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VeiculosService {

    BaseInterfaceDAO<Veiculos> dao = new VeiculosDAO();

    public int cadastrar(VeiculosDTO vDTO) {

        Veiculos v = Veiculos.converter(vDTO);

        ResultSet rs = dao.encontrar(v);
        try {
            if(rs==null || !(rs.next())) {
                int id = dao.criar(v);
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
    public boolean editar(VeiculosDTO vDTO) {
        Veiculos v = Veiculos.converter(vDTO);

        ResultSet rs = dao.encontrar(v);
        dao.atualizar(v);
        try {
            if(rs!=null || (rs.next())) {
                if(dao.atualizar(v) == true)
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

    public boolean apagar(VeiculosDTO vDTO) {
        Veiculos v = Veiculos.converter(vDTO);

        ResultSet rs = dao.encontrar(v);
        try {
            if(rs!=null || (rs.next())) {
                if(dao.excluir(v) == true)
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

    public List<VeiculosDTO> listar() {
        List<VeiculosDTO> veiculo = new ArrayList<VeiculosDTO>();
        ResultSet rs = dao.listar();

        try {

            while(rs.next()) {
                VeiculosDTO veiculosDTO = new VeiculosDTO();
                veiculosDTO.setId(rs.getString("id"));
                veiculosDTO.setMarca(rs.getString("marca"));
                veiculosDTO.setModelo(rs.getString("modelo"));
                veiculosDTO.setCor(rs.getString("cor"));
                veiculosDTO.setPlaca(rs.getString("placa"));
                veiculosDTO.setIdMoradorP(rs.getInt("Id_MoradorP"));
                veiculosDTO.setCasa(rs.getInt("casa"));

                veiculo.add(veiculosDTO);
            }
            return veiculo;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return null;
        }
    }
}
