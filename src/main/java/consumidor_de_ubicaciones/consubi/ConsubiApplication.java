package consumidor_de_ubicaciones.consubi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication(scanBasePackages = "consumidor_de_ubicaciones.consubi")
@EnableKafka
public class ConsubiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConsubiApplication.class, args);
	}

}
