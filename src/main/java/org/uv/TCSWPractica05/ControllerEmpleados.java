/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package org.uv.TCSWPractica05;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author gdemg
 */
@RestController
@RequestMapping("/empleados")
public class ControllerEmpleados {
    
    @Autowired
    private RepositoryEmpleados repositoryEmpleados;
    
    @GetMapping("/{id}")
    public Empleados get(@PathVariable Long id){
        Optional<Empleados> optionalEmpleado=repositoryEmpleados.findById(id);
        if(!optionalEmpleado.isEmpty())
            return optionalEmpleado.get();
        else
            return null;
    }
    
    @PostMapping
    public ResponseEntity<Empleados> add(@RequestBody Empleados emp){
        Empleados empNew = repositoryEmpleados.save(emp);
        return ResponseEntity.ok().body(empNew);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Empleados> update(@PathVariable Long id, @RequestBody Empleados emp){
        Optional<Empleados> optionalEmpleado=repositoryEmpleados.findById(id);
        if(!optionalEmpleado.isEmpty()){
            optionalEmpleado.get().setNombre(emp.getNombre());
            optionalEmpleado.get().setDireccion(emp.getDireccion());
            optionalEmpleado.get().setTelefono(emp.getTelefono());
            
            repositoryEmpleados.save(optionalEmpleado.get());
            return ResponseEntity.ok().body(optionalEmpleado.get());
        }else{
            return null;
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Empleados> delete(@PathVariable Long id){
        Optional<Empleados> optionalEmpleado=repositoryEmpleados.findById(id);
        if(!optionalEmpleado.isEmpty()){
            repositoryEmpleados.delete(optionalEmpleado.get());
            return ResponseEntity.ok().body(optionalEmpleado.get());
        }else{
            return null;
        }
    }
    
    @GetMapping
    public List<Empleados> getAll(){
        return repositoryEmpleados.findAll();
    }
}
