package models;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public class Incidente implements Comparable<Incidente> {

    // Conserva aquí los atributos, constructores y getters originales de tu plantilla:
    // codigo, severidad, minutosRestantes, servicios, registradoEn
    // getCodigo(), getSeveridad(), getMinutosRestantes(), getServicios(), getRegistradoEn()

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

    @Override
    public String toString() {
        return "%s | severidad=%d | minutos=%d | servicios=%d | fecha=%s"
                .formatted(codigo, severidad, minutosRestantes, servicios.size(), registradoEn);
    }
}