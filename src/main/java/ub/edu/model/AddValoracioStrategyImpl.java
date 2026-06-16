package ub.edu.model;

import java.util.HashMap;
import java.util.Map;



public class AddValoracioStrategyImpl implements AddValoracioStrategyFactory {
    private final Map<String, AddValoracioStrategy> strategies = new HashMap<>();

    public AddValoracioStrategyImpl() {
        strategies.put("ValorLike", new AddValoracioViaLike());
        strategies.put("ValorPunts", new AddValoracioViaPunts());
        strategies.put("ValorEstrelles", new AddValoracioViaEstrelles());
    }

    public AddValoracioStrategy createStrategy(String userChoice) {
        AddValoracioStrategy strategy = strategies.get(userChoice);
        if (strategy == null) {
            throw new IllegalArgumentException("Estrategia no válida");
        }
        return strategy;
    }
}
