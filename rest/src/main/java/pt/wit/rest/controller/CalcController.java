package pt.wit.rest.controller;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import pt.wit.rest.kafka.KafkaResponseListener;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@RestController
@RequestMapping("/")
public class CalcController {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final KafkaResponseListener responseListener;

    // Construtor atualizado para injetar o listener
    public CalcController(KafkaTemplate<String, String> kafkaTemplate, KafkaResponseListener responseListener) {
        this.kafkaTemplate = kafkaTemplate;
        this.responseListener = responseListener;
    }

    @GetMapping("/sum")
    public Map<String, String> sum(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
        return sendKafkaRequest("sum", a, b);
    }

    @GetMapping("/sub")
    public Map<String, String> sub(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
        return sendKafkaRequest("sub", a, b);
    }

    @GetMapping("/mul")
    public Map<String, String> mul(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
        return sendKafkaRequest("mul", a, b);
    }

    @GetMapping("/div")
    public Map<String, String> div(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
        return sendKafkaRequest("div", a, b);
    }

    private Map<String, String> sendKafkaRequest(String operation, BigDecimal a, BigDecimal b) {
        String requestId = UUID.randomUUID().toString();
        String message = requestId + ";" + operation + ";" + a + ";" + b;

        CompletableFuture<String> future = new CompletableFuture<>();
        responseListener.register(requestId, future);

        kafkaTemplate.send("calculator-requests", message);

        try {
            // Espera até 5 segundos pela resposta
            String result = future.get(5, TimeUnit.SECONDS);
            Map<String, String> response = new HashMap<>();
            response.put("result", result);
            return response;
        } catch (TimeoutException te) {
            Map<String, String> response = new HashMap<>();
            response.put("requestId", requestId);
            response.put("message", "Sent to calculator via Kafka (timeout waiting for result)");
            return response;
        } catch (Exception e) {
            Map<String, String> response = new HashMap<>();
            response.put("requestId", requestId);
            response.put("message", "Sent to calculator via Kafka (error waiting for result)");
            return response;
        }
    }
}
