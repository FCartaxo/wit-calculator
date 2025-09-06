package pt.wit.rest.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class KafkaResponseListener {
    // mapa requestId -> future
    private final ConcurrentHashMap<String, CompletableFuture<String>> pending = new ConcurrentHashMap<>();

    public void register(String requestId, CompletableFuture<String> future) {
        pending.put(requestId, future);
    }

    @KafkaListener(topics = "calculator-responses", groupId = "rest-group")
    public void listen(String message) {
        // mensagem: requestId;resultOrError
        String[] parts = message.split(";", 2);
        String requestId = parts[0];
        String payload = parts.length > 1 ? parts[1] : "";

        CompletableFuture<String> f = pending.remove(requestId);
        if (f != null) {
            f.complete(payload);
        } else {
            // opcional: log se não houver futuro à espera
            System.out.println("Received response for unknown requestId: " + requestId + " -> " + payload);
        }
    }
}
