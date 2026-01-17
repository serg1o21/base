package com.mentoria.app.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mentoria.app.persistence.entity.CursoEntity;
import com.mentoria.app.persistence.repository.CursoRepository;
import com.mentoria.app.service.CursoService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CursoServiceImpl implements CursoService{

    
    private final CursoRepository cursoRepository;


    @Override
    public CursoEntity crearCurso(CursoEntity cursoEntity) {
        CursoEntity nuevoCurso= this.cursoRepository.save(cursoEntity);
        return nuevoCurso;
    }

    @Override
    public List<CursoEntity> listarCursos() {
        List<CursoEntity> listarCursos = this.cursoRepository.findAll();
        return listarCursos;
    }

    @Override
    public void eliminarCurso(int id) {
        // TODO Auto-generated method stub
        this.cursoRepository.deleteById(id);
    }

    @Override
    public CursoEntity actualizarCurso(CursoEntity cursoEntity, int id) {
        CursoEntity buscarCurso=this.cursoRepository.findById(id).get();
        if(buscarCurso == null) {
            return null;
        }
        
        buscarCurso.setDescripcion(cursoEntity.getDescripcion());
        buscarCurso.setHorarios(cursoEntity.getHorarios());
        buscarCurso.setMentor(cursoEntity.getMentor());
        buscarCurso.setTitulo(cursoEntity.getTitulo());
        CursoEntity cursoActualizado = this.cursoRepository.save(buscarCurso);
        return cursoActualizado;
    }

}
