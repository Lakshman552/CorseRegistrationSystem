package com.mvc.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.mvc.dao.AdminRepository;
import com.mvc.model.Admin;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner createDefaultAdmin(AdminRepository repository) {
        return args -> {
            if (repository.findByEmail("admin@coursehub.in").isEmpty()) {
                Admin admin = new Admin();
                admin.setName("System Administrator");
                admin.setEmail("admin@coursehub.in");
                admin.setPassword(new BCryptPasswordEncoder().encode("Admin@123"));
                admin.setPhone("9999999999");
                admin.setDepartment("Administration");
                repository.save(admin);
            }
        };
    }
}
