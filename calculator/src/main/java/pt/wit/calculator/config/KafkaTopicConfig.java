package pt.wit.calculator.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic calculatorRequests() {
        return new NewTopic("calculator-requests", 1, (short) 1);
    }

    @Bean
    public NewTopic calculatorResponses() {
        return new NewTopic("calculator-responses", 1, (short) 1);
    }
}
