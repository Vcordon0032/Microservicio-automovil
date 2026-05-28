package com.tareas.automovilmicroservicio.service;

import com.tareas.automovilmicroservicio.model.Automovil;
import com.tareas.automovilmicroservicio.repository.AutomovilRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AutomovilService {

    @Autowired
    private AutomovilRepository automovilRepository;

    public List<Automovil> devolverAutos() {
        return automovilRepository.findAll();
    }
}