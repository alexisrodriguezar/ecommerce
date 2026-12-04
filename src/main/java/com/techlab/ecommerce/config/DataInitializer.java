package com.techlab.ecommerce.config;

import com.techlab.ecommerce.model.Producto;
import com.techlab.ecommerce.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ProductoRepository productoRepository) {
        return args -> {
            if (productoRepository.count() == 0) {
                List<Producto> iniciales = List.of(
                        new Producto(
                                "Gigabyte RTX 4060 Windforce 8GB",
                                "Arquitectura de última generación para gaming fluido en 1080p. Incluye tecnología DLSS 3 y refrigeración dual.",
                                1490000.0,
                                "Placas de Video",
                                "img/placa-de-video.jpg",
                                10
                        ),
                        new Producto(
                                "NZXT H5 Flow White Mid-Tower",
                                "Chasis Mid-Tower con panel frontal perforado para máxima ventilación. Diseño elegante con gestión de cables optimizada.",
                                736000.0,
                                "Gabinetes",
                                "img/gabinete.jpg",
                                15
                        ),
                        new Producto(
                                "Logitech G Pro X Headset 7.1",
                                "Sonido envolvente 7.1 para escuchar cada detalle en la partida. Micrófono Blue VO!CE de calidad profesional.",
                                245000.0,
                                "Auriculares",
                                "img/auriculares.jpg",
                                20
                        ),
                        new Producto(
                                "Samsung Odyssey G4",
                                "Panel IPS con tasa de refresco ultrarrápida de 240Hz. Tiempo de respuesta de 1ms para acción fluida.",
                                620000.0,
                                "Monitores",
                                "img/monitor.jpg",
                                8
                        ),
                        new Producto(
                                "Razer Deathadder V3 Pro Wireless",
                                "Diseño inalámbrico ultraligero de solo 63 gramos para eSports. Sensor óptico Focus Pro 30K de extrema precisión.",
                                175000.0,
                                "Periféricos",
                                "img/mouse.jpg",
                                25
                        ),
                        new Producto(
                                "MSI Pro B760M-E DDR4 LGA 1700",
                                "Placa base Micro-ATX para procesadores Intel de 12ª y 13ª Gen. Soporta memoria DDR4 y ranura PCIe 4.0.",
                                155000.0,
                                "Motherboards",
                                "img/motherboard.jpg",
                                12
                        )
                );
                productoRepository.saveAll(iniciales);
            }
        };
    }
}