package com.mentoria.app.service;

import java.util.List;

import com.mentoria.app.persistence.entity.CursoEntity;

public interface CursoService {

    public CursoEntity crearCurso(CursoEntity cursoEntity);
    public List<CursoEntity> listarCursos();
    public void eliminarCurso(int id);
    public CursoEntity actualizarCurso(CursoEntity cursoEntity, int id);
}
