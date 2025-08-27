package id.epa.quarkusstarter.resource;

import id.epa.quarkusstarter.dto.PersonSubmitResponse;
import id.epa.quarkusstarter.service.PersonService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import java.io.IOException;

@Path("/api/person")
public class PersonResource {

    @Inject
    PersonService personService;

    @POST
    @Path("/upload")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    public PersonSubmitResponse upload(@RestForm("file") FileUpload file) throws IOException {
        return personService.submit(file);
    }
}
