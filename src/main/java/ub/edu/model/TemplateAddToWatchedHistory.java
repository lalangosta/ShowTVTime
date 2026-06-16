package ub.edu.model;

import ub.edu.model.ED.Parell;
import ub.edu.model.cataleg.ContingutDigital;
import ub.edu.model.cataleg.Episodi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

abstract public class TemplateAddToWatchedHistory implements AddToWatchedHistoryStrategy {
    public final void addToWatchedHistory(ContingutDigital contingutDigital, String dataString, ArrayList<Parell<String, LocalDateTime>> watchedHistory, PerfilPersona perfilPersona, List<Episodi> watchedEpisodes) {
        LocalDateTime data = obtenirData(dataString);
        boolean existeix = existeixAWatchedHistory(contingutDigital, watchedHistory);

        if (!existeix) {
            afegirAWatchedHistory(contingutDigital, data, watchedHistory, watchedEpisodes);
            ordenarWatchedHistory(watchedHistory);
            accionsExtra(contingutDigital, dataString, perfilPersona, watchedEpisodes);
        }
    }

    // Passos a seguir a totes les subclasses
    protected LocalDateTime obtenirData(String dataString) {
        LocalDateTime data;
        try {
            // Si la data prove de la base de dades
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            data = LocalDateTime.parse(dataString, formatter);
        }
        catch (Exception e) {
            // Si la data prove de donar-li al botó d'afegir a la watchesHistory
            DateTimeFormatter formateadorFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate localDate = LocalDate.parse(dataString, formateadorFecha);

            LocalTime horaActual = LocalTime.now();
            data = LocalDateTime.of(localDate, horaActual);
        }
        return data;
    }

    protected boolean existeixAWatchedHistory(ContingutDigital contingutDigital, ArrayList<Parell<String, LocalDateTime>> watchedHistory) {
        return watchedHistory.stream().anyMatch(parell -> parell.getElement1().equals(contingutDigital.getNom()));
    }

    protected void ordenarWatchedHistory(ArrayList<Parell<String, LocalDateTime>> watchedHistory) {
        Collections.sort(watchedHistory, new Comparator<Parell<String, LocalDateTime>>() {
            @Override
            public int compare(Parell<String, LocalDateTime> o1, Parell<String, LocalDateTime> o2) {
                return o2.getElement2().compareTo(o1.getElement2());
            }
        });
    }

    protected void afegirAWatchedHistory(ContingutDigital contingutDigital, LocalDateTime data, ArrayList<Parell<String, LocalDateTime>> watchedHistory, List<Episodi> watchedEpisodes) {
        watchedHistory.add(new Parell<>(contingutDigital.getNom(), data));
    }

    // Passos que les subclasses han de sobreescriure
    abstract public void accionsExtra(ContingutDigital contingutDigital, String dataString, PerfilPersona perfilPersona, List<Episodi> watchedEpisodes);
}
