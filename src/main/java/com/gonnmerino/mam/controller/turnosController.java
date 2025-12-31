package com.gonnmerino.mam.controller;

import com.gonnmerino.mam.model.Turno;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;

import javafx.scene.paint.Color;

public class turnosController implements MostrarError, MostrarExito {

  @FXML
  private Button aceptar_btn;
  @FXML
  private TableColumn<Turno, String> tipo_consulta_col;
  @FXML
  private TableColumn<Turno, String> estado_col;
  @FXML
  private TableColumn<Turno, Date> fecha_col;
  @FXML
  private TableColumn<Turno, Integer> hora_col;
  @FXML
  private TableColumn<Turno, String> paciente_col;
  @FXML
  private TableColumn<Turno, String> medico_col;
  @FXML
  private Button asignar_turno_btn;
  @FXML
  private ComboBox<String> medico_input;
  @FXML
  private ComboBox<String> tipo_consulta_input;
  @FXML
  private Button cancelar_btn;
  @FXML
  private Button eliminar_turno_btn;
  @FXML
  private ComboBox<String> paciente_input;
  @FXML
  private DatePicker fecha_input;
  @FXML
  private Spinner<Integer> hora_input;
  @FXML
  private Spinner<Integer> minuto_input;
  @FXML
  private AnchorPane popupContent;
  @FXML
  private StackPane popupOverlay;
  @FXML
  private Label estado_texto;
  @FXML
  private ComboBox<estadoCombobox> estado_consulta_input;
  @FXML
  private Button re_agendar_turno_btn;
  @FXML
  private TableView<Turno> turnos_table;
  @FXML
  private Label paciente_texto;

  // CALENDARIO
  @FXML
  private ToggleButton vistaTablaBtn;
  @FXML
  private ToggleButton vistaCalendarioBtn;
  @FXML
  private VBox calendarioContainer;
  @FXML
  private VBox panelDiaContainer;
  @FXML
  private GridPane calendarioGrid;
  @FXML
  private Label mesAnioLabel;
  @FXML
  private ComboBox<String> filtroMedicoComboBox;
  @FXML
  private Button mesAnteriorBtn;
  @FXML
  private Button mesSiguienteBtn;
  @FXML
  private Button hoyBtn;
  @FXML
  private Label diaSeleccionadoTexto;
  @FXML
  private Label contadorTurnosLabel;
  @FXML
  private ListView<String> turnosListView;
  private YearMonth mesActual;
  private LocalDate fechaSeleccionada;
  private Map<LocalDate, List<Turno>> turnosPorDia = new HashMap<>();
  private Map<String, Integer> medicoMapCalendario = new HashMap<>();
  private Integer medicoFiltradoId;
  private Turno turnoSeleccionado;
  private Map<String, Integer> medicoMap = new HashMap<>();
  private Map<Integer, String> medicoMapInverso = new HashMap<>();
  private Map<String, Integer> pacienteMap = new HashMap<>();
  private Map<Integer, String> pacienteMapInverso = new HashMap<>();
  private Map<String, Integer> tipoConsultaMap = new HashMap<>();
  private ObservableList<String> consultasList = FXCollections.observableArrayList();
  private List<Turno> turnosDiaActual;

  private enum tipo {
    asignar, reAsignar
  }

  private tipo botonAceptar = tipo.asignar;

  public enum estadoCombobox {
    DISPONIBLE, PENDIENTE, CONFIRMADO, ATENDIDO, AUSENTE, CANCELADO // TODO DISTNTOS ESTADOS
  }

  @FXML
  private void initialize() {
    fecha_col.setCellValueFactory(new PropertyValueFactory<>("Fecha"));
    hora_col.setCellValueFactory(new PropertyValueFactory<>("HoraCompleta"));
    paciente_col.setCellValueFactory(new PropertyValueFactory<>("pacienteCompleto"));
    tipo_consulta_col.setCellValueFactory(new PropertyValueFactory<>("TipoConsulta"));
    medico_col.setCellValueFactory(new PropertyValueFactory<>("medicoCompleto"));
    estado_col.setCellValueFactory(new PropertyValueFactory<>("Estado"));
    mostrarTurnos();

    // seccion popUp
    fecha_input.setValue(LocalDate.now());
    tipo_consulta_input.setValue("Tipo de consulta...");
    tipo_consulta_input.setItems(consultasList);
    medico_input.setValue("Selecciona un medico...");
    paciente_input.setValue("Selecciona un paciente");

    // init ComboBox de estado
    estado_consulta_input.setItems(FXCollections.observableArrayList(estadoCombobox.values()));

    cargarTiposConsultaComboBox();
    cargarMedicosComboBox();
    cargarPacientesComboBox();
    iniciarSpinner();
    selectorTurnos();

    inicializarCalendario();
    vistasToggle();

    cancelar_btn.setOnAction(e -> cerrarPopUp());
  }

  private void inicializarCalendario() {
    mesActual = YearMonth.now();
    fechaSeleccionada = LocalDate.now();
    configurarGridCalendario();
    configurarBotonesCalendario();
    cargaMedicosFiltro();
    cargarMostrarCalendario();
  }

  private void configurarGridCalendario() {
    calendarioGrid.getChildren().clear();
    calendarioGrid.getColumnConstraints().clear();
    calendarioGrid.getRowConstraints().clear();

    RowConstraints headerRow = new RowConstraints();
    headerRow.setPercentHeight(8);
    calendarioGrid.getRowConstraints().add(headerRow);

    for (int i = 0; i < 6; i++) {
      RowConstraints row = new RowConstraints();
      row.setPercentHeight(92 / 6);
      calendarioGrid.getRowConstraints().add(row);
    }

    for (int j = 0; j < 7; j++) {
      ColumnConstraints col = new ColumnConstraints();
      col.setPercentWidth(100 / 7);
      calendarioGrid.getColumnConstraints().add(col);
    }

    crearEncabezadosDias();
  }

  private StackPane crearCeldaDia(LocalDate fecha, int numeroDia) {
    StackPane celda = new StackPane();

    celda.setMinSize(100, 60);
    celda.setPrefSize(100, 60);
    celda.setMaxSize(Region.USE_COMPUTED_SIZE, Region.USE_COMPUTED_SIZE);

    String estiloBase = "-fx-border-color: #e0e0e0; -fx-border-width: 1;";
    String estiloFondo = "-fx-background-color: ";

    if (fecha.equals(LocalDate.now())) {
      celda.setStyle(estiloBase + estiloFondo + "#e3f2fd;");
    } else if (fecha.equals(fechaSeleccionada)) {
      celda.setStyle(estiloBase + estiloFondo + "#bbdefb;");
    } else {
      celda.setStyle(estiloBase + estiloFondo + "white;");
    }

    VBox contenido = new VBox(2);
    contenido.setAlignment(Pos.TOP_LEFT);
    contenido.setPadding(new Insets(5));

    Label numeroLabel = new Label(String.valueOf(numeroDia));
    numeroLabel.setStyle("-fx-font-weight: bold;");
    contenido.getChildren().add(numeroLabel);

    int cantidadTurnos = turnosPorDia.getOrDefault(fecha, new ArrayList<>()).size();
    if (cantidadTurnos > 0) {
      Label turnosLabel = new Label(cantidadTurnos + " turno" + (cantidadTurnos != 1 ? "s" : ""));
      turnosLabel.setTextFill(Color.DARKGRAY);
      turnosLabel.setStyle("-fx-font-size: 10px;");
      contenido.getChildren().add(turnosLabel);
    }

    celda.getChildren().add(contenido);

    celda.setOnMouseClicked(e -> {
      fechaSeleccionada = fecha;
      crearCeldasMes();
      actualizarPanelDia();
    });

    celda.setOnMouseEntered(e -> {
      if (!fecha.equals(fechaSeleccionada) && !fecha.equals(LocalDate.now())) {
        celda.setStyle(estiloBase + estiloFondo + "#f5f5f5;");
      }
    });

    celda.setOnMouseExited(e -> {
      if (!fecha.equals(fechaSeleccionada) && !fecha.equals(LocalDate.now())) {
        celda.setStyle(estiloBase + estiloFondo + "white;");
      }
    });

    return celda;
  }

  private void actualizarPanelDia() {
    if (fechaSeleccionada == null) {
      return;
    }

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE d 'de' MMMM", new Locale("es"));
    String diaFormateado = fechaSeleccionada.format(formatter).toUpperCase();
    diaSeleccionadoTexto.setText(diaFormateado);

    int totalTurnos = turnosPorDia.getOrDefault(fechaSeleccionada, new ArrayList<>()).size();
    contadorTurnosLabel.setText(totalTurnos + " turno" + (totalTurnos != 1 ? "s" : ""));
    ObservableList<String> turnosList = FXCollections.observableArrayList();
    List<Turno> turnosDia = turnosPorDia.get(fechaSeleccionada);
    this.turnosDiaActual = turnosDia;
    if (turnosDia != null && !turnosDia.isEmpty()) {
      turnosDia.sort(Comparator.comparing(t -> LocalTime.of(t.getHora(), t.getMinuto())));

      for (Turno turno : turnosDia) {
        String turnoInfo = String.format("%02d:%02d - %s (%s) - %s",
            turno.getHora(), turno.getMinuto(),
            turno.getPacienteCompleto(),
            turno.getTipoConsulta(),
            turno.getMedicoCompleto());
        turnosList.add(turnoInfo);
      }
    } else {
      turnosList.add("No hay turnos agendados para este dia");
    }
    turnosListView.setItems(turnosList);
    turnosListView.getSelectionModel().selectedItemProperty().addListener((obs, viejo, nuevo) -> {
      if (nuevo != null) {
        for (Turno turno : turnosDiaActual) {
          String turnoInfo = String.format("%02d:%02d - %s (%s) - %s",
              turno.getHora(), turno.getMinuto(),
              turno.getPacienteCompleto(),
              turno.getTipoConsulta(),
              turno.getMedicoCompleto());
          if (turnoInfo.equals(nuevo)) {
            turnoSeleccionado = turno;
            eliminar_turno_btn.setDisable(false);
            re_agendar_turno_btn.setDisable(false);
            break;
          }
        }
      } else {
        // turnoSeleccionado = null;
        eliminar_turno_btn.setDisable(true);
        re_agendar_turno_btn.setDisable(true);
      }
    });
  }

  private void crearCeldasMes() {
    List<Node> nodosAEliminar = new ArrayList<>();
    for (Node node : calendarioGrid.getChildren()) {
      Integer fila = GridPane.getRowIndex(node);
      if (fila != null && fila > 0) {
        nodosAEliminar.add(node);
      }
    }
    calendarioGrid.getChildren().removeAll(nodosAEliminar);

    LocalDate primerDia = mesActual.atDay(1);
    int diaSemanaInicio = primerDia.getDayOfWeek().getValue() - 1;
    int diasEnMes = mesActual.lengthOfMonth();

    int fila = 1;
    int columna = diaSemanaInicio;

    for (int dia = 1; dia <= diasEnMes; dia++) {
      LocalDate fecha = mesActual.atDay(dia);
      StackPane celda = crearCeldaDia(fecha, dia);

      calendarioGrid.add(celda, columna, fila);

      columna++;
      if (columna >= 7) {
        columna = 0;
        fila++;
      }
    }
  }

  private void cargarMostrarCalendario() {
    cargarTurnosMes();
    actualizarTituloMes();
    crearCeldasMes();
    actualizarPanelDia();
  }

  private void actualizarTituloMes() {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM yyyy", new Locale("es"));
    String mesFormateado = mesActual.format(formatter).toUpperCase();
    mesAnioLabel.setText(mesFormateado);
  }

  private void cargarTurnosMes() {
    turnosPorDia.clear();
    LocalDate iniMes = mesActual.atDay(1);
    LocalDate finMes = mesActual.atEndOfMonth();

    try {
      ConexionDB objConexion = new ConexionDB();
      StringBuilder sql = new StringBuilder("SELECT t.*, " +
          "p.nombre as paciente_nombre, p.apellido as paciente_apellido, " +
          "pm.nombre as medico_nombre, pm.apellido as medico_apellido, pm.especialidad as medico_especialidad " +
          "FROM turno t " +
          "JOIN paciente p ON t.id_paciente = p.id " +
          "LEFT JOIN personal_medico pm ON t.id_personal_medico = pm.id " +
          "WHERE t.fecha BETWEEN ? AND ?");
      if (medicoFiltradoId != null) {
        sql.append(" AND t.id_personal_medico = ?");
      }
      sql.append(" ORDER BY t.fecha, t.hora_inicio");
      PreparedStatement pstmt = objConexion.EstablecerConexion().prepareStatement(sql.toString());
      pstmt.setDate(1, Date.valueOf(iniMes));
      pstmt.setDate(2, Date.valueOf(finMes));

      if (medicoFiltradoId != null) {
        pstmt.setInt(3, medicoFiltradoId);
      }

      ResultSet rs = pstmt.executeQuery();
      while (rs.next()) {
        Turno turno = new Turno();
        turno.setId(rs.getInt("id"));
        java.sql.Date fechaSQL = rs.getDate("fecha");
        LocalDate fecha = fechaSQL.toLocalDate();
        turno.setFecha(fecha);

        Time horaInicio = rs.getTime("hora_inicio");
        LocalTime horaLocal = horaInicio.toLocalTime();
        turno.setHora(horaLocal.getHour());
        turno.setMinuto(horaLocal.getMinute());
        turno.setTipoConsulta(rs.getString("tipo_consulta"));
        turno.setEstado(rs.getString("estado"));
        turno.setId_Paciente(rs.getInt("id_paciente"));
        turno.setNombre_paciente(rs.getString("paciente_nombre"));
        turno.setApellido_paciente(rs.getString("paciente_apellido"));
        turno.setId_Medico(rs.getInt("id_personal_medico"));
        turno.setNombre_medico(rs.getString("medico_nombre"));
        turno.setApellido_medico(rs.getString("medico_apellido"));
        turno.setEspecialidad_medico(rs.getString("medico_especialidad"));

        turnosPorDia.computeIfAbsent(fecha, k -> new ArrayList<>()).add(turno);
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  private void crearEncabezadosDias() {
    String[] dias = { "LUN", "MAR", "MIE", "JUE", "VIE", "SAB", "DOM" };
    for (int i = 0; i < 7; i++) {
      Label diaTexto = new Label(dias[i]);
      diaTexto.setAlignment(Pos.CENTER);
      diaTexto.setStyle("-fx-font-weight: bold; -fx-padding: 5px;");
      calendarioGrid.add(diaTexto, i, 0);
    }
  }

  private void cargaMedicosFiltro() {
    try {
      ConexionDB objConexion = new ConexionDB();
      String sql = "SELECT id, nombre, apellido, especialidad " +
          "FROM personal_medico WHERE activo = true " +
          "ORDER BY nombre, apellido";

      ObservableList<String> medicos = FXCollections.observableArrayList();
      medicos.add("TODOS LOS MEDICOS");

      Statement stmt = objConexion.EstablecerConexion().createStatement();
      ResultSet rs = stmt.executeQuery(sql);

      while (rs.next()) {
        int id = rs.getInt("id");
        String nombre = rs.getString("nombre");
        String apellido = rs.getString("apellido");
        String especialidad = rs.getString("especialidad");
        String mostrar = nombre + " " + apellido + " - " + especialidad;

        medicos.add(mostrar);
        medicoMapCalendario.put(mostrar, id);
      }

      filtroMedicoComboBox.setItems(medicos);
      filtroMedicoComboBox.getSelectionModel().selectFirst();

      filtroMedicoComboBox.setOnAction(e -> {
        String seleccionado = filtroMedicoComboBox.getSelectionModel().getSelectedItem();
        if (seleccionado.equals("TODOS LOS MEDICOS")) {
          medicoFiltradoId = null;
        } else {
          medicoFiltradoId = medicoMapCalendario.get(seleccionado);
        }
        cargarMostrarCalendario();
      });
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  private void configurarBotonesCalendario() {
    mesAnteriorBtn.setOnAction(e -> {
      mesActual = mesActual.minusMonths(1);
      cargarMostrarCalendario();
    });

    mesSiguienteBtn.setOnAction(e -> {
      mesActual = mesActual.plusMonths(1);
      cargarMostrarCalendario();
    });

    hoyBtn.setOnAction(e -> {
      mesActual = YearMonth.now();
      fechaSeleccionada = LocalDate.now();
      cargarMostrarCalendario();
    });
  }

  int modeConfig;

  private void vistasToggle() {
    ToggleGroup vistaGroup = new ToggleGroup();
    if (modeConfig == 0) {
      vistaCalendarioBtn.setToggleGroup(vistaGroup);
    } else {
      vistaTablaBtn.setToggleGroup(vistaGroup);
    }
    try {
      ConexionDB objConexion = new ConexionDB();
      String sql_config = "SELECT agenda_mode_view FROM config WHERE id = 1";
      PreparedStatement pstmt = objConexion.EstablecerConexion().prepareStatement(sql_config);
      ResultSet rs = pstmt.executeQuery(sql_config);
      if (rs.next()) {
        modeConfig = rs.getInt("agenda_mode_view");
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
    vistaTablaBtn.setOnAction(e -> {
      turnos_table.setVisible(true);
      calendarioContainer.setVisible(false);
      panelDiaContainer.setVisible(false);
      mostrarTurnos();
    });
    vistaCalendarioBtn.setOnAction(e -> {
      turnos_table.setVisible(false);
      calendarioContainer.setVisible(true);
      panelDiaContainer.setVisible(true);
      cargarMostrarCalendario();
    });
  }

  @FXML
  void asignarBtn() {
    botonAceptar = tipo.asignar;
    paciente_texto.setDisable(false);
    paciente_input.setDisable(false);
    estado_consulta_input.setDisable(true);
    estado_consulta_input.setVisible(false);
    estado_texto.setVisible(false);
    mostrarPopup();
    aceptar_btn.setText("Asignar turno");
  }

  private boolean validaSolapamientoConDuracionReal(LocalDate fecha, LocalTime horaInicio,
      int duracionMinutos, Integer idMedico,
      Integer idPaciente, Integer idTurnoExcluir) {

    try {
      ConexionDB objConexion = new ConexionDB();
      LocalTime horaFin = horaInicio.plusMinutes(duracionMinutos);
      String sql = "SELECT t.id, t.hora_inicio, t.tipo_consulta " +
          "FROM turno t " +
          "WHERE t.fecha = ? " +
          "AND t.id != ? " +
          "AND (t.id_personal_medico = ? OR t.id_paciente = ?) " +
          "AND t.estado NOT IN ('CANCELADO', 'AUSENTE')";

      PreparedStatement pstmt = objConexion.EstablecerConexion().prepareStatement(sql);
      pstmt.setDate(1, java.sql.Date.valueOf(fecha));
      pstmt.setInt(2, idTurnoExcluir != null ? idTurnoExcluir : -1);
      pstmt.setInt(3, idMedico);
      pstmt.setInt(4, idPaciente);
      ResultSet rs = pstmt.executeQuery();
      while (rs.next()) {
        LocalTime horaInicioExistente = rs.getTime("hora_inicio").toLocalTime();
        String tipoConsultaExistente = rs.getString("tipo_consulta");

        Integer duracionExistente = tipoConsultaMap.get(tipoConsultaExistente);

        if (duracionExistente == null) {
          duracionExistente = 30;
        }

        LocalTime horaFinExistente = horaInicioExistente.plusMinutes(duracionExistente);
        boolean seSolapan = horaInicio.isBefore(horaFinExistente) &&
            horaFin.isAfter(horaInicioExistente);
        if (seSolapan) {
          return true;
        }
      }

    } catch (SQLException e) {
      e.printStackTrace();
      System.err.println("Error al validar solapamiento: " + e.getMessage());
      return true;
    }

    return false;
  }

  @FXML
  public void asignarTurnoDB() {
    if (validarCampos()) {
      String estado_input = "PENDIENTE";
      try {

        String tipoConsultaSeleccionado = tipo_consulta_input.getValue();
        String medicoSeleccionado = medico_input.getValue();
        String pacienteSeleccionado = paciente_input.getValue();

        Integer idMedico = medicoMap.get(medicoSeleccionado);
        Integer idPaciente = pacienteMap.get(pacienteSeleccionado);

        if (idMedico == null || idPaciente == null || tipoConsultaSeleccionado == null) {
          mostrarError("Seleccione medico, paciente y tipo de consulta");
          return;
        }

        Integer duracion = tipoConsultaMap.get(tipoConsultaSeleccionado);
        if (duracion == null) {
          duracion = 30;
          System.out.println("Advertencia: Tipo de consulta '" + tipoConsultaSeleccionado +
              "' no tiene duracion configurada. Usando " + duracion + " minutos.");
        }
        LocalDate fecha = fecha_input.getValue();
        int hora = hora_input.getValue();
        int minuto = minuto_input.getValue();
        LocalTime horaCompleta = LocalTime.of(hora, minuto);

        boolean haySolapamiento = validaSolapamientoConDuracionReal(
            fecha,
            horaCompleta,
            duracion,
            idMedico,
            idPaciente,
            null);
        if (haySolapamiento) {
          mostrarError("El turno se solapa con otro ya existente.\n" +
              "-El medico ya tiene un turno en ese horario\n" +
              "- O el paciente ya tiene un turno en ese horario\n" +
              "elija otro horario.");
          return;
        }

        Turno nuevoTurno = new Turno();
        nuevoTurno.setFecha(fecha);
        nuevoTurno.setHora(hora);
        nuevoTurno.setMinuto(minuto);
        nuevoTurno.setId_Paciente(idPaciente);
        nuevoTurno.setId_Medico(idMedico);
        nuevoTurno.setTipoConsulta(tipoConsultaSeleccionado);
        nuevoTurno.setEstado(estado_input);

        ConexionDB objConexion = new ConexionDB();
        String sql = "INSERT INTO turno (fecha, hora_inicio, id_personal_medico, " +
            "id_paciente, tipo_consulta, estado) VALUES (?,?,?,?,?,?)";

        PreparedStatement pstmt = objConexion.EstablecerConexion().prepareStatement(sql);
        pstmt.setDate(1, java.sql.Date.valueOf(nuevoTurno.getFechaLocalDate()));
        pstmt.setTime(2, Time.valueOf(horaCompleta));
        pstmt.setInt(3, nuevoTurno.getId_Medico());
        pstmt.setInt(4, nuevoTurno.getId_Paciente());
        pstmt.setString(5, nuevoTurno.getTipoConsulta());
        pstmt.setString(6, nuevoTurno.getEstado());

        pstmt.executeUpdate();

        cerrarPopUp();
        mostrarTurnos();

        if (calendarioContainer.isVisible()) {
          cargarMostrarCalendario();
        }

        mostrarExito("Turno asignado exitosamente");

      } catch (Exception e) {
        mostrarError("Error al asignar turno: " + e.getMessage());
        System.out.println("error: " + e.getMessage());
        e.printStackTrace();
      }
    }
  }

  private void mostrarTurnos() {
    ConexionDB objConexion = new ConexionDB();
    String sql = "SELECT t.fecha," +
        " t.id, " +
        " t.hora_inicio," +
        " t.tipo_consulta," +
        " t.estado, " +
        " t.id_personal_medico, " +
        " t.id_paciente, " +
        "pm.nombre as nombre_medico, pm.apellido as apellido_medico, pm.especialidad as especialidad_medico, " +
        "p.nombre as nombre_paciente, p.apellido as apellido_paciente " +
        "FROM turno t LEFT JOIN personal_medico pm ON t.id_personal_medico = pm.id " +
        " LEFT JOIN paciente p ON t.id_paciente = p.id";
    ObservableList<Turno> turnoList = FXCollections.observableArrayList();
    try {
      Statement stmt = objConexion.EstablecerConexion().createStatement();
      ResultSet rs = stmt.executeQuery(sql);

      while (rs.next()) {
        Turno turno = new Turno();
        turno.setId(rs.getInt("id"));
        java.sql.Date fechaSQL = rs.getDate("fecha");
        turno.setFecha(fechaSQL.toLocalDate());
        LocalTime horaInicio = LocalTime.parse(rs.getString("hora_inicio"));
        turno.setHora(horaInicio.getHour());
        turno.setMinuto(horaInicio.getMinute());
        turno.setTipoConsulta(rs.getString("tipo_consulta"));
        turno.setEstado(rs.getString("estado"));
        turno.setNombre_medico(rs.getString("nombre_medico"));
        turno.setApellido_medico(rs.getString("apellido_medico"));
        turno.setEspecialidad_medico(rs.getString("especialidad_medico"));
        turno.setNombre_paciente(rs.getString("nombre_paciente"));
        turno.setApellido_paciente(rs.getString("apellido_paciente"));
        turno.setId_Medico(rs.getInt("id_personal_medico"));
        turno.setId_Paciente(rs.getInt("id_paciente"));
        turnoList.add(turno);
      }
      turnos_table.setItems(turnoList);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @FXML
  public void reAsigarTurnoDB() {
    if (validarCampos() && turnoSeleccionado != null) {
      try {
        String tipoConsultaSeleccionado = tipo_consulta_input.getValue();
        Integer duracion = tipoConsultaMap.get(tipoConsultaSeleccionado);

        if (duracion == null) {
          duracion = 30; // minutos
        }

        String medicoSeleccionado = medico_input.getValue();
        Integer idMedico = medicoMap.get(medicoSeleccionado);

        String pacienteSeleccionado = paciente_input.getValue();
        Integer idPaciente = pacienteMap.get(pacienteSeleccionado);
        if (idMedico == null || idPaciente == null) {
          mostrarError("Error: No se pudo obtener meedico o paciente");
          return;
        }

        int hora = hora_input.getValue();
        int minuto = minuto_input.getValue();
        LocalTime horaCompleta = LocalTime.of(hora, minuto);

        boolean haySolapamiento = validaSolapamientoConDuracionReal(
            fecha_input.getValue(),
            horaCompleta,
            duracion,
            idMedico,
            idPaciente,
            turnoSeleccionado.getId());

        if (haySolapamiento) {
          mostrarError("El turno se solapa con otro existente. " +
              "Por favor, elija otro horario.");
          return;
        }

        ConexionDB objConexion = new ConexionDB();
        String sql = "UPDATE turno SET fecha = ?, hora_inicio = ?, id_personal_medico = ?, id_paciente = ?, tipo_consulta = ?, estado = ? WHERE id = ?";
        PreparedStatement pstmt = objConexion.EstablecerConexion().prepareStatement(sql);

        pstmt.setDate(1, java.sql.Date.valueOf(fecha_input.getValue()));
        pstmt.setTime(2, Time.valueOf(horaCompleta));
        pstmt.setInt(3, idMedico);
        pstmt.setInt(4, idPaciente);
        pstmt.setString(5, tipoConsultaSeleccionado);

        String estado = estado_consulta_input.getValue().name();
        pstmt.setString(6, estado);

        pstmt.setInt(7, turnoSeleccionado.getId());
        pstmt.executeUpdate();

        cerrarPopUp();
        mostrarTurnos();

        if (calendarioContainer.isVisible()) {
          cargarMostrarCalendario();
        }

        mostrarExito("Turno editado exitosamente");
      } catch (Exception e) {
        mostrarError("Error al editar el turno: " + e.getMessage());
        e.printStackTrace();
      }
    } else {
      mostrarError("Error al editar el turno");
    }
  }

  @FXML
  void eliminarTurno() {
    if (turnoSeleccionado != null) {
      Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
      confirmacion.setTitle("Confirmar elimincion");
      confirmacion.setHeaderText("¿Estas seguro de eliminar este turno?");

      Optional<ButtonType> resultado = confirmacion.showAndWait();

      if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
        try {
          ConexionDB objConexion = new ConexionDB();
          String sql = "DELETE FROM turno WHERE id = ?";
          PreparedStatement pstmt = objConexion.EstablecerConexion().prepareStatement(sql);
          pstmt.setInt(1, turnoSeleccionado.getId());
          pstmt.executeUpdate();

          mostrarTurnos();

          if (calendarioContainer.isVisible()) {
            cargarMostrarCalendario();
          }

          mostrarExito("Turno eliminado exitosamente");
        } catch (Exception e) {
          mostrarError("Error al eliminar el turno: " + e.getMessage());
        }
      }
    } else {
      mostrarError("Seleccione un turno para eliminar");
    }
  }

  private void llenarCamposConDatos() {
    if (turnoSeleccionado == null)
      return;
    // System.out.println(turnoSeleccionado.getId_Paciente());
    fecha_input.setValue(turnoSeleccionado.getFechaLocalDate());
    hora_input.getValueFactory().setValue(turnoSeleccionado.getHora());
    minuto_input.getValueFactory().setValue(turnoSeleccionado.getMinuto());
    tipo_consulta_input.setValue(turnoSeleccionado.getTipoConsulta());

    try {
      estado_consulta_input.setValue(estadoCombobox.valueOf(turnoSeleccionado.getEstado()));
    } catch (IllegalArgumentException e) {
      estado_consulta_input.setValue(estadoCombobox.DISPONIBLE);
    }

    String nombreMedico = medicoMapInverso.get(turnoSeleccionado.getId_Medico());
    if (nombreMedico != null) {
      medico_input.setValue(nombreMedico);
    }

    String nombrePaciente = pacienteMapInverso.get(turnoSeleccionado.getId_Paciente());
    if (nombrePaciente != null) {
      paciente_input.setValue(nombrePaciente);

    }
  }

  public void cargarTiposConsultaComboBox() {
    // en minutos
    tipoConsultaMap.put("Consulta General", 15);
    tipoConsultaMap.put("Primera vez", 20);
    tipoConsultaMap.put("Control", 10);
    tipoConsultaMap.put("Especialista", 15);
    tipoConsultaMap.put("Urgencia", 20);
    consultasList.addAll(tipoConsultaMap.keySet());
  }

  void limpiarCampos() {
    fecha_input.setValue(LocalDate.now());
    hora_input.getValueFactory().setValue(9);
    minuto_input.getValueFactory().setValue(0);
    tipo_consulta_input.setValue("Tipo de consulta...");
    medico_input.setValue("Selecciona un medico...");
    paciente_input.setValue("Selecciona un paciente");
    estado_consulta_input.setValue(null);
  }

  private void selectorTurnos() {
    turnos_table.getSelectionModel().selectedItemProperty().addListener((obs, viejo, nuevo) -> {
      if (nuevo != null) {
        re_agendar_turno_btn.setDisable(false);
        eliminar_turno_btn.setDisable(false);
        this.turnoSeleccionado = nuevo;
      } else {
        re_agendar_turno_btn.setDisable(true);
        eliminar_turno_btn.setDisable(true);
        this.turnoSeleccionado = null;
      }
    });
  }

  @FXML
  public void reAsignarTurnoAction() {
    if (turnoSeleccionado == null) {
      mostrarError("Seleccione un turno para re-agendar");
      return;
    }
    llenarCamposConDatos();
    botonAceptar = tipo.reAsignar;
    paciente_texto.setDisable(false);
    paciente_input.setDisable(true);
    estado_consulta_input.setDisable(false);
    estado_consulta_input.setVisible(true);
    estado_texto.setDisable(false);
    estado_texto.setVisible(true);
    mostrarPopup();
    estado_consulta_input.getItems().setAll(estadoCombobox.values());

    aceptar_btn.setText("Guardar Cambios");
  }

  @FXML
  public void popUpAceptarBtnAction() {
    if (botonAceptar == tipo.reAsignar) {
      if (turnoSeleccionado == null) {
        mostrarError("Seleccione un turno para re-agendar");
        return;
      }
      String estado = turnoSeleccionado.getEstado();
      if (estado != null && estado.equals("ATENDIDO")) {
        mostrarError("Este turno no se puede editar porque ya fue atendido");
        return;
      }
      reAsigarTurnoDB();
    } else if (botonAceptar == tipo.asignar) {
      asignarTurnoDB();
    }
  }

  @FXML
  private void mostrarPopup() {
    popupOverlay.setVisible(true);
  }

  @FXML
  private void cerrarPopUp() {
    popupOverlay.setVisible(false);
    limpiarCampos();
  }

  public Boolean validarCampos() {
    if (fecha_input.getValue() == null) {
      mostrarError("Seleccione una fecha");
      return false;
    }

    if (medico_input.getValue() == null || medico_input.getValue().equals("Selecciona un medico...")) {
      mostrarError("Seleccione un medico");
      return false;
    }

    if (tipo_consulta_input.getValue() == null || tipo_consulta_input.getValue().equals("Tipo de consulta...")) {
      mostrarError("Seleccione un tipo de consulta");
      return false;
    }

    if (botonAceptar == tipo.asignar) {
      if (paciente_input.getValue() == null || paciente_input.getValue().equals("Selecciona un paciente")) {
        mostrarError("Seleccione un paciente");
        return false;
      }
    }

    return true;
  }

  private void cargarMedicosComboBox() {
    ConexionDB objConexion = new ConexionDB();
    String sql = "SELECT id, nombre, apellido, especialidad " +
        "FROM personal_medico " +
        "WHERE activo = true " +
        "ORDER BY nombre, apellido";
    try {
      ObservableList<String> medicosList = FXCollections.observableArrayList();
      Statement stmt = objConexion.EstablecerConexion().createStatement();
      ResultSet rs = stmt.executeQuery(sql);
      while (rs.next()) {
        int id = rs.getInt("id");
        String nombre = rs.getString("nombre");
        String apellido = rs.getString("apellido");
        String especialidad = rs.getString("especialidad");
        String nombreCompleto = nombre + " " + apellido + " - " + especialidad;
        medicosList.add(nombreCompleto);
        medicoMap.put(nombreCompleto, id);
        medicoMapInverso.put(id, nombreCompleto);
      }
      medico_input.setItems(medicosList);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  private void cargarPacientesComboBox() {
    ConexionDB objConexion = new ConexionDB();
    String sql = "SELECT id, nombre, apellido " +
        "FROM paciente " +
        "ORDER BY nombre, apellido";
    try {
      ObservableList<String> pacientesList = FXCollections.observableArrayList();
      Statement stmt = objConexion.EstablecerConexion().createStatement();
      ResultSet rs = stmt.executeQuery(sql);
      while (rs.next()) {
        int id = rs.getInt("id");
        String nombre = rs.getString("nombre");
        String apellido = rs.getString("apellido");
        String nombreCompleto = nombre + " " + apellido;
        pacientesList.add(nombreCompleto);
        pacienteMap.put(nombreCompleto, id);
        pacienteMapInverso.put(id, nombreCompleto);
      }
      paciente_input.setItems(pacientesList);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void iniciarSpinner() {
    hora_input.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 9));
    minuto_input.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));
  }
}