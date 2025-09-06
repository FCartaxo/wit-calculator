package pt.wit.calculator.config;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import pt.wit.calculator.service.CalcService;

@Service
public class KafkaListenerConfig {

    private final CalcService calcService;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaListenerConfig(CalcService calcService, KafkaTemplate<String, String> kafkaTemplate) {
        this.calcService = calcService;
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "calculator-requests", groupId = "calculator-group")
    public void listen(String message) {
        try {
            String[] parts = message.split(";");
            String requestId = parts[0];
            String operation = parts[1];
            String a = parts[2];
            String b = parts[3];

            String result;
            switch (operation) {
                case "sum":
                    result = calcService.sum(new java.math.BigDecimal(a), new java.math.BigDecimal(b)).toString();
                    break;
                case "sub":
                    result = calcService.sub(new java.math.BigDecimal(a), new java.math.BigDecimal(b)).toString();
                    break;
                case "mul":
                    result = calcService.mul(new java.math.BigDecimal(a), new java.math.BigDecimal(b)).toString();
                    break;
                case "div":
                    result = calcService.div(new java.math.BigDecimal(a), new java.math.BigDecimal(b)).toString();
                    break;
                default:
                    result = "Invalid operation";
            }

            String responseMessage = requestId + ";" + result;
            kafkaTemplate.send("calculator-responses", responseMessage);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
