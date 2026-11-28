package com.clinica.internado.dao;

import com.clinica.internado.config.Conexion;
import com.clinica.internado.modelo.*;
import jakarta.enterprise.context.ApplicationScoped;
import java.sql.*;
import java.util.*;

@ApplicationScoped
public class ConsultaDAO {
    public int Guardar(Consulta c) {
        String sql = """
            insert into Consulta(codigoPaciente, codigoMedico, fechaRegistro, fechaAtencion, horaAtencion, totalPagar, estadoConsulta)
            values (?, ?, now(), ?, ?, ?, ?)
        """;
        int res = 0;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, c.getCodigoPaciente());
            ps.setInt(2, c.getCodigoMedico());
            ps.setString(3, c.getFechaAtencion());
            ps.setString(4, c.getHoraAtencion());
            ps.setDouble(5, c.getTotalPagar());
            ps.setString(6, c.getEstadoConsulta());
            res = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }

    public ArrayList<Consulta> ListarFiltroPorEstado(String estado, String inicio, String fin) {
        String sql = """
            select c.codigoConsulta,
            p.codigoPaciente,
            CONCAT(p.nombres, CONCAT(' ',p.apellidos)),
            e.nombre,
            m.codigoMedico,
            CONCAT(m.nombres, CONCAT(' ', m.apellidos)),
            fechaRegistro,
            fechaAtencion,
            horaAtencion,
            totalPagar,
            estadoConsulta,
            observacion
            from Consulta c
            inner join paciente p
            on c.codigoPaciente = p.codigoPaciente
            inner join Medico m
            on m.codigoMedico = c.codigoMedico
            inner join especialidad e
            on e.codigoEspecialidad = m.codigoEspecialidad
            where estadoConsulta = ? and fechaAtencion between ? and ?
            order by fechaAtencion asc , horaAtencion asc
        """;
        ArrayList<Consulta> lista = new ArrayList<>();

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setString(2, inicio);
            ps.setString(3, fin);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Consulta c = new Consulta();
                    c.setCodigoConsulta(rs.getInt(1));
                    c.setCodigoPaciente(rs.getInt(2));
                    c.setNomPac(rs.getString(3));
                    c.setNomEsp(rs.getString(4));
                    c.setCodigoMedico(rs.getInt(5));
                    c.setNomMed(rs.getString(6));
                    c.setFechaRegistro(rs.getString(7));
                    c.setFechaAtencion(rs.getString(8));
                    c.setHoraAtencion(rs.getString(9));
                    c.setTotalPagar(rs.getDouble(10));
                    c.setEstadoConsulta(rs.getString(11)); 
                    c.setObservacion(rs.getString(12));
                    lista.add(c);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public ArrayList<Consulta> ListarPorEstado(String estado, int codigoPac) {
        String sql = """
            select c.codigoConsulta,
            p.codigoPaciente,
            CONCAT(p.nombres,CONCAT(' ',p.apellidos)),
            e.nombre,
            m.codigoMedico,
            CONCAT(m.nombres,CONCAT(' ',m.apellidos)),
            fechaRegistro,
            fechaAtencion,
            horaAtencion,
            totalPagar,
            estadoConsulta,
            observacion
            from Consulta c
            inner join paciente p
            on c.codigoPaciente=p.codigoPaciente
            inner join Medico m
            on m.codigoMedico = c.codigoMedico
            inner join especialidad e
            on e.codigoEspecialidad = m.codigoEspecialidad
            where estadoConsulta = ? and p.codigoPaciente = ?
            order by fechaAtencion asc ,horaAtencion asc
        """;
        ArrayList<Consulta> lista = new ArrayList<>();

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, codigoPac);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Consulta c = new Consulta();
                    c.setCodigoConsulta(rs.getInt(1));
                    c.setCodigoPaciente(rs.getInt(2));
                    c.setNomPac(rs.getString(3)); 
                    c.setNomEsp(rs.getString(4));
                    c.setCodigoMedico(rs.getInt(5));
                    c.setNomMed(rs.getString(6));
                    c.setFechaRegistro(rs.getString(7));
                    c.setFechaAtencion(rs.getString(8));
                    c.setHoraAtencion(rs.getString(9));
                    c.setTotalPagar(rs.getDouble(10));
                    c.setEstadoConsulta(rs.getString(11));
                    c.setObservacion(rs.getString(12));
                    lista.add(c);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public Consulta BuscarPorId(String estado, int id) {
        String sql = """
            select c.codigoConsulta,
            p.codigoPaciente,
            CONCAT(p.nombres,CONCAT(' ',p.apellidos)),
            e.nombre,
            m.codigoMedico,
            CONCAT(m.nombres,CONCAT(' ',m.apellidos)),
            fechaRegistro,
            fechaAtencion,
            horaAtencion,
            totalPagar,
            estadoConsulta,
            observacion
            from Consulta c
            inner join paciente p
            on c.codigoPaciente=p.codigoPaciente
            inner join Medico m
            on m.codigoMedico = c.codigoMedico
            inner join especialidad e
            on e.codigoEspecialidad = m.codigoEspecialidad
            where estadoConsulta = ? and c.codigoConsulta = ?
        """;
        Consulta c = null;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c = new Consulta();
                    c.setCodigoConsulta(rs.getInt(1));
                    c.setCodigoPaciente(rs.getInt(2));
                    c.setNomPac(rs.getString(3));
                    c.setNomEsp(rs.getString(4));
                    c.setCodigoMedico(rs.getInt(5));
                    c.setNomMed(rs.getString(6));
                    c.setFechaRegistro(rs.getString(7));
                    c.setFechaAtencion(rs.getString(8));
                    c.setHoraAtencion(rs.getString(9));
                    c.setTotalPagar(rs.getDouble(10));
                    c.setEstadoConsulta(rs.getString(11));
                    c.setObservacion(rs.getString(12));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return c;
    }

    public int AtenderConsulta(Consulta c, ArrayList<Receta> listaRecetas) {
        String sql = """
            update consulta set observacion = ?, estadoConsulta =?
            where codigoConsulta =?
        """;
        String sqlReceta = """
            insert into Receta(codigoConsulta, codigoMedicina, cantidad, comentario)
            values (?, ?, ?, ?)
        """;
        int res = 0;

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getObservacion());
            ps.setString(2, c.getEstadoConsulta());
            ps.setInt(3, c.getCodigoConsulta());
            res = ps.executeUpdate();

            if (res > 0) {
                for (Receta r : listaRecetas) {
                    try (PreparedStatement psReceta = cn.prepareStatement(sqlReceta)) {
                        psReceta.setInt(1, c.getCodigoConsulta());
                        psReceta.setInt(2, r.getCodigoMedicina());
                        psReceta.setInt(3, r.getCantidad());
                        psReceta.setString(4, r.getComentario());
                        res = psReceta.executeUpdate();
                    }
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return res;
    }
}
