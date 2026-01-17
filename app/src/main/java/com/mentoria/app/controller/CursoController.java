package com.mentoria.app.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mentoria.app.persistence.entity.CursoEntity;
import com.mentoria.app.service.CursoService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/cursos")
@RequiredArgsConstructor
public class CursoController {

   private final CursoService cursoService;

   @GetMapping()
   public ResponseEntity<?> listarCursos() {
    List<CursoEntity> lista = cursoService.listarCursos();
    return ResponseEntity.ok(lista);
   }  

   @PostMapping()
   public ResponseEntity<?> crearCurso(@RequestBody CursoEntity cursoEntity) {
    CursoEntity nuevoCurso= cursoService.crearCurso(cursoEntity);
    return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCurso);
   }
    
   @DeleteMapping("/{id}")
   public ResponseEntity<?> eliminarCurso(@PathVariable Integer id) {
    cursoService.eliminarCurso(id);
    return ResponseEntity.ok("usuario eliminado id:"+id);
   }

    @PutMapping("/{id}")
   public ResponseEntity<?> actualizarCurso(@PathVariable Integer id, @RequestBody CursoEntity cursoEntity) {
    CursoEntity cursoActualizado= cursoService.actualizarCurso(cursoEntity, id);
    return ResponseEntity.ok(cursoActualizado);
   }
   
}
