package id.epa.quarkusstarter.resource.consumer;

import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.ObjectMapper;
import id.epa.quarkusstarter.dto.PersonDto;
import id.epa.quarkusstarter.dto.PersonUpdateResponse;
import id.epa.quarkusstarter.service.PersonService;
import io.smallrye.common.annotation.Blocking;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.util.logging.Logger;

@ApplicationScoped
public class PersonConsumer {

    private static final Logger log = Logger.getLogger(PersonConsumer.class.getName());

    @Inject
    ObjectMapper mapper;

    @Inject
    PersonService personService;

    @Incoming("person-in")
    @Blocking
    public void onMessage(String json) throws Exception {
        String s = json.stripLeading();
        long totalCreated = 0;
        long totalUpdated = 0;
        if (!s.isEmpty() && s.charAt(0) == '[') {
            var reader = mapper.readerFor(PersonDto.class);
            try (var p = mapper.createParser(s)) {
                if (p.nextToken() == JsonToken.START_ARRAY) {
                    while (p.nextToken() != JsonToken.END_ARRAY) {
                        PersonDto dto = reader.readValue(p);

                        if (handle(dto).getStatus().equalsIgnoreCase("created")) {
                            totalCreated++;
                        }
                        else {
                            totalUpdated++;
                        }
                    }
                }
            }
        } else {
            if ((handle(mapper.readValue(s, PersonDto.class))).getStatus().equalsIgnoreCase("created")) {
                totalCreated++;
            }
            else {
                totalUpdated++;
            }
        }

        log.info("Event update: "+totalCreated+" rows created, "+totalUpdated+" rows updated");
    }

    private PersonUpdateResponse handle(PersonDto person) {
        log.info("Consumed person: "+person.getName()+" ("+person.getRegistration()+") id="+person.getId());
        return personService.update(person);
    }
}
