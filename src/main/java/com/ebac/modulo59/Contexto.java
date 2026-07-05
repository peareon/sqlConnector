package com.ebac.modulo59;

import com.ebac.modulo59.dto.Direccion;
import com.ebac.modulo59.dto.Telefono;
import com.ebac.modulo59.dto.Usuario;
import com.ebac.modulo59.model.DireccionModel;
import com.ebac.modulo59.model.TelefonoModel;
import com.ebac.modulo59.model.UsuariosModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Contexto {

    static Connection connection;

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/modulo59";
        String user = "root";
        String password = "root";

        MysqlConnection mysqlConnection = new MysqlConnection();
        Connection connection = mysqlConnection.getConnection(url, user, password);

        operacionConUsuarios();

        // Select
        //String sql = "select * from usuarios";
        //Statement statement = connection.createStatement();
        //ResultSet resultSet = statement.executeQuery(sql);

        //while (resultSet.next()) {
        //    System.out.println("id de usuario: " + resultSet.getInt("idUsuario"));
        //    System.out.println("nombre de usuario: " + resultSet.getString("nombre"));
        //    System.out.println("edad del usuario: " + resultSet.getInt("edad"));
        //    System.out.println("-------------------------------------------------------------");
        //}
    }
    public static void operacionConUsuarios() throws SQLException{
        System.out.println("Operacion con usuarios");
        Usuario usuarioMaria = new Usuario();
        usuarioMaria.setEdad(30);
        usuarioMaria.setNombre("Maria");
        usuarioMaria.setIdUsuario(1);

        UsuariosModel usuariosModel = new UsuariosModel(connection);
        Usuario maria = usuariosModel.save(usuarioMaria);
    }

    public static void operacionConTelefonos() throws SQLException{
        System.out.println("Operacion con telefonos");
        Telefono telefonoMaria = new Telefono();
        telefonoMaria.setIdUsuario(1);
        telefonoMaria.setNumero("552886299");
        telefonoMaria.setTipo("celular");
        telefonoMaria.setIdTelefono(1);

        TelefonoModel telefonoModel = new TelefonoModel(connection);
        Telefono telMaria = telefonoModel.save(telefonoMaria);
    }


    public static void operacionConDirecciones() throws SQLException{
        System.out.println("Operacion con direcciones");
        Direccion direccionMaria = new Direccion();
        direccionMaria.setIdUsuario(1);
        direccionMaria.setCalle("Córdoba");
        direccionMaria.setNumero(205);
        direccionMaria.setEstado("CDMX");
        direccionMaria.setIdDireccion(1);

        DireccionModel direccionModel = new DireccionModel(connection);
        Direccion saveDirMaria = direccionModel.save(direccionMaria);
        System.out.println(saveDirMaria);

        direccionMaria.setEstado("Roma Norte");
        Direccion updateDirMaria = direccionModel.updatedById(direccionMaria);
        System.out.println(updateDirMaria);


        Direccion dirMaria = direccionModel.getById(1);
        System.out.println(dirMaria);

        int direccionesEliminadas = direccionModel.deletedById(1);
        System.out.println(direccionesEliminadas);
    }
}
