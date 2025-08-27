package id.epa.quarkusstarter.service;

import id.epa.quarkusstarter.dto.PersonDto;
import id.epa.quarkusstarter.dto.PersonUpdateResponse;
import id.epa.quarkusstarter.entity.Person;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PersonService {

    @Inject
    EntityManager em;

    @Transactional
    public PersonUpdateResponse update(PersonDto request) {
        long now = System.currentTimeMillis();
        Person person;
        String status;
        if (request.getId() != null) {
            person = em.find(Person.class, request.getId());

            if (person == null) {
                person = Person
                        .builder()
                        .registration(request.getRegistration())
                        .name(request.getName())
                        .build();

                em.persist(person);
                status = "created";
            }
            else {
                person.setRegistration(request.getRegistration());
                person.setName(request.getName());
                status = "updated";
            }
        }
        else {
            person = Person
                    .builder()
                    .registration(request.getRegistration())
                    .name(request.getName())
                    .build();

            em.persist(person);
            status = "created";
        }

        return PersonUpdateResponse
                .builder()
                .id(person.getId())
                .status(status)
                .timeMillis(System.currentTimeMillis() - now)
                .build();
    }
}
