package com.ebac.modulo59.model;

import com.ebac.modulo59.dto.Telefono;

import java.sql.*;

public class TelefonoModel implements OperacionesCRUD<Telefono>{


    private final Connection connection;

    public TelefonoModel(Connection connection){
        this.connection = connection;
    }

    @Override
    public Telefono save(Telefono telefono) throws SQLException {
        String sql = "INSERT INTO telefonos(idUsuario, numero, tipo) values (?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, telefono.getIdUsuario());
        statement.setString(2, telefono.getNumero());
        statement.setString(3, telefono.getTipo());

        int elementosInsertados = statement.executeUpdate();
        if(elementosInsertados == 1){
            return telefono;
        }

        throw new SQLException("Error al ejecutar el insert");

    }

    @Override
    public Telefono updatedById(Telefono telefono) throws SQLException {
        String sql = "UPDATE telefonos set idUsuario = ?, numero = ?, tipo = ? where idTelefono = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, telefono.getIdUsuario());
        statement.setString(2, telefono.getNumero());
        statement.setString(3, telefono.getTipo());
        statement.setInt(4, telefono.getIdTelefono());

        int elementosInsertados = statement.executeUpdate();
        if(elementosInsertados == 1){
            return telefono;
        }

        throw new SQLException("Error al ejecutar el insert");

    }

    @Override
    public int deletedById(int idTelefono) throws SQLException {
        String sql = "Delete from telefono where idTelefono = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, idTelefono);
        return statement.executeUpdate();

    }

    @Override
    public Telefono getById(int id) throws SQLException {
        String sql = "select * from telefonos where idTelefono = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();

        Telefono telefono = new Telefono();

        while(resultSet.next()){
            telefono.setIdTelefono(resultSet.getInt("idTelefono"));
            telefono.setNumero(resultSet.getString("numero"));
            telefono.setTipo(resultSet.getString("tipo"));
            telefono.setIdUsuario(resultSet.getInt("idUsuario"));
        }

        return telefono;
    }
}
