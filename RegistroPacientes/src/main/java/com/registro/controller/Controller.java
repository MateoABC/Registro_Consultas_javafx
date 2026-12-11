package com.registro.controller;

import com.registro.DAO.RegistroConsutasDAOimpl;
import com.registro.DAO.consultasDAO;
import com.registro.model.Consultas;
import com.registro.model.Paciente;
import com.registro.model.Profecional;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.StringConverter;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Controller {

    @FXML private TextField txtNombre;
    @FXML private TextField txtApellido;
    @FXML private TextField txtRut;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtEdad;
    @FXML private ChoiceBox<String> cbPrevision;

    @FXML private ComboBox<String> cbTipoConsulta;
    @FXML private ComboBox<Profecional> cbProfesional;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtHoraInicio;
    @FXML private TextField txtHoraFin;

    @FXML private TextField txtBuscarRut;
    @FXML private TableView<Consultas> tablaConsultas;
    @FXML private TableColumn<Consultas, String> colPaciente;
    @FXML private TableColumn<Consultas, String> colProfesional;
    @FXML private TableColumn<Consultas, String> colTipo;
    @FXML private TableColumn<Consultas, String> colPrecio;

    @FXML private Label lblEstado;

    private final consultasDAO dao = new RegistroConsutasDAOimpl();
    private final List<Profecional> todosLosProfesionales = new ArrayList<>();
    private final ObservableList<Consultas> consultasObservable = FXCollections.observableArrayList();
    private FilteredList<Consultas> consultasFiltradas;
    private final DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("H:mm");

    @FXML
    public void initialize() {
        if (cbTipoConsulta != null) {
            cbTipoConsulta.getItems().setAll("operacion", "revision");
            cbTipoConsulta.valueProperty().addListener((obs, oldVal, nuevoTipo) -> filtrarProfesionalesPorTipo(nuevoTipo));
        }

        if (cbProfesional != null) {
            cbProfesional.setDisable(true);
            configurarComboProfesionales();
        }

        configurarTabla();
        cargarDatosDesdeBD();

        if (txtBuscarRut != null) {
            consultasFiltradas = new FilteredList<>(consultasObservable, c -> true);
            txtBuscarRut.textProperty().addListener((obs, oldVal, texto) -> {
                String filtro = texto == null ? "" : texto.trim().toLowerCase();
                consultasFiltradas.setPredicate(c -> {
                    if (filtro.isEmpty()) {
                        return true;
                    }
                    return c.getPaciente() != null
                            && c.getPaciente().getRut_pa() != null
                            && c.getPaciente().getRut_pa().toLowerCase().contains(filtro);
                });
            });
            if (tablaConsultas != null) {
                tablaConsultas.setItems(consultasFiltradas);
            }
        } else if (tablaConsultas != null) {
            tablaConsultas.setItems(consultasObservable);
        }
    }

    private void configurarComboProfesionales() {
        cbProfesional.setConverter(new StringConverter<Profecional>() {
            @Override
            public String toString(Profecional p) {
                if (p == null) {
                    return "";
                }
                return p.getNombre_pro() + " " + p.getApellido_pro() + " (" + p.getRut_pro() + ")";
            }

            @Override
            public Profecional fromString(String string) {
                return null;
            }
        });
    }

    private void filtrarProfesionalesPorTipo(String tipo) {
        if (cbProfesional == null) {
            return;
        }
        cbProfesional.getItems().clear();
        cbProfesional.setValue(null);

        if (tipo == null || tipo.isBlank()) {
            cbProfesional.setDisable(true);
            return;
        }

        cbProfesional.setDisable(false);

        for (Profecional p : todosLosProfesionales) {
            String area = p.getArea_trabajo() == null ? "" : p.getArea_trabajo().toLowerCase();
            if ("operacion".equalsIgnoreCase(tipo)) {
                if (area.contains("odont") || area.contains("medicina")) {
                    cbProfesional.getItems().add(p);
                }
            } else {
                cbProfesional.getItems().add(p);
            }
        }

        if (cbProfesional.getItems().isEmpty() && lblEstado != null) {
            lblEstado.setText("No hay profesionales asociados al tipo seleccionado.");
        }
    }

    private void configurarTabla() {
        if (colPaciente != null) {
            colPaciente.setCellValueFactory(data -> {
                Paciente p = data.getValue().getPaciente();
                if (p == null) return new SimpleStringProperty("");
                String texto = p.getNombre_pa() + " " + p.getApellido_pa() + "\n" +
                        "RUT: " + p.getRut_pa() + " | Edad: " + p.getEdad_pa() + "\n" +
                        "Tel: " + p.getTelefono_pa() + " | Prev: " + p.getPrevision();
                return new SimpleStringProperty(texto);
            });
        }

        if (colProfesional != null) {
            colProfesional.setCellValueFactory(data -> {
                Profecional pr = data.getValue().getProfecional();
                if (pr == null) return new SimpleStringProperty("");
                String texto = pr.getNombre_pro() + " " + pr.getApellido_pro() + "\n" +
                        "Área: " + pr.getArea_trabajo() + "\n" +
                        "RUT: " + pr.getRut_pro() + " | Tel: " + pr.getTelefono_pro();
                return new SimpleStringProperty(texto);
            });
        }

        if (colTipo != null) {
            colTipo.setCellValueFactory(data -> {
                Consultas c = data.getValue();
                String fechaStr = c.getFecha_con() != null ? c.getFecha_con().toString() : "";
                String horaIniStr = c.getHora_ini() != null ? c.getHora_ini().toString() : "";
                String horaFinStr = c.getHora_fina() != null ? c.getHora_fina().toString() : "";
                String texto = "Tipo: " + c.getTipo() + "\n" +
                        "Fecha: " + fechaStr + "\n" +
                        "Hora: " + horaIniStr + " - " + horaFinStr;
                return new SimpleStringProperty(texto);
            });
        }

        if (colPrecio != null) {
            colPrecio.setCellValueFactory(data ->
                    new SimpleStringProperty("$" + Math.round(data.getValue().calculoConsultas()))
            );
        }

        if (tablaConsultas != null) {
            tablaConsultas.setFixedCellSize(58.0);
        }
    }

    private void cargarDatosDesdeBD() {
        try {
            todosLosProfesionales.clear();
            todosLosProfesionales.addAll(dao.listarProfecionales());
            consultasObservable.setAll(dao.listarConsultas());
            if (lblEstado != null) {
                lblEstado.setText("Datos cargados (" + todosLosProfesionales.size() + " profesionales).");
            }
        } catch (Exception e) {
            if (lblEstado != null) {
                lblEstado.setText("Error BD al cargar: " + e.getMessage());
            }
        }
    }

    @FXML
    private void onGuardar() {
        try {
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String rut = txtRut.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String edadTexto = txtEdad.getText().trim();
            String prevision = cbPrevision.getValue();
            String tipo = cbTipoConsulta.getValue();
            Profecional prof = cbProfesional.getValue();

            if (nombre.isEmpty() || apellido.isEmpty() || rut.isEmpty() || telefono.isEmpty() || edadTexto.isEmpty()) {
                throw new IllegalArgumentException("Complete todos los campos del paciente.");
            }
            if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+") || !apellido.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+")) {
                throw new IllegalArgumentException("Nombre y apellido no pueden llevar números ni guiones.");
            }

            int edad = Integer.parseInt(edadTexto);
            if (edad < 0 || edad > 120) {
                throw new IllegalArgumentException("Edad fuera de rango (0 a 120).");
            }

            if (prevision == null || tipo == null || prof == null || dpFecha.getValue() == null) {
                throw new IllegalArgumentException("Seleccione previsión, tipo de consulta, profesional y fecha.");
            }

            LocalTime horaIni = LocalTime.parse(txtHoraInicio.getText().trim(), formatoHora);
            LocalTime horaFin = LocalTime.parse(txtHoraFin.getText().trim(), formatoHora);

            Paciente pac = new Paciente(0, nombre, apellido, rut, telefono, edad, prevision);
            Consultas consulta = new Consultas(0, dpFecha.getValue(), horaIni, horaFin, pac, prof, tipo);

            dao.registroConsultas(consulta);
            cargarDatosDesdeBD();
            if (lblEstado != null) {
                lblEstado.setText("Guardado con éxito. Valor: $" + Math.round(consulta.calculoConsultas()));
            }
        } catch (Exception e) {
            if (lblEstado != null) {
                lblEstado.setText("Error/Validación: " + e.getMessage());
            }
        }
    }

    @FXML
    private void onLimpiar() {
        if (txtNombre != null) txtNombre.clear();
        if (txtApellido != null) txtApellido.clear();
        if (txtRut != null) txtRut.clear();
        if (txtTelefono != null) txtTelefono.clear();
        if (txtEdad != null) txtEdad.clear();
        if (cbPrevision != null) cbPrevision.setValue(null);
        if (cbTipoConsulta != null) cbTipoConsulta.setValue(null);
        if (cbProfesional != null) {
            cbProfesional.getItems().clear();
            cbProfesional.setDisable(true);
        }
        if (dpFecha != null) dpFecha.setValue(null);
        if (txtHoraInicio != null) txtHoraInicio.clear();
        if (txtHoraFin != null) txtHoraFin.clear();
        if (lblEstado != null) lblEstado.setText("Formulario limpio.");
    }

    @FXML
    private void onEliminar() {
        try {
            if (tablaConsultas == null) {
                return;
            }
            Consultas seleccionada = tablaConsultas.getSelectionModel().getSelectedItem();
            if (seleccionada == null) {
                throw new IllegalArgumentException("Selecciona una consulta en la tabla para eliminar.");
            }

            Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Confirmar eliminación");
            confirmacion.setHeaderText("¿Eliminar la consulta seleccionada?");
            confirmacion.setContentText("Esta acción quitará la consulta de la base de datos.");

            Optional<ButtonType> resultado = confirmacion.showAndWait();
            if (resultado.isEmpty() || resultado.get() != ButtonType.OK) {
                if (lblEstado != null) {
                    lblEstado.setText("Eliminación cancelada.");
                }
                return;
            }

            dao.eliminarConsulta(seleccionada.getId_con());
            cargarDatosDesdeBD();
            if (lblEstado != null) {
                lblEstado.setText("Consulta eliminada correctamente.");
            }
        } catch (Exception e) {
            if (lblEstado != null) {
                lblEstado.setText("Error al eliminar: " + e.getMessage());
            }
        }
    }
}