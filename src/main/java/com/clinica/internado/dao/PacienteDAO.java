package com.clinica.internado.dao;

import com.clinica.internado.config.Conexion;
import com.clinica.internado.modelo.*;
import com.clinica.internado.util.ConstantesApp;
import jakarta.enterprise.context.ApplicationScoped;
import java.sql.*;
import java.util.*;

@ApplicationScoped
public class PacienteDAO {
    public ArrayList<Paciente> ListarPacientes() {
        String sql = """
            SELECT codigoPaciente,
            nombres,
            apellidos,
            telefono,
            tipoDocumento,
            documentoIdentidad ,
            (select count(1)
            from consulta c
            where c.codigoPaciente = p.codigoPaciente and c.estadoConsulta = ? ),
            (select count(1)
            from internamiento i
            where i.codigoPaciente = p.codigoPaciente and i.estado = ?)
            from Paciente p
            where eliminado = 0
        """;
        ArrayList<Paciente> lista = new ArrayList<>();
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, ConstantesApp.ESTADO_CONSULTA_ATENDIDA);
            ps.setString(2, ConstantesApp.ESTADO_INTERNAMIENTO_CERRADO);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Paciente p = new Paciente();
                    p.setCodigoPaciente(rs.getInt(1));
                    p.setNombres(rs.getString(2));
                    p.setApellidos(rs.getString(3));
                    p.setTelefono(rs.getString(4));
                    p.setTipoDocumento(rs.getString(5));
                    p.setDocumentoIdentidad(rs.getString(6));
                    p.setCantConsultas(rs.getInt(7));
                    p.setCantInternamiento(rs.getInt(8));
                    lista.add(p);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public Paciente BuscarPorId(int id) {
        String sql = """
            SELECT codigoPaciente,
            nombres,
            apellidos,
            telefono,
            tipoDocumento,
            documentoIdentidad
            from Paciente
            where eliminado = 0 and codigoPaciente = ?
        """;
        Paciente p = null;
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Paciente();
                    p.setCodigoPaciente(rs.getInt(1));
                    p.setNombres(rs.getString(2));
                    p.setApellidos(rs.getString(3));
                    p.setTelefono(rs.getString(4));
                    p.setTipoDocumento(rs.getString(5));
                    p.setDocumentoIdentidad(rs.getString(6));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return p;
    }

    public int Guardar(Paciente p) {
        String sql = """
            insert into Paciente(nombres, apellidos, telefono, tipoDocumento, documentoIdentidad, eliminado)
            values (?, ?, ?, ?, ?, 0)
        """;
        int res = 0;
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getNombres());
            ps.setString(2, p.getApellidos());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getTipoDocumento());
            ps.setString(5, p.getDocumentoIdentidad());

            res = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }

    public int ValidarDocumento(int id, String doc) {
        String sql = """
            SELECT count(1)
            from Paciente
            where eliminado = 0 and (codigoPaciente != ? or ?= 0) and documentoIdentidad = ? 
        """;
        int res = 0;
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, id);
            ps.setString(3, doc);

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

    public int Editar(Paciente p) {
        String sql = """
            UPDATE Paciente
            set nombres=? ,
            apellidos=?,
            telefono=?,
            tipoDocumento=?,
            documentoIdentidad=?
            where codigoPaciente=?
        """;
        int res = 0;
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getNombres());
            ps.setString(2, p.getApellidos());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getTipoDocumento());
            ps.setString(5, p.getDocumentoIdentidad());
            ps.setInt(6, p.getCodigoPaciente());
            res = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }

    public int Eliminar(int id) {
        String sql = """
            UPDATE Paciente set eliminado = 1 
            where codigoPaciente = ?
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
