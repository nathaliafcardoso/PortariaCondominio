package com.nathaliaCardoso.portaria_condominio.model.dao;

import com.nathaliaCardoso.portaria_condominio.model.entity.Morador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MoradorDAO  extends ConexaoDAO implements BaseInterfaceDAO<Morador>{

    @Override
    public int criar(Morador mp) {

        String sql = "INSERT INTO Morador_Principal (nome, cpf, casa, categoria, rg, nascimento, email,"+
                " telefoneResidencial, telefoneComercial, celular, podeZap) VALUES (?,?,?,?,?,?,?,?,?,?,?)";

        try {

            PreparedStatement ps = getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, mp.getNome());
            ps.setString(2, mp.getCpf());
            ps.setInt(3, mp.getCasa());
            ps.setString(5, mp.getCategoria().toString());
            ps.setString(6, mp.getRg());
            ps.setString(7, mp.getDataNasc());
            ps.setString(8, mp.getEmail());
            ps.setString(9, mp.getTelResidencial());
            ps.setString(10, mp.getTelComercial());
            ps.setString(11, mp.getTelCelular());
            ps.setBoolean(12, mp.isAutorizacaoWhatsApp());
            ps.execute();

            ResultSet rs = ps.getGeneratedKeys();

            int id = 0;
            if(rs.next()) {
                id = rs.getInt(1);
            }

            return id;
        }
        catch (SQLException e) {
            e.printStackTrace();

            return 0;

        }
    }

    @Override
    public boolean atualizar(Morador mp) {
        String sql = "UPDATE Morador_Principal SET nome=?, cpf=?, casa=?, categoria=?, rg=?, nascimento=?,"+
                " email=?, telefoneResidencial=?, telefoneComercial=?, celular=?, podeZap=? WHERE id=?";

        try {
            PreparedStatement ps = getConnection().prepareStatement(sql);
            ps.setString(1, mp.getNome());
            ps.setString(2, mp.getCpf());
            ps.setInt(3, mp.getCasa());
            ps.setString(5, mp.getCategoria().toString());
            ps.setString(6, mp.getRg());
            ps.setString(7, mp.getDataNasc());
            ps.setString(8, mp.getEmail());
            ps.setString(9, mp.getTelResidencial());
            ps.setString(10, mp.getTelComercial());
            ps.setString(11, mp.getTelCelular());
            ps.setBoolean(12, mp.isAutorizacaoWhatsApp());
            ps.setInt(13, mp.getIdMoradorP());
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();

            return false;

        }
    }

    @Override
    public boolean excluir(Morador mp) {
        String sql = "DELETE FROM Morador_Principal WHERE id=?;";

        try {
            PreparedStatement ps = getConnection().prepareStatement(sql);
            ps.setInt(1, mp.getIdMoradorP());

            return ps.execute();

        } catch (SQLException e) {
            e.printStackTrace();

            return false;

        }
    }

    public ResultSet listar() {
        String sql = "SELECT * FROM Morador_Principal;";
        try {
            PreparedStatement pst = getConnection().prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            return rs;

        } catch (SQLException ex) {
            ex.printStackTrace();

            return null;

        }
    }

    public ResultSet encontrar(Morador mp){
        String sql = "SELECT * FROM Morador_Principal WHERE id=?;";

        try {
            PreparedStatement ps = getConnection().prepareStatement(sql);
            ps.setInt(1, mp.getIdMoradorP());

            ResultSet rs = ps.executeQuery();
            return rs;
        } catch(SQLException ex) {
            ex.printStackTrace();
            return null;
        }
    }

    @Override
    public ResultSet listarDados(Morador mp) {
        String sql = "SELECT * FROM Morador_Principal WHERE cpf=? OR nome=? OR apartamento=?;";

        try {
            PreparedStatement ps = getConnection().prepareStatement(sql);
            ps.setString(1, mp.getCpf());
            ps.setString(2, mp.getNome());
            ps.setInt(3, mp.getCasa());

            ResultSet rs = ps.executeQuery();
            return rs;
        } catch(SQLException ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
