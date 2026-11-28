package com.clinica.internado.dao;

import com.clinica.internado.config.Conexion;
import com.clinica.internado.modelo.*;
import jakarta.enterprise.context.ApplicationScoped;
import java.sql.*;
import java.util.*;

@ApplicationScoped
public class MedicoDAO {
    public ArrayList<Medico> ListarMedicos() {
        String sql = """
            select e.codigoEspecialidad,
            IF(e.eliminado = 1 ,'' ,e.nombre),
            m.codigoMedico,
            nombres,
            apellidos,
            telefono,
            correo,
            fechaIngreso,
            e.precio
            from Medico m
            inner join Especialidad e
            on e.codigoEspecialidad = m.codigoEspecialidad
            where m.eliminado = 0
        """;
        ArrayList<Medico> lista = new ArrayList<>();
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Medico c = new Medico();
                    c.setCodigoEspecialidad(rs.getInt(1));
                    c.setNombre(rs.getString(2));
                    c.setCodigoMedico(rs.getInt(3));
                    c.setNombresMed(rs.getString(4));
                    c.setApellidosMed(rs.getString(5));
                    c.setTelefono(rs.getString(6));
                    c.setCorreo(rs.getString(7));
                    c.setFechaIngreso(rs.getString(8));
                    c.setPrecio(rs.getDouble(9));
                    lista.add(c);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public Medico BuscarPorId(int id) {
        String sql = """
            select e.codigoEspecialidad,
            IF(e.eliminado = 1 ,'' , e.nombre),
            m.codigoMedico,
            nombres,
            apellidos,
            telefono,
            correo,
            fechaIngreso,
            e.precio
            from Medico m
            inner join Especialidad e
            on e.codigoEspecialidad = m.codigoEspecialidad
            where m.eliminado = 0 and m.codigoMedico = ?
        """;
        Medico c = null;
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c = new Medico();
                    c.setCodigoEspecialidad(rs.getInt(1));
                    c.setNombre(rs.getString(2));
                    c.setCodigoMedico(rs.getInt(3));
                    c.setNombresMed(rs.getString(4));
                    c.setApellidosMed(rs.getString(5));
                    c.setTelefono(rs.getString(6));
                    c.setCorreo(rs.getString(7));
                    c.setFechaIngreso(rs.getString(8));
                    c.setPrecio(rs.getDouble(9));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return c;
    }

    public int Guardar(Medico p) {
        String sql = """
            insert into Medico(codigoEspecialidad, nombres, apellidos, telefono, correo, fechaIngreso, eliminado)
            values (?, ?, ?, ?, ?, now(), 0)
        """;
        int res = 0;
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, p.getCodigoEspecialidad());
            ps.setString(2, p.getNombresMed());
            ps.setString(3, p.getApellidosMed());
            ps.setString(4, p.getTelefono());
            ps.setString(5, p.getCorreo());
            res = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }

    public int ValidarExistencia(int id, String nom) {
        String sql = """
            SELECT count(1)
            from Medico
            where eliminado = 0 and (codigoMedico != ? or ?=0) and correo=?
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

    public int Editar(Medico p) {
        String sql = """
            update Medico
            set codigoEspecialidad=?,
            nombres=? ,
            apellidos=?,
            telefono=?,
            correo=?
            where codigoMedico=?
        """;
        int res = 0;
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, p.getCodigoEspecialidad());
            ps.setString(2, p.getNombresMed());
            ps.setString(3, p.getApellidosMed());
            ps.setString(4, p.getTelefono());
            ps.setString(5, p.getCorreo());
            ps.setInt(6, p.getCodigoMedico());
            res = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }

    public int Eliminar(int id) {
        String sql = """ 
            update Medico set eliminado = 1 
            where codigoMedico = ?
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
