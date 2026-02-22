package consumidor_de_ubicaciones.consubi.model;
import java.time.Instant;

public record HorarioActualizado (
    String idVehiculo,
    String evento,        
    String detalle,       
    Instant timestamp
){}
