package com.example.pasteleria_backend;

import com.example.pasteleria_backend.model.Pedido;
import com.example.pasteleria_backend.repository.PedidoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(PedidoRepository pedidoRepository) {
        return args -> {
            if (pedidoRepository.count() == 0) {
                Pedido pedido1 = new Pedido();
                pedido1.setClienteNombre("Camila Rojas");
                pedido1.setClienteEmail("camila.rojas@ejemplo.cl");
                pedido1.setDetalleProductos("1x Torta Cuadrada de Chocolate ($45.000), 2x Mousse de Chocolate ($10.000)");
                pedido1.setTotal(55000.0);
                pedido1.setEstado("CONFIRMADO");
                pedido1.setFechaCreacion(LocalDateTime.now());
                pedidoRepository.save(pedido1);

                Pedido pedido2 = new Pedido();
                pedido2.setClienteNombre("Matías Soto");
                pedido2.setClienteEmail("matias.soto@ejemplo.cl");
                pedido2.setDetalleProductos("1x Tarta de Santiago ($6.000), 1x Tiramisú Clásico ($5.500)");
                pedido2.setTotal(11500.0);
                pedido2.setEstado("PENDIENTE");
                pedido2.setFechaCreacion(LocalDateTime.now());
                pedidoRepository.save(pedido2);

                System.out.println("¡Pedidos iniciales cargados exitosamente en ms-pedidos!");
            }
        };
    }
}
