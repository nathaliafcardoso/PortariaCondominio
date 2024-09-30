package com.nathaliaCardoso.portaria_condominio.model.services;

import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorSecundarioDTO;
import com.nathaliaCardoso.portaria_condominio.model.dao.BaseInterfaceDAO;
import com.nathaliaCardoso.portaria_condominio.model.dao.MoradoresSecundariosDAO;
import com.nathaliaCardoso.portaria_condominio.model.entity.MoradoresSecundarios;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MoradoresSecundariosService {

    BaseInterfaceDAO<MoradoresSecundarios> dao = new MoradoresSecundariosDAO();

    public int cadastrar(MoradorSecundarioDTO msDTO) {

        MoradoresSecundarios ms = MoradoresSecundarios.converter(msDTO);

        ResultSet rs = dao.encontrar(ms);
        try {
            if (rs == null || !(rs.next())) {
                int id = dao.criar(ms);
                System.out.println(id);
                if (id >= 0)
                    return id;
                else return 0;
            } else return 0;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return 0;
        }

    }

    public boolean editar(MoradorSecundarioDTO mpDTO) {
        MoradoresSecundarios mp = MoradoresSecundarios.converter(mpDTO);

        ResultSet rs = dao.encontrar(mp);
        dao.atualizar(mp);
        try {
            if (rs != null || (rs.next())) {
                if (dao.atualizar(mp) == true)
                    return true;
                else return false;
            } else return false;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return false;
        }
    }

    public boolean apagar(MoradorSecundarioDTO mpDTO) {
        MoradoresSecundarios mp = MoradoresSecundarios.converter(mpDTO);

        ResultSet rs = dao.encontrar(mp);
        try {
            if (rs != null || (rs.next())) {
                if (dao.excluir(mp) == true)
                    return true;
                else return false;
            } else return false;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return false;
        }
    }

    public List<MoradorSecundarioDTO> listar() {
        List<MoradorSecundarioDTO> moradoresPrincipais = new ArrayList<MoradorSecundarioDTO>();
        ResultSet rs = dao.listar();

        try {

            while (rs.next()) {
                MoradorSecundarioDTO mpDTO = new MoradorSecundarioDTO();
                mpDTO.setId(rs.getInt("id"));
                mpDTO.setNome(rs.getString("nome"));
                mpDTO.setCasa(rs.getInt("casa"));
                mpDTO.setDataNasc(rs.getString("nascimento"));
                mpDTO.setIdMoradorP(rs.getInt("id_MoradorP"));
                mpDTO.setParentesco(rs.getString("parentesco"));

                moradoresPrincipais.add(mpDTO);
            }
            return moradoresPrincipais;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return null;
        }
    }
}