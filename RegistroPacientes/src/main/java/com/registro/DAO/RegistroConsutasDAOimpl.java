package com.registro.DAO;

import com.registro.conex.conexionDB;
import com.registro.model.Consultas;
import com.registro.model.Paciente;
import com.registro.model.Profecional;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

public class RegistroConsutasDAOimpl implements consultasDAO {

    @Override
    public void registrar(Paciente pacientes) throws Exception {
        String sql = "INSERT INTO paciente (nombre, apellido, telefono_paciente, rut_paciente, edad, prevision) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = conexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, pacientes.getNombre_pa());
            ps.setString(2, pacientes.getApellido_pa());
            ps.setInt(3, Integer.parseInt(pacientes.getTelefono_pa()));
            ps.setString(4, pacientes.getRut_pa());
            ps.setInt(5, pacientes.getEdad_pa());
            ps.setString(6, pacientes.getPrevision());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No se pudo registrar el paciente.");
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    pacientes.setId(keys.getInt(1));
                }
            }
        }
    }

    @Override
    public List<Paciente> listarPacientes() throws Exception {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT id_paciente, nombre, apellido, telefono_paciente, rut_paciente, edad, prevision FROM paciente";
        try (Connection conn = conexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Paciente(
                        rs.getInt("id_paciente"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("rut_paciente"),
                        String.valueOf(rs.getInt("telefono_paciente")),
                        rs.getInt("edad"),
                        rs.getString("prevision")
                ));
            }
        }
        return lista;
    }

    @Override
    public Paciente buscarPacientePorRut(String rut) throws Exception {
        String sql = "SELECT id_paciente, nombre, apellido, telefono_paciente, rut_paciente, edad, prevision FROM paciente WHERE rut_paciente = ?";
        try (Connection conn = conexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Paciente(
                            rs.getInt("id_paciente"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("rut_paciente"),
                            String.valueOf(rs.getInt("telefono_paciente")),
                            rs.getInt("edad"),
                            rs.getString("prevision")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public List<Profecional> listarProfecionales() throws Exception {
        List<Profecional> lista = new ArrayList<>();
        String sql = "SELECT id_profecional, nombre, apellido, telefono_profecional, rut_profecional, edad, area_trabajo FROM profecional";
        try (Connection conn = conexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Profecional(
                        rs.getInt("id_profecional"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        String.valueOf(rs.getInt("telefono_profecional")),
                        rs.getString("rut_profecional"),
                        rs.getInt("edad"),
                        rs.getString("area_trabajo")
                ));
            }
        }
        return lista;
    }

    @Override
    public void registroConsultas(Consultas consulta) throws Exception {
        if (consulta == null || consulta.getPaciente() == null || consulta.getProfecional() == null) {
            throw new IllegalArgumentException("Debe asociar un paciente y un profesional válidos.");
        }
        if (consulta.getFecha_con() == null || consulta.getHora_ini() == null || consulta.getHora_fina() == null) {
            throw new IllegalArgumentException("Debe indicar fecha, hora de inicio y hora de finalización.");
        }
        if (!consulta.getHora_fina().isAfter(consulta.getHora_ini())) {
            throw new IllegalArgumentException("La hora de finalización debe ser posterior a la hora de inicio.");
        }

        if (consulta.getPaciente().getId() <= 0) {
            Paciente existente = buscarPacientePorRut(consulta.getPaciente().getRut_pa());
            if (existente != null) {
                consulta.setPaciente(existente);
            } else {
                registrar(consulta.getPaciente());
            }
        }

        Date fechaSql = Date.valueOf(consulta.getFecha_con());
        Time horaIniSql = Time.valueOf(consulta.getHora_ini());
        Time horaFinSql = Time.valueOf(consulta.getHora_fina());

        String sqlTope = "SELECT COUNT(*) FROM consulta WHERE id_profecional = ? AND fecha = ? AND NOT (hora_fina <= ? OR hora_ini >= ?)";
        try (Connection conn = conexionDB.conectar();
             PreparedStatement psTope = conn.prepareStatement(sqlTope)) {

            psTope.setInt(1, consulta.getProfecional().getId_pro());
            psTope.setDate(2, fechaSql);
            psTope.setTime(3, horaIniSql);
            psTope.setTime(4, horaFinSql);

            try (ResultSet rs = psTope.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    throw new IllegalStateException("El profesional ya tiene una consulta programada en ese horario.");
                }
            }
        }

        String sqlInsert = "INSERT INTO consulta (id_profecional, id_paciente, fecha, hora_ini, hora_fina, tipo_consulta) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = conexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sqlInsert)) {

            ps.setInt(1, consulta.getProfecional().getId_pro());
            ps.setInt(2, consulta.getPaciente().getId());
            ps.setDate(3, fechaSql);
            ps.setTime(4, horaIniSql);
            ps.setTime(5, horaFinSql);
            ps.setString(6, consulta.getTipo());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No se pudo guardar la consulta.");
            }
        }
    }

    @Override
    public List<Consultas> listarConsultas() throws Exception {
        List<Consultas> lista = new ArrayList<>();
        String sql = "SELECT c.id_consulta, c.fecha, c.hora_ini, c.hora_fina, c.tipo_consulta, " +
                "p.id_paciente, p.nombre AS p_nombre, p.apellido AS p_apellido, p.rut_paciente, p.telefono_paciente, p.edad AS p_edad, p.prevision, " +
                "pr.id_profecional, pr.nombre AS pr_nombre, pr.apellido AS pr_apellido, pr.rut_profecional, pr.telefono_profecional, pr.edad AS pr_edad, pr.area_trabajo " +
                "FROM consulta c " +
                "JOIN paciente p ON c.id_paciente = p.id_paciente " +
                "JOIN profecional pr ON c.id_profecional = pr.id_profecional";

        try (Connection conn = conexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Paciente pac = new Paciente(
                        rs.getInt("id_paciente"),
                        rs.getString("p_nombre"),
                        rs.getString("p_apellido"),
                        rs.getString("rut_paciente"),
                        String.valueOf(rs.getInt("telefono_paciente")),
                        rs.getInt("p_edad"),
                        rs.getString("prevision")
                );

                Profecional prof = new Profecional(
                        rs.getInt("id_profecional"),
                        rs.getString("pr_nombre"),
                        rs.getString("pr_apellido"),
                        String.valueOf(rs.getInt("telefono_profecional")),
                        rs.getString("rut_profecional"),
                        rs.getInt("pr_edad"),
                        rs.getString("area_trabajo")
                );

                Consultas con = new Consultas();
                con.setId_con(rs.getInt("id_consulta"));
                con.setFecha_con(rs.getDate("fecha").toLocalDate());
                con.setHora_ini(rs.getTime("hora_ini").toLocalTime());
                con.setHora_fina(rs.getTime("hora_fina").toLocalTime());
                con.setPaciente(pac);
                con.setProfecional(prof);
                con.setTipo(rs.getString("tipo_consulta"));
                lista.add(con);
            }
        }
        return lista;
    }

    @Override
    public void eliminarConsulta(int idConsulta) throws Exception {
        if (idConsulta <= 0) {
            throw new IllegalArgumentException("ID de consulta inválido.");
        }

        String sql = "DELETE FROM consulta WHERE id_consulta = ?";
        try (Connection conn = conexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idConsulta);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No se encontró la consulta para eliminar.");
            }
        }
    }
}