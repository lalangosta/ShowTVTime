package ub.edu.model.cataleg;

import ub.edu.model.Persona;

import java.util.ArrayList;
import java.util.List;


public class ContingutDigital {

    private String titol;
    private String descripcio;

    protected String idioma;
    protected int durada;
    private String estrena;

    private float valoracioImdb;
    private float valoracioPunts;
    private int estrelles;
    private boolean like;

    private List<Tematica> llistaTematiques;

    public ContingutDigital(String titol) {
        this.titol = titol;
        llistaTematiques = new ArrayList<Tematica>();
    }
    public ContingutDigital(String titol, int anyPrimeraEmissio) {
        this.titol = titol;
        this.estrena = Integer.toString(anyPrimeraEmissio);
        llistaTematiques = new ArrayList<Tematica>();
    }
    public ContingutDigital(String titol,int anyPrimeraEmissio,  String descripcio) {
        this.titol = titol;
        this.descripcio = descripcio;
        this.estrena = Integer.toString(anyPrimeraEmissio);
        llistaTematiques = new ArrayList<Tematica>();
    }
    public ContingutDigital(String titol,int anyPrimeraEmissio,  String descripcio, int durada) {
        this.titol = titol;
        this.descripcio = descripcio;
        this.durada = durada;
        this.estrena = Integer.toString(anyPrimeraEmissio);
        llistaTematiques = new ArrayList<Tematica>();
    }
    public ContingutDigital(String titol, String descripcio, String url, int estrena, String idioma, int durada, float valoracio) {
        this.titol = titol;
        this.descripcio = descripcio;
        this.estrena = Integer.toString(estrena);
        this.idioma = idioma;
        this.durada = durada;
        this.valoracioImdb = valoracio;
        llistaTematiques = new ArrayList<Tematica>();
    }



    public String getNom() {
        return titol;
    }

    public void setNom(String titol) {
        this.titol = titol;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    public float getValoracioImdb() {
        return valoracioImdb;
    }

    public List<Tematica> getLlistaTematiques() {
        return llistaTematiques;
    }

    public void setLlistaTematiques(List<Tematica> llistaTematiques) {
        this.llistaTematiques = llistaTematiques;
    }

    public String getIdioma() {
        return idioma;
    }

    public int getDurada() {
        return durada;
    }

    public String getAnyEstrena() {
        return estrena;
    }

    public Object getTitol() { return titol;}

    public void addTematica(String nomTematica)  {
        if ((findTematica(nomTematica)) == null) {
            Tematica t = new Tematica(nomTematica);
            llistaTematiques.add(t);
        }
    }

    private Object findTematica(String nomTematica) {
        for (Tematica t : llistaTematiques) {
            if (t.getNomTematica().equals(nomTematica)) return t;
        }
        return null;
    }
    public void addValoracioViaPunts(Persona persona , String valoracio) {
        try {
            this.valoracioPunts = Float.parseFloat(valoracio);
            persona.addValoradesPunts();
        } catch (NumberFormatException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public void addValoracioViaEstrelles(Persona persona, String estrelles) {
        try {
            this.estrelles = Integer.parseInt(estrelles);
            persona.addValoradesEstrelles();
        } catch (NumberFormatException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public void addValoracioViaLike(Persona persona ,String like) {
        if (like.equals("true")) this.like = true;
        else this.like = false;
        persona.addLikes();
    }
    public float getValoracioPunts() {
        return valoracioPunts;
    }
    public int getEstrelles() {
        return estrelles;
    }
    public boolean getLike() {
        return like;
    }
}
