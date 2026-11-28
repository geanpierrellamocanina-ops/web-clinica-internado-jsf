package com.clinica.internado.dao;

import com.clinica.internado.config.Conexion;
import com.clinica.internado.modelo.*;
import jakarta.enterprise.context.ApplicationScoped;
import java.sql.*;
import java.util.*;


@ApplicationScoped
public class EspecialidadDAO {
    public ArrayList<Especialidad> ListarEspecialidad() {
        String sql = """
            SELECT codigoEspecialidad , nombre,precio
            from Especialidad
            where eliminado = 0 
            order by nombre
        """;
        ArrayList<Especialidad> lista = new ArrayList<>();

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Especialidad c = new Especialidad();
                    c.setCodigoEspecialidad(rs.getInt(1));
                    c.setNombre(rs.getString(2));
                    c.setPrecio(rs.getDouble(3));
                    lista.add(c);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public Especialidad BuscarPorId(int id) {
        String sql = """
            SELECT codigoEspecialidad , nombre,precio
            from Especialidad
            where eliminado = 0 and codigoEspecialidad = ?
        """;
        Especialidad p = null;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Especialidad();
                    p.setCodigoEspecialidad(rs.getInt(1));
                    p.setNombre(rs.getString(2));
                    p.setPrecio(rs.getDouble(3));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return p;
    }

    public int Guardar(Especialidad p) {
        String sql = """
            insert into Especialidad(nombre, precio, eliminado)
            values (?, ?, 0)
        """;
        int res = 0;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            res = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }

    public int ValidarExistencia(int id, String nom) {
        String sql = """
            SELECT count(1)
            from Especialidad
            where eliminado = 0 and (codigoEspecialidad != ? or ?=0) and nombre = ?
        """;
        int res = 0;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, id);
            ps.setString(3, nom);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    res = rs.getInt(1);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }

    public int Editar(Especialidad p) {
        String sql = """
            UPDATE Especialidad set nombre = ? , precio = ?
            where codigoEspecialidad = ?
        """;
        int res = 0;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getCodigoEspecialidad());
            res = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }

    public int Eliminar(int id) {
        String sql = """
            UPDATE Especialidad set eliminado = 1
            where codigoEspecialidad = ?
        """;
        int res = 0;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            res = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }
}
