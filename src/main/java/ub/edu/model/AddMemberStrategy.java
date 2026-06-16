package ub.edu.model;

import ub.edu.model.cataleg.GrupInteres;
import ub.edu.model.exceptions.CantBeMemberException;

import java.util.HashMap;

public interface AddMemberStrategy {
    HashMap<String,String> addMember (GrupInteres grup, Persona persona) throws CantBeMemberException;
}

