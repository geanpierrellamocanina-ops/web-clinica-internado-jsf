package com.clinica.internado.api.rest;

import com.clinica.internado.modelo.Paciente;
import com.clinica.internado.service.PacienteService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@RequestScoped
@Path("/pacientes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PacienteResource {

    @Inject
    private PacienteService pacienteService;

    @GET
    public Response listar() {
        List<Paciente> pacientes = pacienteService.listar();
        return Response.ok(pacientes).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") int id) {
        try {
            return Response.ok(pacienteService.BuscarPorId(id)).build();
        } catch (Exception e) {
            return Response.serverError()
                    .type(MediaType.TEXT_PLAIN)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @POST
    public Response crear(Paciente paciente) {
        try {
            boolean resultado = pacienteService.guardar(paciente);
            if (resultado) {
                return Response.status(Response.Status.CREATED)
                        .type(MediaType.TEXT_PLAIN)
                        .entity("El paciente se creó correctamente.")
                        .build();
            } else {
                return Response.status(Response.Status.CREATED)
                        .type(MediaType.TEXT_PLAIN)
                        .entity("No se pudo crear paciente.")
                        .build();
            }
        } catch (Exception e) {
            return Response.serverError()
                    .type(MediaType.TEXT_PLAIN)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") int id, Paciente paciente) {

        paciente.setCodigoPaciente(id);
        try {
            boolean resultado = pacienteService.guardar(paciente);
            
            if (!resultado) {
                return Response.serverError()
                        .type(MediaType.TEXT_PLAIN)
                        .entity("No se pudo actualizar el paciente.")
                        .build();
            }
            return Response.ok(paciente).build();
        } catch (Exception e) {
            return Response.serverError()
                    .type(MediaType.TEXT_PLAIN)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") int id) {
        try {
            if (!pacienteService.eliminar(id)) {
                return Response.serverError()
                        .type(MediaType.TEXT_PLAIN)
                        .entity("No se pudo eliminar el paciente.")
                        .build();
            }
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.serverError()
                    .type(MediaType.TEXT_PLAIN)
                    .entity(e.getMessage())
                    .build();
        }
    }
}
