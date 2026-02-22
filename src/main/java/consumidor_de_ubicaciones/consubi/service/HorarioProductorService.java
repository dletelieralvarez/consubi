package consumidor_de_ubicaciones.consubi.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import consumidor_de_ubicaciones.consubi.model.HorarioActualizado;
import org.springframework.beans.factory.annotation.Value;

@Service
public class HorarioProductorService {
    //este servicio envia los mensajes al topico horarios
    private final KafkaTemplate<String, HorarioActualizado> kafkaTemplate;

    @Value("${app.topic.out}")
    private String topicOut;

    public HorarioProductorService(KafkaTemplate<String, HorarioActualizado> kafkaTemplate) {
    this.kafkaTemplate = kafkaTemplate;
  }

    public void enviar(HorarioActualizado horario) {
    kafkaTemplate.send(topicOut, horario.idVehiculo(), horario);
    }
}
