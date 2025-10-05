package com.example.demo.controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.Map;

@RequestMapping(path = "/livros")
@RestController
public class LivroController{
    
    @GetMapping                                         //LISTAR TUDO
    public ResponseEntity<List<Object>> Listar(){
        return ResponseEntity.ok(List.of("API"));
    }

    @GetMapping(path = "/{id}")                         //VISUALIZAR
    public ResponseEntity<Object> Visualizar(@PathVariable String id){
        return ResponseEntity.ok(id);
    }

    @PostMapping                                        //CRIAR
    public ResponseEntity<Object> Criar(@RequestBody Map<String, String> body){
        return ResponseEntity.ok(body);
    }

    @PutMapping(path = "/{id}")                         //ATUALIZAR
    public ResponseEntity<Object> Atualizar(@PathVariable String id, @RequestBody Map<String, String> body){
        return ResponseEntity.ok(id);
    }

    @DeleteMapping(path = "/{id}")                      //DELETAR
    public ResponseEntity<Object> Deletar(@PathVariable String id){
        return ResponseEntity.noContent().build();
    }

}