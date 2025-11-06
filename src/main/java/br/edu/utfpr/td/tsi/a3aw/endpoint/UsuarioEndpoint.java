package br.edu.utfpr.td.tsi.a3aw.endpoint;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.edu.utfpr.td.tsi.a3aw.model.Usuario;
import br.edu.utfpr.td.tsi.a3aw.service.UsuarioService;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Component
@Path("usuario")
@Produces({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML, MediaType.TEXT_PLAIN })
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
public class UsuarioEndpoint {

    @Autowired
    private UsuarioService usuarioService;

    @GET
    @Path("/{id}")
    public Response findUsuario(@PathParam("id") String id) {
        Usuario usuario = usuarioService.localizar(id);
        if (usuario != null) {
            return Response.ok(usuario).build();
        } else {
            return Response.status(Status.NOT_FOUND).build();
        }
    }

    @GET
    public Response listarUsuarios(@QueryParam("email") String email) {
        List<Usuario> usuarios;
        
        if (email != null && !email.isEmpty()) {
            usuarios = usuarioService.buscarPorEmail(email);
        } else {
            usuarios = usuarioService.listarTodos();
        }
        
        return Response.ok(usuarios).build();
    }

    @POST
    public Response save(Usuario usuario) {
        try {
            usuarioService.cadastrar(usuario);
            return Response.ok(usuario).build();
        } catch (RuntimeException e) {
            return Response.status(Status.BAD_REQUEST)
                           .entity(e.getMessage())
                           .build();
        }
    }

    @PUT
    public Response atualizar(Usuario usuario) {
        try {
            usuarioService.atualizar(usuario);
            return Response.ok(usuario).build();
        } catch (RuntimeException e) {
            if (e.getMessage().contains("não encontrado")) {
                return Response.status(Status.NOT_FOUND)
                               .entity(e.getMessage())
                               .build();
            }
            return Response.status(Status.BAD_REQUEST)
	                           .entity(e.getMessage())
	                           .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @Consumes(MediaType.WILDCARD)
    @Produces(MediaType.WILDCARD)
    public Response remover(@PathParam("id") String id) {
        try {
            usuarioService.remover(id);
            return Response.noContent().build();
        } catch (RuntimeException e) {
            return Response.status(Status.NOT_FOUND)
                           .entity(e.getMessage())
                           .build();
        }
    }
}