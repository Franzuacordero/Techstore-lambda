package cl.techstore.lambda;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.SQSEvent;

/**
 * Función Lambda que procesa mensajes de la cola SQS.
 * Se activa cuando se crea un producto nuevo en TechStore.
 * Simula el envío de una notificación al cliente.
 */
public class NotificacionHandler implements RequestHandler<SQSEvent, String> {

    @Override
    public String handleRequest(SQSEvent event, Context context) {
        context.getLogger().log("Procesando " + event.getRecords().size() + " mensajes de SQS");

        for (SQSEvent.SQSMessage mensaje : event.getRecords()) {
            String body = mensaje.getBody();
            context.getLogger().log("Mensaje recibido: " + body);

            // Simula el envío de notificación
            context.getLogger().log("Notificación enviada para producto: " + body);
        }

        return "Procesados " + event.getRecords().size() + " mensajes exitosamente";
    }
}
