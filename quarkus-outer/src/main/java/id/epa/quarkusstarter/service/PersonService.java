package id.epa.quarkusstarter.service;

import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import id.epa.quarkusstarter.dto.PersonSubmitResponse;
import id.epa.quarkusstarter.dto.PersonTransferDto;
import id.epa.quarkusstarter.provider.ObjectMapperProvider;
import id.epa.quarkusstarter.provider.ProducerProvider;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PersonService {

    @Inject
    ProducerProvider producerProvider;

    @Inject
    ObjectMapperProvider objectMapperProvider;

    public PersonSubmitResponse submit(FileUpload file) throws IOException {
        PersonSubmitResponse response = new PersonSubmitResponse();

        long totalTime;
        final long start = System.currentTimeMillis();
        final int maxPerBatch = 1000;
        var tmp = file.uploadedFile();
        String content = Files.readString(tmp, StandardCharsets.UTF_8);
        List<PersonTransferDto> batch = new ArrayList<>(1000);

        CsvMapper mapper = new CsvMapper();
        CsvSchema schema = CsvSchema
                .builder()
                .addColumn("id")
                .addColumn("name")
                .addColumn("registration")
                .build();

        try {
            MappingIterator<PersonTransferDto> iterator = mapper
                    .readerFor(PersonTransferDto.class)
                    .with(schema)
                    .readValues(new StringReader(content));

            while (iterator.hasNext()) {
                batch.add(iterator.next());
                if (batch.size() >= maxPerBatch) {
                    response.setTotal(response.getTotal() + batch.size());
                    var record = new ProducerRecord(producerProvider.topic(), objectMapperProvider.objectMapperProvider().writeValueAsString(batch));
                    producerProvider.producer().send(record);
                    batch.clear();
                }
            }
            if (!batch.isEmpty()) {
                response.setTotal(response.getTotal() + batch.size());
                var record = new ProducerRecord(producerProvider.topic(), objectMapperProvider.objectMapperProvider().writeValueAsString(batch));
                producerProvider.producer().send(record);
                batch.clear();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            Files.deleteIfExists(tmp);
            producerProvider.producer().flush();
            totalTime = System.currentTimeMillis() - start;
        }

        response.setTimeMillis(totalTime);

        return response;
    }
}
