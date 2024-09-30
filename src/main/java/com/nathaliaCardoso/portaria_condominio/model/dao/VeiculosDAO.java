package com.nathaliaCardoso.portaria_condominio.model.dao;

import com.nathaliaCardoso.portaria_condominio.model.entity.Morador;
import com.nathaliaCardoso.portaria_condominio.model.entity.Veiculos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class VeiculosDAO extends ConexaoDAO implements BaseInterfaceDAO<Veiculos> {

    @Override
    public int criar(Veiculos v) {
        String sql = "INSERT INTO Veiculo (marca, modelo, cor, placa, id_moradorP, casa) VALUES (?,?,?,?,?,?)";

        try {
            PreparedStatement ps = getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, v.getMarca());
            ps.setString(2, v.getModelo());
            ps.setString(3, v.getCor());
            ps.setString(4, v.getPlaca());
            ps.setString(5, v.getId());
            ps.setInt(6, v.getCasa());
            ps.execute();

            ResultSet rs = ps.getGeneratedKeys();

            int id = 0;

            id = rs.getInt(1);

            return id;

        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();

            return 0;
        }
    }

    @Override
    public boolean atualizar(Veiculos v) {
        String sql = "UPDATE Veiculo SET marca=?, modelo=?, cor=?, placa=? WHERE id=?;";

        try {
            PreparedStatement ps = getConnection().prepareStatement(sql);
            ps.setString(1, v.getMarca());
            ps.setString(2, v.getModelo());
            ps.setString(3, v.getCor());
            ps.setString(4, v.getPlaca());
            ps.setString(5, v.getId());
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();

            return false;
        }
    }

    @Override
    public boolean excluir(Veiculos v) {
        String sql = "DELETE FROM Veiculo WHERE id=?;";

        try {
            PreparedStatement ps = getConnection().prepareStatement(sql);
            ps.setString(1, v.getId());

            return ps.execute();

        } catch (SQLException e) {
            e.printStackTrace();

            return false;
        }
    }

    @Override
    public ResultSet encontrar(Veiculos v) {
        String sql = "SELECT * FROM Veiculo WHERE id=? ;";

        try {
            PreparedStatement ps = getConnection().prepareStatement(sql);
            ps.setString(1, v.getId());

            ResultSet rs = ps.executeQuery();
            return rs;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return null;
        }
    }

    @Override
    public ResultSet listar() {
        String sql = "SELECT * FROM Veiculo;";
        try {
            PreparedStatement pst = getConnection().prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            return rs;

        } catch (SQLException ex) {
            ex.printStackTrace();

            return null;
        }
    }

    @Override
    public ResultSet listarDados(Morador mp) {
        // TODO Auto-generated method stub
        return null;
    }
}
