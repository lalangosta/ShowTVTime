package ub.edu.model;

import java.util.HashMap;
import java.util.Map;

public class AddMemberStrategyImpl implements AddMemberStrategyFactory {
    private final Map<String, AddMemberStrategy> strategies = new HashMap<>();

    public AddMemberStrategyImpl() {
        strategies.put("RULETA", new AddMemberViaRuleta());
        strategies.put("QUIZZ", new AddMemberViaQuizz());
    }

    @Override
    public AddMemberStrategy createStrategy(String userChoice) {
        AddMemberStrategy strategy = strategies.get(userChoice);
        if (strategy == null) {
            throw new IllegalArgumentException("Estrategia no válida");
        }
        return strategy;
    }
}
