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

public class AddToWatchedHistoryPelicula extends TemplateAddToWatchedHistory {
    @Override
    public void accionsExtra(ContingutDigital contingutDigital, String dataString, PerfilPersona perfilPersona, List<Episodi> watchedEpisodes) {
        // No hi ha accions extra
    }
}
