package ub.edu.model;

import ub.edu.model.cataleg.Episodi;
import ub.edu.model.cataleg.Serie;

import java.util.*;

public class ShowTVTimePersones {

    private CarteraPersones cartera;

    public ShowTVTimePersones(){
        cartera = new CarteraPersones();
    }
    public void setCarteraPersones (List<Persona> llistaC) {
        cartera = new CarteraPersones(llistaC);
    }
    public Persona findPersonaCartera(String string) throws Exception {
        return cartera.find(string);
    }

    public void addPersona(Persona persona) {
        cartera.add(persona);
    }

    public CarteraPersones getCarteraPersones() {
        return cartera;
    }

    public List<String> getWatchedHistory(String correu) {
        Persona persona = cartera.find(correu);
        return persona.getWatchedHistory();
    }

    public List<String> getWatchNext(String correu, List<Serie> series) {
        Persona persona = cartera.find(correu);
        List<Episodi> llista = persona.getWatchNext(series);

        List<String> watchNext = new ArrayList<>();
        for (Episodi e : llista) {
            watchNext.add(e.getNom());
        }

        return watchNext;
    }
}
