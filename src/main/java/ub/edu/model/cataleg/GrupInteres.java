package ub.edu.model.cataleg;



import ub.edu.model.Persona;
import ub.edu.model.quizz.Pregunta;
import java.util.*;


public class GrupInteres {

    private List<Tematica> tematiques;
    private List<ContingutDigital> contingutDigitals;

    private String nomGrupInteres;
    private String descripcioGrupInteres;

    private GrupInteresDinamic grupInteresDinamic;

    private String codiAcces;

    public GrupInteres(String nomGrupInteres, String descripcioGrupInteres) {
        this.nomGrupInteres = nomGrupInteres;
        this.descripcioGrupInteres = descripcioGrupInteres;
        tematiques = new ArrayList<Tematica>();
        contingutDigitals = new ArrayList<ContingutDigital>();
        Random random = new Random();
        codiAcces = nomGrupInteres + "2024";
        grupInteresDinamic = new GrupInteresDinamic();
    }

    public String getNom() {
        return nomGrupInteres;
    }
    public void setNomGrup(String nomGrup){
        this.nomGrupInteres = nomGrup;
    }
    public String getDescripcioGrupInteres() {
        return descripcioGrupInteres;
    }

    public List<ContingutDigital> getContingutDigitals() {return contingutDigitals;}
    public void setContingutDigitals(List<ContingutDigital> contingutDigitals) {
        this.contingutDigitals = contingutDigitals;
    }
    public void addTematica(Tematica t) {
        if (tematiques.size() <= 3) {
            tematiques.add(t);
        }
    }

    public void addContingutDigital(ContingutDigital cd) {
        contingutDigitals.add(cd);
    }

    public String getDescripcio() {
        return descripcioGrupInteres;
    }

    public List<String> getSeries() {
        List<Serie> series = new ArrayList<>();
        for (ContingutDigital cd: contingutDigitals) {
            if (cd instanceof Serie) {
                series.add((Serie) cd);
            }
        }
        ArrayList<String> seriesGrup = new ArrayList<>();
        for (Serie serie: series) {
            seriesGrup.add(serie.getNom());
        }
        Collections.sort(seriesGrup);
        return seriesGrup;
    }

    public List<String> getPelicules() {
        List<Pelicula> pelicules = new ArrayList<>();
        for (ContingutDigital cd: contingutDigitals) {
            if (cd instanceof Pelicula) {
                pelicules.add((Pelicula) cd);
            }
        }
        ArrayList<String> peliculesGrup = new ArrayList<>();
        for (Pelicula pelicula: pelicules) {
            peliculesGrup.add(pelicula.getNom());
        }
        Collections.sort(peliculesGrup);
        return peliculesGrup;
    }

    public void setDescripcio(String groupDescriptionCannotBeNull) {
        descripcioGrupInteres = groupDescriptionCannotBeNull;
    }
    public String getCodiAcces() {
        return codiAcces;
    }
    public void addFollower(Persona persona, String data) {
        grupInteresDinamic.addFollower(persona, data);
    }
    public void addMember(Persona persona, String data, int puntuacio) {
        grupInteresDinamic.addMember(persona, data, puntuacio);
    }
    public boolean esMember(String correuPersona) {
        return grupInteresDinamic.esMember(correuPersona);
    }
    public boolean esFollower(String correuPersona) {
        return grupInteresDinamic.esFollower(correuPersona);
    }
    public boolean codiValid(String codiDonat) {
        return codiDonat.equals(codiAcces);
    }
    public HashMap<String,String> addMemberViaRuleta(Persona persona) {
        return grupInteresDinamic.addMemberViaRuleta(persona);
    }

    public HashMap<String,String> addMemberViaQuizz(Persona persona) {
        return grupInteresDinamic.addMemberViaQuizz(persona);
    }

    public void removeFollower(Persona persona) {
        grupInteresDinamic.removeFollower(persona);
    }
    public void removeMember(Persona persona, String data) {
        grupInteresDinamic.removeMember(persona);
        grupInteresDinamic.addFollower(persona, data);
    }
    public void addPregunta(Pregunta pregunta, String categoria){
        grupInteresDinamic.addPregunta(pregunta, categoria);
    }
    public boolean getRespostaPregunta(String resposta){
        return grupInteresDinamic.getRespostaPregunta(resposta);
    }
}

