package ub.edu.model;

import ub.edu.model.ED.Parell;
import ub.edu.model.cataleg.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class PerfilPersona extends Subject {
    private ArrayList<Parell<String, LocalDateTime>> watchedHistory;
    private List<Episodi> watchedEpisodes;
    private WatchNext watchNext;
    int valoradesPunts = 0;
    int valoradesEstrelles = 0;
    int likes = 0;

    public PerfilPersona() {
        watchedHistory = new ArrayList<>();
        watchNext = new WatchNext();
        watchedEpisodes = new ArrayList<>();

    }

    /* Metodes - WatchedHistory */

    public List<String> getWatchedHistory() {
        List<String> llista = new ArrayList<>();
        for (Parell<String, LocalDateTime> p : watchedHistory) {
            llista.add(p.getElement1());
        }
        return llista;
    }

    public void addToWatchedHistory(ContingutDigital contingutDigital, String dataString, String tipus) {
        AddToWatchedHistoryStrategyFactory strategyFactory = new AddToWatchedHistoryStrategyFactoryImpl();
        AddToWatchedHistoryStrategy strategy = strategyFactory.createStrategy(tipus);
        strategy.addToWatchedHistory(contingutDigital, dataString, watchedHistory, this, watchedEpisodes);

        this.notifyObservers();
    }

    public List<Episodi> getWatchNext(List <Serie> series) {
        return watchNext.getWatchNext(series, watchedEpisodes);
    }
    public void addValoradesPunts(){
        valoradesPunts++;
    }
    public void addValoradesEstrelles(){
        valoradesEstrelles++;
    }
    public void addLikes(){
        likes++;
    }
}
