package ub.edu.model;

import ub.edu.model.cataleg.GrupInteres;

import java.util.HashMap;

public class AddMemberViaQuizz implements AddMemberStrategy {
    @Override
    public HashMap<String,String> addMember(GrupInteres grup, Persona persona) {
        return grup.addMemberViaQuizz(persona);
    }
}
