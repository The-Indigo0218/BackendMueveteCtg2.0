package indigodev.com.co.muevetectg.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MueveteCtgApplication {

    public static void main(String[] args) {
        SpringApplication.run(MueveteCtgApplication.class, args);
    }
}
