package controllers;

import java.util.List;
import java.util.Objects;
import models.Incidente;

public class IncidenteController {

    public List<Incidente> sort(List<Incidente> incidentes) {
        Objects.requireNonNull(incidentes, "La lista de incidentes no puede ser nula.");
        incidentes.sort(null);
        return incidentes;
    }

    public int busquedaBinaria(List<Incidente> incidentes, Incidente objetivo) {
        Objects.requireNonNull(incidentes, "La lista de incidentes no puede ser nula.");
        Objects.requireNonNull(objetivo, "El incidente objetivo no puede ser nulo.");

        int low = 0;
        int high = incidentes.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int com = incidentes.get(mid).compareTo(objetivo);

            if (com == 0) {
                return mid;
            } else if (com > 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return -1;
    }
}