package com.nathaliaCardoso.portaria_condominio.model.services;

import com.nathaliaCardoso.portaria_condominio.controller.dto.MoradorDTO;
import com.nathaliaCardoso.portaria_condominio.model.dao.BaseInterfaceDAO;
import com.nathaliaCardoso.portaria_condominio.model.dao.MoradorDAO;
import com.nathaliaCardoso.portaria_condominio.model.entity.Morador;
import com.nathaliaCardoso.portaria_condominio.utils.enums.Tipo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MoradorService {

    BaseInterfaceDAO<Morador> dao = new MoradorDAO();

    public int cadastrar(MoradorDTO mpDTO) {

        Morador mp = Morador.converter(mpDTO);

        ResultSet rs = dao.encontrar(mp);
        try {
            if (rs == null || !(rs.next())) {
                int id = dao.criar(mp);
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

    public boolean editar(MoradorDTO mpDTO) {
        Morador mp = Morador.converter(mpDTO);

        ResultSet rs = dao.encontrar(mp);
        dao.atualizar(mp);
        try {
            if (rs != null || (rs.next())) {
                return dao.atualizar(mp);
            } else return false;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return false;
        }
    }

    public boolean apagar(MoradorDTO mpDTO) {
        Morador mp = Morador.converter(mpDTO);

        ResultSet rs = dao.encontrar(mp);
        try {
            if (rs != null || (rs.next())) {
                return dao.excluir(mp);
            } else return false;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return false;
        }
    }

    public List<MoradorDTO> listar() {

        List<MoradorDTO> moradoresPrincipais = new ArrayList<MoradorDTO>();
        ResultSet rs = dao.listar();

        try {

            while (rs.next()) {
                MoradorDTO moradorDTO = new MoradorDTO();
                moradorDTO.setIdMoradorP(rs.getInt("id"));
                moradorDTO.setNome(rs.getString("nome"));
                moradorDTO.setCpf(rs.getString("cpf"));
                moradorDTO.setCasa(rs.getInt("casa"));
                moradorDTO.setCategoria(Tipo.valueOf(rs.getString("categoria")));
                moradorDTO.setRg(rs.getString("rg"));
                moradorDTO.setDataNasc(rs.getString("nascimento"));
                moradorDTO.setEmail(rs.getString("email"));
                moradorDTO.setTelResidencial(rs.getString("telefoneResidencial"));
                moradorDTO.setTelComercial(rs.getString("telefoneComercial"));
                moradorDTO.setTelCelular(rs.getString("celular"));
                moradorDTO.setAutorizacaoWhatsApp(rs.getBoolean("podeZap"));

                moradoresPrincipais.add(moradorDTO);
            }
            return moradoresPrincipais;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return null;
        }
    }

    public List<MoradorDTO> listarDados(MoradorDTO dto) {

        List<MoradorDTO> moradoresPrincipais = new ArrayList<MoradorDTO>();
        Morador mp = Morador.converter(dto);
        ResultSet rs = dao.listarDados(mp);

        try {

            while (rs.next()) {
                MoradorDTO moradorDTO = new MoradorDTO();    // MUDAR AS COLUNAS DE ACORDO COM O SQL
                moradorDTO.setIdMoradorP(rs.getInt("id"));
                moradorDTO.setNome(rs.getString("nome"));
                moradorDTO.setCpf(rs.getString("cpf"));
                moradorDTO.setCasa(rs.getInt("apartamento"));
                moradorDTO.setCategoria(Tipo.valueOf(rs.getString("categoria")));
                moradorDTO.setRg(rs.getString("rg"));
                moradorDTO.setDataNasc(rs.getString("nascimento"));
                moradorDTO.setEmail(rs.getString("email"));
                moradorDTO.setTelResidencial(rs.getString("telefoneResidencial"));
                moradorDTO.setTelComercial(rs.getString("telefoneComercial"));
                moradorDTO.setTelCelular(rs.getString("celular"));
                moradorDTO.setAutorizacaoWhatsApp(rs.getBoolean("podeZap"));

                moradoresPrincipais.add(moradorDTO);
            }
            return moradoresPrincipais;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return null;
        }
    }
}
