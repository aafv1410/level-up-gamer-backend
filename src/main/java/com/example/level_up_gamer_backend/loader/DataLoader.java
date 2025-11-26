package com.example.level_up_gamer_backend.loader;

import com.example.level_up_gamer_backend.model.Product;
import com.example.level_up_gamer_backend.model.User;
import com.example.level_up_gamer_backend.repository.ProductRepository;
import com.example.level_up_gamer_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        cargarUsuarios();
        cargarProductos();
    }

    private void cargarUsuarios() {
       
        if (userRepository.findByEmail("admin@duoc.cl").isEmpty()) {
            User admin = new User();
            admin.setNombre("Administrador");
            admin.setApellidos("Principal");
            admin.setEmail("admin@duoc.cl");
            admin.setRun("11.111.111-1");
            admin.setDireccion("Casa Central");
            admin.setRole("admin"); 
            admin.setPassword(passwordEncoder.encode("admin")); 
            
          
            admin.setActive(true);

            userRepository.save(admin);
            System.out.println(">>> Usuario Admin creado: admin@duoc.cl / admin");
        }
    }

   
    private void cargarProductos() {
        if (productRepository.count() == 0) {
            List<Product> productos = Arrays.asList(
                crearProducto("Xbox Series S", "Velocidad y rendimiento de última generación a un precio excelente.", "Consolas", 299990, "/img/seriesS.png", 50),
                crearProducto("Xbox Series X", "Consola más potente de Microsoft con 1TB de almacenamiento.", "Consolas", 629990, "/img/seriesX.png", 50),
                crearProducto("PC Gamer RGB", "Ryzen 7, RTX 4070, 32GB RAM. Ideal para gaming extremo.", "Computadores", 1199990, "/img/pcnoBG.png", 15),
                crearProducto("Teclado Mecánico RGB", "Switches rojos ultra rápidos, ideal para eSports.", "Periféricos", 89990, "/img/tecladonoBG.png", 100),
                crearProducto("PlayStation 5", "Consola de nueva generación con gráficos 4K y mando DualSense.", "Consolas", 649990, "/img/ps5noBG.png", 30),
                crearProducto("Mouse Gamer Logitech", "Sensor HERO 25K, diseño ligero y preciso.", "Periféricos", 69990, "/img/mouseG.png", 80),
                crearProducto("Auriculares HyperX", "Sonido envolvente 7.1 y micrófono desmontable.", "Periféricos", 79990, "/img/audifonos.png", 60),
                crearProducto("Catan", "Un clásico juego de estrategia y gestión de recursos.", "Juegos de Mesa", 29990, "/img/catan.png", 25),
                crearProducto("Carcassonne", "Un juego de colocación de fichas y creación de mapas.", "Juegos de Mesa", 24990, "/img/carcassonne.png", 40),
                crearProducto("Control Xbox", "Control inalámbrico para Xbox con diseño ergonómico.", "Consolas", 49990, "/img/xboxcontrol.png", 55)
            );
            productRepository.saveAll(productos);
            System.out.println(">>> Productos cargados exitosamente.");
        }
    }

    private Product crearProducto(String title, String desc, String cat, Integer price, String img, Integer stock) {
        Product p = new Product();
        p.setTitle(title);
        p.setDescription(desc);
        p.setCategory(cat);
        p.setPrice(price);
        p.setImgSource(img);
        p.setStock(stock);
        return p;
    }
}