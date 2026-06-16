package ub.edu.model;

import ub.edu.model.cataleg.ContingutDigital;

public class AddValoracioViaPunts implements AddValoracioStrategy {
    @Override
    public void addValoracio(ContingutDigital contingutDigital, Persona persona,  String valoracio) {
        contingutDigital.addValoracioViaPunts(persona, valoracio);
    }
}
