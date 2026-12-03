package com.example.pasteleria_backend;

import com.example.pasteleria_backend.model.Categoria;
import com.example.pasteleria_backend.repository.CategoriaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(CategoriaRepository categoriaRepository) {
        return args -> {
            if (categoriaRepository.count() == 0) {
                List<String> nombresCategorias = List.of(
                        "tortas-cuadradas",
                        "tortas-circulares",
                        "postres-individuales",
                        "sin-azucar",
                        "tradicional",
                        "sin-gluten",
                        "vegana",
                        "especiales"
                );

                for (String nombre : nombresCategorias) {
                    Categoria cat = new Categoria();
                    cat.setNombre(nombre);
                    categoriaRepository.save(cat);
                }

                System.out.println("¡Las 8 categorías iniciales fueron cargadas exitosamente en ms-categorias!");
            }
        };
    }
}
