package pt.wit.calculator.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import pt.wit.calculator.service.CalcService;

import java.math.BigDecimal;

@Service
public class CalculatorConsumer {

    private final CalcService calcService;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public CalculatorConsumer(CalcService calcService, KafkaTemplate<String, String> kafkaTemplate) {
        this.calcService = calcService;
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "calculator-requests", groupId = "calculator-group")
    public void consume(String message) {
        try {
            // Mensagem: requestId;operation;a;b
            String[] parts = message.split(";");
            String requestId = parts[0];
            String operation = parts[1];
            BigDecimal a = new BigDecimal(parts[2]);
            BigDecimal b = new BigDecimal(parts[3]);

            BigDecimal result;
            switch (operation) {
                case "sum":
                    result = calcService.sum(a, b);
                    break;
                case "sub":
                    result = calcService.sub(a, b);
                    break;
                case "mul":
                    result = calcService.mul(a, b);
                    break;
                case "div":
                    result = calcService.div(a, b);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown operation: " + operation);
            }

            String response = requestId + ";" + result.toPlainString();
            kafkaTemplate.send("calculator-responses", response);

            System.out.println("Processed: " + message + " -> " + response);

        } catch (Exception e) {
            System.err.println("Error processing message: " + message);
            e.printStackTrace();
            // Opcional: enviar um response com erro
            try {
                String requestId = message.split(";")[0];
                kafkaTemplate.send("calculator-responses", requestId + ";ERROR:" + e.getMessage());
            } catch (Exception ignore) {}
        }
    }
}
