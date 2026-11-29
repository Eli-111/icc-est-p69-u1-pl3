package models;

import models.ServicioAfectado;
import java.util.Comparators;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Incidente implements Comparable<Incidente> {

    private final String codigo;
    private final int severidad;
    private final int minutosRestantes;
    private final List<ServicioAfectado> servicios;
    private final LocalDateTime registradoEn;

    public Incidente(String codigo, int severidad, int minutosRestantes,
            List<ServicioAfectado> servicios, LocalDateTime registradoEn) {
        // Objects.requireNonNull(codigo, "codigo");
        // if (!codigo.matches("[A-Za-z0-9-]+") || severidad < 1 || severidad > 4) {
        // throw new IllegalArgumentException("Código o severidad inválidos");
        // }
        this.codigo = codigo;
        this.severidad = severidad;
        this.minutosRestantes = minutosRestantes;
        this.servicios = List.copyOf(servicios);
        // this.registradoEn = Objects.requireNonNull(registradoEn, "registradoEn");
        this.registradoEn = registradoEn;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getSeveridad() {
        return severidad;
    }

    public int getMinutosRestantes() {
        return minutosRestantes;
    }

    public List<ServicioAfectado> getServicios() {
        return servicios;
    }

    public LocalDateTime getRegistradoEn() {
        return registradoEn;
    }

    // COmparator<Incidente> comparator =
    private int cantidadDeServicios() {
        return servicios.size();
    }

    @Override
    public int compareTo(Incidente otro) {
        if (otro == null) {
            throw new NullPointerException("El incidente a comparar no puede ser nulo.");
        }

        Comparator<Incidente> comparador = Comparator
                .comparingInt(Incidente::getSeveridad)
                .thenComparingInt(Incidente::getMinutosRestantes)
                .thenComparing(Comparator.comparingInt((Incidente i) -> i.getServicios().size()).reversed())
                .thenComparing(Comparator.comparingLong((Incidente i) -> {
                    long totalUsuarios = 0L;
                    for (ServicioAfectado servicio : i.getServicios()) {
                        totalUsuarios += servicio.usuariosAfectados();
                    }
                    return totalUsuarios;
                }).reversed())
                .thenComparing(Incidente::getRegistradoEn)
                .thenComparing(Incidente::getCodigo, String.CASE_INSENSITIVE_ORDER);

        return comparador.compare(this, otro);
    }
}