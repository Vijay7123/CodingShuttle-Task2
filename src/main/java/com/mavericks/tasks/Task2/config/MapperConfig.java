package com.mavericks.tasks.Task2.config;

import com.mavericks.tasks.Task2.dto.DepartmentDTO;
import com.mavericks.tasks.Task2.entities.DepartmentEntity;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }


}
