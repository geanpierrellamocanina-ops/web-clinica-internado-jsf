package com.clinica.internado.dao;

import com.clinica.internado.config.Conexion;
import com.clinica.internado.modelo.*;
import jakarta.enterprise.context.ApplicationScoped;
import java.sql.*;
import java.util.*;

@ApplicationScoped
public class CamaDAO {

    public ArrayList<Cama> ListarCamas() {
        String sql = """
            SELECT codigoCama,categoria, numeroCama, precioDia, estado
            from cama
        """;
        ArrayList<Cama> lista = new ArrayList<>();
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cama c = new Cama();
                    c.setCodigoCama(rs.getInt(1));
                    c.setCategoria(rs.getString(2));
                    c.setNumeroCama(rs.getString(3));
                    c.setPrecioDia(rs.getDouble(4));
                    c.setEstado(rs.getString(5));
                    lista.add(c);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public Cama BuscarPorId(int id) {
        String sql = """
            SELECT codigoCama, categoria, numeroCama, precioDia, estado
            from cama
            where codigoCama=?
        """;
        Cama c = null;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c = new Cama();
                    c.setCodigoCama(rs.getInt(1));
                    c.setCategoria(rs.getString(2));
                    c.setNumeroCama(rs.getString(3));
                    c.setPrecioDia(rs.getDouble(4));
                    c.setEstado(rs.getString(5));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return c;
    }
}
