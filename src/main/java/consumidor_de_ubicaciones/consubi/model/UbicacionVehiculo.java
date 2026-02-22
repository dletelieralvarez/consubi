package consumidor_de_ubicaciones.consubi.model;
import java.time.Instant;

public record UbicacionVehiculo (
    String idVehiculo,
    double lat,
    double lon,
    Instant timestamp

){}
