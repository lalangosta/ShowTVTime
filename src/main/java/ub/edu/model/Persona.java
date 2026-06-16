package ub.edu.model;

import ub.edu.model.cataleg.*;

import java.util.List;

public class Persona {

    private String pwd;
    private String nom;
    private String nompropi;
    private String cognoms;
    private String dni;
    PerfilPersona perfil;

    public Persona(String nom, String pwd) {
        this.pwd = pwd;
        this.nom = nom;
        this.perfil = new PerfilPersona();
    }

    public Persona(String correu, String nom, String cognoms, String dni, String password) {
        this.nom = correu;
        this.nompropi = nom;
        this.cognoms = cognoms;
        this.dni = dni;
        this.pwd = password;
    }

    public String getPwd() {
        return pwd;
    }

    public String getName() {
        return nom;
    }

    public void setName(String nom) {
        this.nom = nom;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    /* Metodes - WatchedHistory */

    public void addToWatchedHistory(ContingutDigital contingutDigital, String data, String tipus) {
        perfil.addToWatchedHistory(contingutDigital, data, tipus);
    }

    public List<String> getWatchedHistory() {
        return perfil.getWatchedHistory();
    }

    public List<Episodi> getWatchNext(List<Serie> series) {
        return perfil.getWatchNext(series);
    }

    // Pel patro observer
    public void registerPerfilObserver(Observer observer) {
        perfil.registerObserver(observer);
    }

    public void notifyObservers() {
        perfil.notifyObservers();
    }

    public void addValoradesPunts(){
        perfil.addValoradesPunts();
    }
    public void addValoradesEstrelles(){
        perfil.addValoradesEstrelles();
    }
    public void addLikes(){
        perfil.addLikes();
    }
}
