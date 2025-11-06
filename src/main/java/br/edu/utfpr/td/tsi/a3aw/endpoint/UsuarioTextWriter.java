package br.edu.utfpr.td.tsi.a3aw.endpoint;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.List;

import br.edu.utfpr.td.tsi.a3aw.model.Usuario;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.ext.MessageBodyWriter;
import jakarta.ws.rs.ext.Provider;

@Provider
@Produces(MediaType.TEXT_PLAIN)
public class UsuarioTextWriter implements MessageBodyWriter<Object> {

    private final DateTimeFormatter dtf = DateTimeFormatter.ISO_LOCAL_DATE;

    @Override
    public boolean isWriteable(Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType) {
        return Usuario.class.isAssignableFrom(type) || List.class.isAssignableFrom(type);
    }

    @Override
    public void writeTo(Object objeto, Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType,
            MultivaluedMap<String, Object> httpHeaders, OutputStream entityStream)
            throws IOException, WebApplicationException {

        StringBuilder sb = new StringBuilder();

        if (objeto instanceof List) {
            List<?> lista = (List<?>) objeto;
            sb.append("--- LISTA DE USUÁRIOS ---\n\n");
            
            for (Object item : lista) {
                if (item instanceof Usuario) {
                    sb.append(formatarUsuario((Usuario) item));
                    sb.append("\n---------------------------------\n");
                }
            }
        } else if (objeto instanceof Usuario) {
            sb.append(formatarUsuario((Usuario) objeto));
        } else {
            sb.append("Formato de objeto não suportado para text/plain.");
        }

        entityStream.write(sb.toString().getBytes(StandardCharsets.UTF_8));
    }

    private String formatarUsuario(Usuario usuario) {
        if (usuario == null) {
            return "Usuário nulo.";
        }

        String dataNascStr = (usuario.getDataNascimento() != null)
                ? usuario.getDataNascimento().format(dtf)
                : "não informada";

        return String.format(
                "ID: %s\nNome: %s\nEmail: %s\nData Nasc: %s",
                safe(usuario.getId()),
                safe(usuario.getNome()),
                safe(usuario.getEmail()),
                dataNascStr
        );
    }

    private String safe(String value) {
        return (value != null) ? value : "não informado";
    }

    @Override
    public long getSize(Object t, Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType) {
        return -1;
    }
}