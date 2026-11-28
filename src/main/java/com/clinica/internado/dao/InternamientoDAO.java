package com.clinica.internado.dao;

import com.clinica.internado.config.Conexion;
import com.clinica.internado.modelo.*;
import com.clinica.internado.util.ConstantesApp;
import jakarta.enterprise.context.ApplicationScoped;
import java.sql.*;
import java.util.*;

@ApplicationScoped
public class InternamientoDAO {
    public int Guardar(Internamiento c) {
        String sql = """
            insert into Internamiento(codigoPaciente, codigoMedico, codigoCama, fechaIngreso, horaIngreso, estado)
            values (?, ?, ?, ?, ?, ?)
        """;
        String sqlCama = """
            update Cama set estado = ? where codigoCama = ?
        """;
        int res = 0;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, c.getCodigoPaciente());
            ps.setInt(2, c.getCodigoMedico());
            ps.setInt(3, c.getCodigoCama());
            ps.setString(4, c.getFechaIngreso());
            ps.setString(5, c.getHoraIngreso());
            ps.setString(6, c.getEstado());
            res = ps.executeUpdate();

            if (res > 0) {
                try (PreparedStatement psCama = cn.prepareStatement(sqlCama)) {
                    psCama.setString(1, ConstantesApp.ESTADO_CAMA_OCUPADA);
                    psCama.setInt(2, c.getCodigoCama());
                    res = psCama.executeUpdate();
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }

    public ArrayList<Internamiento> ListarFiltroPorEstado(String estado, String inicio, String fin) {
        String sql = """
            select c.codigoInternamiento,
            p.codigoPaciente,
            CONCAT(p.nombres,CONCAT(' ',p.apellidos)),
            e.nombre,
            m.codigoMedico,
            CONCAT(m.nombres, CONCAT(' ', m.apellidos)),
            c.fechaIngreso,
            horaIngreso,
            fechaSalida,
            horaSalida,
            totalPagar,
            c.estado,
            observacion
            from Internamiento c
            inner join paciente p
            on c.codigoPaciente=p.codigoPaciente
            inner join Medico m
            on m.codigoMedico = c.codigoMedico
            inner join especialidad e
            on e.codigoEspecialidad = m.codigoEspecialidad
            where c.estado = ? and c.fechaIngreso between ? and ?
            order by c.fechaIngreso asc , horaIngreso asc
        """;
        ArrayList<Internamiento> lista = new ArrayList<>();

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setString(2, inicio);
            ps.setString(3, fin);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Internamiento c = new Internamiento();
                    c.setCodigoInternamiento(rs.getInt(1));
                    c.setCodigoPaciente(rs.getInt(2));
                    c.setNomPac(rs.getString(3));
                    c.setNomEsp(rs.getString(4));
                    c.setCodigoMedico(rs.getInt(5));
                    c.setNomMed(rs.getString(6));
                    c.setFechaIngreso(rs.getString(7));
                    c.setHoraIngreso(rs.getString(8));
                    c.setFechaSalida(rs.getString(9));
                    c.setHoraSalida(rs.getString(10));
                    c.setTotalPagar(rs.getDouble(11));
                    c.setEstado(rs.getString(12));
                    c.setObservacion(rs.getString(13));
                    lista.add(c);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public ArrayList<Internamiento> ListarPorEstado(String estado, int idPac) {
        String sql = """
            select c.codigoInternamiento,
            p.codigoPaciente,
            CONCAT(p.nombres, CONCAT(' ', p.apellidos)),
            e.nombre,
            m.codigoMedico,
            CONCAT(m.nombres, CONCAT(' ', m.apellidos)),
            c.fechaIngreso,
            horaIngreso,
            fechaSalida,
            horaSalida,
            totalPagar,
            c.estado,
            observacion
            from Internamiento c
            inner join paciente p
            on c.codigoPaciente=p.codigoPaciente
            inner join Medico m
            on m.codigoMedico = c.codigoMedico
            inner join especialidad e
            on e.codigoEspecialidad = m.codigoEspecialidad
            where c.estado = ? and p.codigoPaciente = ?
            order by c.fechaSalida asc , horaSalida asc
        """;
        ArrayList<Internamiento> lista = new ArrayList<>();

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, idPac);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Internamiento c = new Internamiento();
                    c.setCodigoInternamiento(rs.getInt(1));
                    c.setCodigoPaciente(rs.getInt(2));
                    c.setNomPac(rs.getString(3));
                    c.setNomEsp(rs.getString(4));
                    c.setCodigoMedico(rs.getInt(5));
                    c.setNomMed(rs.getString(6));
                    c.setFechaIngreso(rs.getString(7));
                    c.setHoraIngreso(rs.getString(8));
                    c.setFechaSalida(rs.getString(9));
                    c.setHoraSalida(rs.getString(10));
                    c.setTotalPagar(rs.getDouble(11));
                    c.setEstado(rs.getString(12));
                    c.setObservacion(rs.getString(13));
                    lista.add(c);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public Internamiento BuscarPorId(String estado, int id) {
        String sql = """
            select c.codigoInternamiento,
            p.codigoPaciente,
            CONCAT(p.nombres, CONCAT(' ', p.apellidos)),
            e.nombre,
            m.codigoMedico,
            CONCAT(m.nombres, CONCAT(' ', m.apellidos)),
            c.fechaIngreso,
            horaIngreso,
            fechaSalida,
            horaSalida,
            totalPagar,
            c.estado,
            observacion,
            c.codigoCama
            from Internamiento c
            inner join paciente p
            on c.codigoPaciente=p.codigoPaciente
            inner join Medico m
            on m.codigoMedico = c.codigoMedico
            inner join especialidad e
            on e.codigoEspecialidad = m.codigoEspecialidad
            where c.estado = ? and c.codigoInternamiento=?
        """;
        Internamiento c = null;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c = new Internamiento();
                    c.setCodigoInternamiento(rs.getInt(1));
                    c.setCodigoPaciente(rs.getInt(2));
                    c.setNomPac(rs.getString(3));
                    c.setNomEsp(rs.getString(4));
                    c.setCodigoMedico(rs.getInt(5));
                    c.setNomMed(rs.getString(6));
                    c.setFechaIngreso(rs.getString(7));
                    c.setHoraIngreso(rs.getString(8));
                    c.setFechaSalida(rs.getString(9));
                    c.setHoraSalida(rs.getString(10));
                    c.setTotalPagar(rs.getDouble(11));
                    c.setEstado(rs.getString(12));
                    c.setObservacion(rs.getString(13));
                    c.setCodigoCama(rs.getInt(14));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return c;
    }

    public Internamiento ValidarSalida(Internamiento obj) {
        String sql = """
            select count(1), DATEDIFF(?,fechaIngreso)
            from Internamiento
            where (fechaIngreso = ? and horaIngreso <= ?) 
            or fechaIngreso < ? and codigoInternamiento = ?
        """;
        Internamiento c = null;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, obj.getFechaSalida());
            ps.setString(2, obj.getFechaSalida());
            ps.setString(3, obj.getHoraSalida());
            ps.setString(4, obj.getFechaSalida());
            ps.setInt(5, obj.getCodigoInternamiento());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c = new Internamiento();
                    c.setCantidad(rs.getInt(1));
                    c.setDiasInt(rs.getInt(2));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return c;
    }

    public int DarDeAlta(Internamiento c) {
        String sql = """
            update Internamiento set fechaSalida = ?,
            horaSalida=?,
            totalPagar=?,
            estado=?,
            observacion=?
            where codigoInternamiento=?
        """;
        String sqlCama = """
            update Cama set estado = ? where codigoCama = ?
        """;
        int res = 0;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getFechaSalida());
            ps.setString(2, c.getHoraSalida());
            ps.setDouble(3, c.getTotalPagar());
            ps.setString(4, c.getEstado());
            ps.setString(5, c.getObservacion());
            ps.setInt(6, c.getCodigoInternamiento());
            res = ps.executeUpdate();

            if (res > 0) {
                try (PreparedStatement psCama = cn.prepareStatement(sqlCama)) {
                    psCama.setString(1, ConstantesApp.ESTADO_CAMA_DISPONIBLE);
                    psCama.setInt(2, c.getCodigoCama());
                    res = psCama.executeUpdate();
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }
}
