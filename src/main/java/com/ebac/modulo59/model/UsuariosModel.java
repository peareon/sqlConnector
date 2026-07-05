package com.ebac.modulo59.model;

import com.ebac.modulo59.dto.Usuario;
import com.mysql.cj.protocol.Resultset;

import javax.swing.text.html.Option;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuariosModel implements OperacionesCRUD<Usuario> {

    private final Connection connection;

    public UsuariosModel(Connection connection){
        this.connection = connection;
    }

    @Override
    public Usuario save(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuarios(nombre, edad) values (? , ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, usuario.getNombre());
        statement.setInt(2, usuario.getEdad());

        int elementosInsertados = statement.executeUpdate();
        if(elementosInsertados == 1){
            return usuario;
        }

        throw new SQLException("Algo salió mal al ejecutar el insert");

    }
    @Override
    public Usuario updatedById(Usuario usuario) throws SQLException{

        String sql = "UPDATE usuarios set nombre = ?, edad = ? where idUsuario = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, usuario.getNombre());
        statement.setInt(2, usuario.getEdad());
        statement.setInt(3, usuario.getIdUsuario());

        int elementosInsertados = statement.executeUpdate();
        if(elementosInsertados == 1){
            return usuario;
        }

        throw new SQLException("Algo salió mal al ejecutar el insert");

    }
    @Override
    public int deletedById(int id) throws SQLException {

        String sql = "DELETE from usuarios where idUsuario = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);

        return statement.executeUpdate();

    }
    @Override
    public Usuario getById(int id) throws SQLException {

        String sql = "SELECT * from usuarios where idUsuario = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultset = statement.executeQuery();
        Usuario usuario = new Usuario();
        while(resultset.next()){
            usuario.setIdUsuario(resultset.getInt("idUsuario"));
            usuario.setNombre(resultset.getString("nombre"));
            usuario.setEdad(resultset.getInt("edad"));
        }
        return usuario;

    }

}
