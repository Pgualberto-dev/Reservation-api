package io.github.pgualbertodev.reservas;

import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ReservasApplication {

	public static void main(String[] args) {
		SpringApplication builder = new SpringApplication(ReservasApplication.class);
		builder.setBannerMode(Banner.Mode.OFF);
		builder.run(args);
	}

}
