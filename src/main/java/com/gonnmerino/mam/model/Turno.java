package com.gonnmerino.mam.model;

import java.time.LocalDate;
import java.time.LocalTime;


public class Turno {
    private int id;
    private String nombre_medico;
    private String apellido_medico;
    private String especialidad_medico;
    private String nombre_paciente;
    private String apellido_paciente;
    private LocalDate fecha;
    private int hora;
    private int minuto;
    private int duracionMinutos;
    private int id_Medico;
    private int id_Paciente;
    private String tipoConsulta;
    private String estado;

    public Turno() {

    }

    public Turno(int id, String nombre_medico, String apellido_medico, String especialidad_medico, String nombre_paciente, String apellido_paciente, LocalDate fecha, int hora, int minuto, int duracionMinutos, int id_Medico, int id_Paciente, String tipoConsulta, String estado) {
        this.id = id;
        this.nombre_medico = nombre_medico;
        this.apellido_medico = apellido_medico;
        this.especialidad_medico = especialidad_medico;
        this.nombre_paciente = nombre_paciente;
        this.apellido_paciente = apellido_paciente;
        this.fecha = fecha;
        this.hora = hora;
        this.minuto = minuto;
        this.duracionMinutos = duracionMinutos;
        this.id_Medico = id_Medico;
        this.id_Paciente = id_Paciente;
        this.tipoConsulta = tipoConsulta;
        this.estado = estado;
    }

    public String getMedicoCompleto() {
        return nombre_medico + " " + apellido_medico + " - " + especialidad_medico;
    }

    public String getPacienteCompleto() {
        return nombre_paciente + " " + apellido_paciente;
    }

    public String getHoraCompleta() {
        return String.format("%02d:%02d", hora, minuto);
    }

    public LocalTime getHoraInicio() {
        return LocalTime.of(hora, minuto);
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.hora = horaInicio.getHour();
        this.minuto = horaInicio.getMinute();
    }

    public String getFecha() {
        return fecha != null ? fecha.toString() : "";
    }

    public LocalDate getFechaLocalDate() {
        return fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre_medico() {
        return nombre_medico;
    }

    public void setNombre_medico(String nombre_medico) {
        this.nombre_medico = nombre_medico;
    }

    public String getApellido_medico() {
        return apellido_medico;
    }

    public void setApellido_medico(String apellido_medico) {
        this.apellido_medico = apellido_medico;
    }

    public String getEspecialidad_medico() {
        return especialidad_medico;
    }

    public void setEspecialidad_medico(String especialidad_medico) {
        this.especialidad_medico = especialidad_medico;
    }

    public String getNombre_paciente() {
        return nombre_paciente;
    }

    public void setNombre_paciente(String nombre_paciente) {
        this.nombre_paciente = nombre_paciente;
    }

    public String getApellido_paciente() {
        return apellido_paciente;
    }

    public void setApellido_paciente(String apellido_paciente) {
        this.apellido_paciente = apellido_paciente;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public int getId_Medico() {
        return id_Medico;
    }

    public void setId_Medico(int id_Medico) {
        this.id_Medico = id_Medico;
    }

    public int getId_Paciente() {
        return id_Paciente;
    }

    public void setId_Paciente(int id_Paciente) {
        this.id_Paciente = id_Paciente;
    }

    public String getTipoConsulta() {
        return tipoConsulta;
    }

    public void setTipoConsulta(String tipoConsulta) {
        this.tipoConsulta = tipoConsulta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
