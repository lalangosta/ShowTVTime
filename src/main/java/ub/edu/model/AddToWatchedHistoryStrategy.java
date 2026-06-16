package ub.edu.model;

import ub.edu.model.ED.Parell;
import ub.edu.model.cataleg.ContingutDigital;
import ub.edu.model.cataleg.Episodi;
import ub.edu.model.cataleg.Temporada;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public interface AddToWatchedHistoryStrategy {
    void addToWatchedHistory(ContingutDigital contingutDigital, String dataString, ArrayList<Parell<String, LocalDateTime>> watchedHistory, PerfilPersona perfilPersona, List<Episodi> watchedEpisodes);
}
