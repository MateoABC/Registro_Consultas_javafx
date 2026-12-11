package com.registro.DAO;

import com.registro.model.Consultas;
import com.registro.model.Paciente;
import com.registro.model.Profecional;

import java.util.List;

public interface consultasDAO {
    void registrar(Paciente pacientes) throws Exception;
    List<Paciente> listarPacientes() throws Exception;
    Paciente buscarPacientePorRut(String rut) throws Exception;

    List<Profecional> listarProfecionales() throws Exception;

    void registroConsultas (Consultas consulta) throws Exception;
    List<Consultas> listarConsultas() throws Exception;

    void eliminarConsulta(int idConsulta) throws Exception;
}
