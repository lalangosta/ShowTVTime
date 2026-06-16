package ub.edu.model;

import ub.edu.model.cataleg.GrupInteres;
import ub.edu.model.exceptions.CantBeMemberException;

import java.util.HashMap;

public class AddMemberViaRuleta implements AddMemberStrategy {
    @Override
    public HashMap<String,String> addMember(GrupInteres grup, Persona persona) throws CantBeMemberException {
        return grup.addMemberViaRuleta(persona);
    }
}
