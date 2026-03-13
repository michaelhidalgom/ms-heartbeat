package com.bcp.heartbeat.processor;

import com.bcp.model.UserRequest;
import com.bcp.model.UserResponse;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Outgoing;

import jakarta.enterprise.context.ApplicationScoped;
import java.time.Instant;

@ApplicationScoped
public class UserHeartbeatProcessor {

    /**
     * Procesa la entrada (Incoming) y produce una salida (Outgoing) automáticamente.
     * Lee de 'requests' (tópico de entrada) y escribe en 'responses' (tópico de salida).
     */
    @Incoming("requests")
    @Outgoing("responses")
    public UserResponse process(UserRequest request) {
        // Log para visualizar el procesamiento en la terminal del IDE
        System.out.println(">>> [HEARTBEAT] Procesando solicitud del Gateway");
        System.out.println(">>> Usuario: " + request.getNombre());
        System.out.println(">>> CorrelationID: " + request.getCorrelationId());

        // Construimos la respuesta basada en el contrato Avro de vuelta
        return UserResponse.newBuilder()
                .setId(request.getId())
                .setNombre(request.getNombre())
                .setEmail(request.getEmail())
                .setCorrelationId(request.getCorrelationId()) // CRÍTICO: Mantener el ID para que el Gateway lo encuentre
                .setStatus("HEARTBEAT_PROCESSED_SUCCESSFULLY")
                .setProcessedAt(Instant.now().toString())
                .build();
    }
}