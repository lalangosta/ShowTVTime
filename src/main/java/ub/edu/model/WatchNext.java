package ub.edu.model;

import ub.edu.model.cataleg.Episodi;
import ub.edu.model.cataleg.Serie;
import ub.edu.model.cataleg.Temporada;

import java.util.ArrayList;
import java.util.List;

public class WatchNext {
    List<Episodi> watchNext;

    public WatchNext() {
        watchNext = new ArrayList<>();
    }

    public List<Episodi> getWatchNext(List <Serie> series, List<Episodi> watchedEpisodes) {
        watchNext.clear();
        for (Episodi e : watchedEpisodes) {
            String s = e.getNomSerie();
            for (Serie serie : series) {
                if (serie.getTitol().equals(s)) {
                    // Primer cas: el següent episodi és de la mateixa temporada
                    Temporada t = serie.findTemporada(e.getNumTemporada());
                    Episodi nextEpisodi = t.findEpisodi(e.getNumEpisodi() + 1);
                    Temporada nextTemporada = serie.findTemporada(e.getNumTemporada() + 1);
                    if (nextEpisodi != null){
                        if (!watchedEpisodes.contains(nextEpisodi) && !watchNext.contains(nextEpisodi)) {
                            watchNext.add(nextEpisodi);
                        }
                    }

                    // Segon cas: el següent episodi és el primer de la temporada següent
                    else if (nextTemporada != null) {
                        Episodi firstEpisodi = nextTemporada.findEpisodi(1);
                        if (firstEpisodi != null && !watchedEpisodes.contains(firstEpisodi) && !watchNext.contains(firstEpisodi)) {
                            watchNext.add(firstEpisodi);
                        }
                    }


                }
            }
        }
        return watchNext;
    }
}
