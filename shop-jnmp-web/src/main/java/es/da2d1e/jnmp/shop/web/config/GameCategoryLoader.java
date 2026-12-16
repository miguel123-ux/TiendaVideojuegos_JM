package es.da2d1e.jnmp.shop.web.config;

import es.da2d1e.jnmp.shop.common.entities.GameCategory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class GameCategoryLoader implements CommandLineRunner {


    @Override
    public void run(String... args) {
        GameCategory accion = new GameCategory();
        accion.setId(1L);
        accion.setName("Accion");
        accion.setDescription("Juegos de combate y ritmo rapido");
        accion.setImageFileName("accion.png");


        GameCategory aventura = new GameCategory();
        aventura.setId(2L);
        aventura.setName("Aventura");
        aventura.setDescription("Centrado en la exploración, la resolución de rompecabezas, la interacción con personajes y el desarrollo de una historia");
        aventura.setImageFileName("aventura.png");


        GameCategory carreras = new GameCategory();
        carreras.setId(3L);
        carreras.setName("Carreras");
        carreras.setDescription("Centrado en carreras de coches y motos");
        carreras.setImageFileName("carreras.png");

        GameCategory estrategia = new GameCategory();
        estrategia.setId(4L);
        estrategia.setName("Estrategia");
        estrategia.setDescription("Juegos de planificación y gestión de recursos.");
        estrategia.setImageFileName(null);



    }
}