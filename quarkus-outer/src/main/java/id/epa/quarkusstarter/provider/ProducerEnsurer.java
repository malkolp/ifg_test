package id.epa.quarkusstarter.provider;

import io.quarkus.runtime.Startup;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Singleton;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.List;
import java.util.Properties;
import java.util.Set;

@Singleton
@Startup
public class ProducerEnsurer {
    @ConfigProperty(name = "kafka.bootstrap.servers", defaultValue = "localhost:9092") String bootstrap;
    @ConfigProperty(name = "app.kafka.topic.person", defaultValue = "person-registrations")
    String topic;

    @PostConstruct
    void ensureTopic() throws Exception {
        Properties p = new Properties();
        p.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrap);
        try (AdminClient admin = AdminClient.create(p)) {
            Set<String> names = admin.listTopics().names().get();
            if (!names.contains(topic)) {
                NewTopic nt = new NewTopic(topic, 1, (short)1);
                admin.createTopics(List.of(nt)).all().get();
            }
        }
    }
}
