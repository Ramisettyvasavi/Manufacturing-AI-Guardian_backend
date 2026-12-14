package com.manufacturing.guardian.config;

import com.manufacturing.guardian.model.ProductionLine;
import com.manufacturing.guardian.repository.ProductionLineRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DemoDataLoader {
    @Bean
    CommandLineRunner loadDemoData(ProductionLineRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new ProductionLine("Assembly Line A", "WARNING", 5.5, 55, 6.2, 82, false));
                repository.save(new ProductionLine("Packaging Line B", "RUNNING", 1.2, 92, 2.1, 95, false));
                repository.save(new ProductionLine("Machining Line C", "WARNING", 3.8, 68, 4.5, 62, false));
                repository.save(new ProductionLine("Quality Line D", "RUNNING", 0.8, 88, 7.1, 90, false));
            }
        };
    }
}
