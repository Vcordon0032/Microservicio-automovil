package com.tareas.automovilmicroservicio.controller;

import com.tareas.automovilmicroservicio.model.Automovil;
import com.tareas.automovilmicroservicio.service.AutomovilService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AutomovilController {

    @Autowired
    private AutomovilService automovilService;

    @GetMapping("/devolverAutos")
    public List<Automovil> devolverAutos() {
        return automovilService.devolverAutos();
    }
}