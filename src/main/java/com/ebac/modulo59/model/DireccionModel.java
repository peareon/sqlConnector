package com.ebac.modulo59.model;

import com.ebac.modulo59.dto.Direccion;
import com.ebac.modulo59.dto.Telefono;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DireccionModel implements OperacionesCRUD<Direccion> {

    private final Connection connection;

    public DireccionModel(Connection connection){
        this.connection = connection;
    }

    @Override
    public Direccion save(Direccion direccion) throws SQLException {
        String sql = "INSERT INTO direcciones(idUsuario, calle, numero, estado) values (?, ?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, direccion.getIdUsuario());
        statement.setString(2, direccion.getCalle());
        statement.setInt(3, direccion.getNumero());
        statement.setString(4, direccion.getEstado());

        int elementosInsertados = statement.executeUpdate();
        if(elementosInsertados == 1){
            return direccion;
        }

        throw new SQLException("Error al ejecutar el insert");

    }

    @Override
    public Direccion updatedById(Direccion direccion) throws SQLException {
        String sql = "UPDATE direcciones SET calle = ?, numero = ?, estado = ?, idUsuario = ? where getIdDireccion = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(4, direccion.getIdUsuario());
        statement.setString(1, direccion.getCalle());
        statement.setInt(2, direccion.getNumero());
        statement.setString(3, direccion.getEstado());
        statement.setInt(5, direccion.getIdDireccion());

        int elementosInsertados = statement.executeUpdate();
        if(elementosInsertados == 1){
            return direccion;
        }

        throw new SQLException("Error al ejecutar el insert");

    }

    @Override
    public int deletedById(int idDireccion) throws SQLException {
        String sql = "Delete from direcciones where idDireccion = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, idDireccion);
        return statement.executeUpdate();

    }

    @Override
    public Direccion getById(int id) throws SQLException {

        String sql = "select * from direcciones where idDireccion = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();

        Direccion direccion = new Direccion();

        while(resultSet.next()){
            direccion.setIdDireccion(resultSet.getInt("idDireccion"));
            direccion.setNumero(resultSet.getInt("numero"));
            direccion.setCalle(resultSet.getString("calle"));
            direccion.setIdUsuario(resultSet.getInt("idUsuario"));
            direccion.setEstado(resultSet.getString("estado"));
        }

        return direccion;

    }
}
