package com.clinica.internado.dao;

import com.clinica.internado.config.Conexion;
import com.clinica.internado.modelo.*;
import jakarta.enterprise.context.ApplicationScoped;
import java.sql.*;
import java.util.*;

@ApplicationScoped
public class RecetaDAO {
    public ArrayList<Receta> ListarRecetaPorConsulta(int idConsulta) {
        String sql = """
            select nombre ,
            cantidad ,
            comentario
            from receta r
            inner join Medicina m
            on m.codigoMedicina = r.codigoMedicina
            where codigoConsulta = ?
        """;
        ArrayList<Receta> lista = new ArrayList<>();
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idConsulta);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Receta c = new Receta();
                    c.setNombre(rs.getString(1));
                    c.setCantidad(rs.getInt(2));
                    c.setComentario(rs.getString(3));
                    lista.add(c);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return lista;
    }
}
