package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.BuildingConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class ElevatorBeanConfig {
    
    @Bean
    public BuildingConfig buildingConfig() {
        return new BuildingConfig();
    }
}
