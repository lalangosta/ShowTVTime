package ub.edu.model;

import java.util.HashMap;
import java.util.Map;

public class AddToWatchedHistoryStrategyFactoryImpl implements AddToWatchedHistoryStrategyFactory {
    private final Map<String, AddToWatchedHistoryStrategy> strategies = new HashMap<>();

    public AddToWatchedHistoryStrategyFactoryImpl() {
        strategies.put("Episodi", new AddToWatchedHistoryEpisodi());
        strategies.put("Temporada", new AddToWatchedHistoryTemporada());
        strategies.put("Serie", new AddToWatchedHistorySerie());
        strategies.put("Pelicula", new AddToWatchedHistoryPelicula());
    }

    @Override
    public AddToWatchedHistoryStrategy createStrategy(String choice) {
        AddToWatchedHistoryStrategy strategy = strategies.get(choice);
        if (strategy == null) {
            throw new IllegalArgumentException("Estrategia no válida");
        }
        return strategy;
    }
}
