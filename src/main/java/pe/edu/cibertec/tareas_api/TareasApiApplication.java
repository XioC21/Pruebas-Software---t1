package pe.edu.cibertec.tareas_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TareasApiApplication {

	public static void main(String[] args) {

		SpringApplication.run(TareasApiApplication.class, args);
		System.out.println("Aplicación iniciada en http://localhost:8080/swagger-ui.html");
	}


}
