package br.edu.utfpr.td.tsi.a3aw.endpoint;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.List;

import br.edu.utfpr.td.tsi.a3aw.model.Usuario;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.ext.MessageBodyWriter;
import jakarta.ws.rs.ext.Provider;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

@Provider
@Produces(MediaType.APPLICATION_XML)
public class UsuarioXmlWriter implements MessageBodyWriter<Object> {
    @Override
    public boolean isWriteable(Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType) {
        return Usuario.class.isAssignableFrom(type) || List.class.isAssignableFrom(type);
    }

    @Override
    public void writeTo(Object objeto, Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType,
            MultivaluedMap<String, Object> httpHeaders, OutputStream entityStream)
            throws IOException, WebApplicationException {

        try {
            JAXBContext jaxbContext;

            if (objeto instanceof List) {
                jaxbContext = JAXBContext.newInstance(GenericListWrapper.class, Usuario.class);
                GenericListWrapper<Usuario> wrapper = new GenericListWrapper<>((List<Usuario>) objeto);
                
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
                marshaller.marshal(wrapper, entityStream);

            } else if (objeto instanceof Usuario) {        
                jaxbContext = JAXBContext.newInstance(Usuario.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
                marshaller.marshal(objeto, entityStream);
            }

        } catch (JAXBException e) {
            throw new WebApplicationException(e, 500);
        }
    }

    @Override
    public long getSize(Object t, Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType) {
        return -1;
    }
}