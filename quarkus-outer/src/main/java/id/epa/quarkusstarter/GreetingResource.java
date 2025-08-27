package id.epa.quarkusstarter;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Path("/hello")
@RequiredArgsConstructor
public class GreetingResource {

    private final ObjectMapper objectMapper;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @SneakyThrows
    public String hello() {
        // Demonstrate ObjectMapper usage
        record Msg(String message) {}
        return objectMapper.writeValueAsString(new Msg("Hello from Quarkus!"));
    }
}
