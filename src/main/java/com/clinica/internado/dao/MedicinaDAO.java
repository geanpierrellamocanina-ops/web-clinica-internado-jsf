package com.clinica.internado.dao;

import com.clinica.internado.config.Conexion;
import com.clinica.internado.modelo.*;
import jakarta.enterprise.context.ApplicationScoped;
import java.sql.*;
import java.util.*;

@ApplicationScoped
public class MedicinaDAO {
    public ArrayList<Medicina> ListarMedicina() {
        String sql = """
            select codigoMedicina, nombre, laboratorio
            from Medicina
            where eliminado = 0
        """;
        ArrayList<Medicina> lista = new ArrayList<>();
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Medicina c = new Medicina();
                    c.setCodigoMedicina(rs.getInt(1));
                    c.setNombre(rs.getString(2));
                    c.setLabotario(rs.getString(3));
                    lista.add(c);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public Medicina BuscarPorId(int id) {
        String sql = """
            select codigoMedicina, nombre, laboratorio
            from Medicina
            where eliminado = 0 and codigoMedicina=?
        """;
        Medicina p = null;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Medicina();
                    p.setCodigoMedicina(rs.getInt(1));
                    p.setNombre(rs.getString(2));
                    p.setLabotario(rs.getString(3));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return p;
    }

    public int Guardar(Medicina p) {
        String sql = """
            insert into Medicina(laboratorio, nombre, eliminado)
            values (?, ?, 0)
        """;
        int res = 0;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getLabotario());
            ps.setString(2, p.getNombre());
            res = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }

    public int ValidarExistencia(int id, String nom) {
        String sql = """
            SELECT count(1)
            from Medicina
            where eliminado = 0 and (codigoMedicina != ? or ?=0) and nombre = ?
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

    public int Editar(Medicina p) {
        String sql = """
            UPDATE Medicina set nombre=? , laboratorio= ?
            where codigoMedicina = ? 
        """;
        int res = 0;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getLabotario());
            ps.setInt(3, p.getCodigoMedicina());
            res = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }

    public int Eliminar(int id) {
        String sql = """
            UPDATE Medicina set eliminado = 1
            where codigoMedicina = ?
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
