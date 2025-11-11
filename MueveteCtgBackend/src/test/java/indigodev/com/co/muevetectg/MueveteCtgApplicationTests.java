package indigodev.com.co.muevetectg;

// 1. IMPORTA TU CLASE PRINCIPAL (Asegúrate que la ruta sea correcta)
import indigodev.com.co.muevetectg.backend.MueveteCtgApplication;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// 2. AÑADE ESTO
@SpringBootTest(classes = MueveteCtgApplication.class)
class MueveteCtgApplicationTests {

    @Test
    void contextLoads() {
    }

}
