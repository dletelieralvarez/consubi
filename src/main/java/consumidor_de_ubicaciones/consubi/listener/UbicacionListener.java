package consumidor_de_ubicaciones.consubi.listener;

import consumidor_de_ubicaciones.consubi.model.HorarioActualizado;
import consumidor_de_ubicaciones.consubi.model.UbicacionVehiculo;
import consumidor_de_ubicaciones.consubi.service.HorarioProductorService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class UbicacionListener {
    private final HorarioProductorService horarioProductorService;

    public UbicacionListener(HorarioProductorService horarioProdService) {
        this.horarioProductorService = horarioProdService;
    }

    @KafkaListener(topics = "${app.topic.in}")
    public void onMessage(UbicacionVehiculo ubicacion) {

        // log para ver que esta consumiendo
        System.out.println("Recibido de Kafka: " + ubicacion);

        //logica de ejemplo paradero 1
        boolean estaEnParadero1 =
            ubicacion.lat() >= -33.450 && ubicacion.lat() <= -33.440 &&
            ubicacion.lon() >= -70.660 && ubicacion.lon() <= -70.650;

        if (estaEnParadero1) {
        HorarioActualizado horario = new HorarioActualizado(
            ubicacion.idVehiculo(),
            "LLEGADA_PARADERO_1",
            "Llegó a Paradero 1",
            Instant.now()
        );

        horarioProductorService.enviar(horario);
        System.out.println("Publicado en horarios: " + horario);
        }
    }
}
