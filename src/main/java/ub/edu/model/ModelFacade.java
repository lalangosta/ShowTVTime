package ub.edu.model;

import ub.edu.model.cataleg.*;
import ub.edu.model.exceptions.*;
import java.util.*;

public class ModelFacade {
    private ShowTVTimeCataleg showTVTimeCataleg;
    private ShowTVTimePersones showTVTimePersones;
    private static ModelFacade uniqueInstance;

    private ModelFacade(ShowTVTimeCataleg showCataleg, ShowTVTimePersones showPersones) {
        this.showTVTimeCataleg = showCataleg;
        this.showTVTimePersones = showPersones;
    }

    public static ModelFacade getInstance(ShowTVTimeCataleg showCataleg, ShowTVTimePersones showPersones) {
        if (uniqueInstance == null) {
            uniqueInstance = new ModelFacade(showCataleg, showPersones);
        }
        return uniqueInstance;
    }

    // Mètodes de login
    public void loguejarSociStatus(String correu, String password) throws Exception{
        Persona persona = showTVTimePersones.findPersonaCartera(correu);
        if (persona == null) {
            throw new PersonaNotFoundException();
        }
        if (!persona.getPwd().equals(password)) {
            throw new WrongPasswordException();
        }
    }

    // Mètodes de llistes de continguts
    public List<HashMap<Object, Object>> getAllTematiques()  {
        List<Tematica> l = showTVTimeCataleg.getAllTematiques();
        List<HashMap<Object, Object>> tematiquesDisponibles = new ArrayList<>();
        int i;
        i = 0;
        for (Tematica t : l) {
            HashMap<Object, Object> hashMap = new HashMap<>();
            hashMap.put("id", i++);
            hashMap.put("nom", t.getNomTematica());
            tematiquesDisponibles.add(hashMap);
        }
        return tematiquesDisponibles;
    }

    public List<HashMap<Object, Object>> getAllContingutsDigitalsPerNom() {
        List<HashMap<Object, Object>> contingutsDisponibles = new ArrayList<>();
        Integer id = 0;
        for (ContingutDigital c : showTVTimeCataleg.getAllContingutsDigitals()) {
            HashMap<Object, Object> atributContingut = new HashMap<>();
            atributContingut.put("id", id++);
            String nom = c.getNom();
            atributContingut.put("nom", nom);
            contingutsDisponibles.add(atributContingut);
        }
        return contingutsDisponibles;
    }

    public List<HashMap<Object, Object>> getAllTemporadesDeSerie(String id) {
        List<HashMap<Object, Object>> temporadesDisponibles = new ArrayList<>();
        Serie s = showTVTimeCataleg.findSerie(id);
        for (Temporada t : s.getTemporades()) {
            HashMap<Object, Object> atributTemporada = new HashMap<>();
            atributTemporada.put("numTemporada", t.getNumTemporada());
            temporadesDisponibles.add(atributTemporada);
        }
        return temporadesDisponibles;
    }

    public HashMap<Object, Object> getDetallsSerie(String idContingutAudiovisual) {
        HashMap<Object, Object> atributsSerie = new HashMap<>();
        Serie s = showTVTimeCataleg.findSerie(idContingutAudiovisual);
        atributsSerie.put("imatge", s.getImatgeUrl());
        atributsSerie.put("nom", s.getNom());
        atributsSerie.put("descripcio", s.getDescripcio());
        atributsSerie.put("dataAnyPrimeraEmissio", s.getAnyEstrena());
        atributsSerie.put("idioma", s.getIdioma());
        atributsSerie.put("durada", s.getDurada());

        return atributsSerie;
    }

    public HashMap<Object, Object> getDetallsPelicula(String idContingutAudiovisual) {
        HashMap<Object, Object> atributsPelicula = new HashMap<>();
        Pelicula p = showTVTimeCataleg.findPelicula(idContingutAudiovisual);
        atributsPelicula.put("imatge", p.getURL());
        atributsPelicula.put("nom", p.getNom());
        atributsPelicula.put("descripcio", p.getDescripcio());
        atributsPelicula.put("dataAnyPrimeraEmissio", p.getAnyEstrena());
        atributsPelicula.put("idioma", p.getIdioma());
        atributsPelicula.put("durada", p.getDurada());

        return atributsPelicula;
    }

    public List<HashMap<Object, Object>> getAllEpisodis(String idSerie, int idTemporada) {
        List<HashMap<Object, Object>> episodisDisponibles = new ArrayList<>();
        Serie s = showTVTimeCataleg.findSerie(idSerie);
        Temporada t = s.findTemporada(idTemporada);
        for (Episodi e : t.getEpisodis()) {
            HashMap<Object, Object> atributEpisodi = new HashMap<>();
            atributEpisodi.put("numEpisodi", e.getNumEpisodi());
            episodisDisponibles.add(atributEpisodi);
        }
        return episodisDisponibles;
    }

    public HashMap<Object, Object> getEpisodiDetalls(String idContingutAudiovisual, Integer numTemporada, Integer numEpisodi) {
        HashMap<Object, Object> atributsEpisodi = new HashMap<>();
        Serie s = showTVTimeCataleg.findSerie(idContingutAudiovisual);
        Temporada t = s.findTemporada(numTemporada);
        Episodi e = t.findEpisodi(numEpisodi);
        atributsEpisodi.put("nom", e.getNom());
        atributsEpisodi.put("descripcio", e.getDescripcio());
        atributsEpisodi.put("durada", e.getDurada());
        atributsEpisodi.put("valoracio", e.getValoracioInicial());
        atributsEpisodi.put("imatge", e.getUrl());
        atributsEpisodi.put("numTemporada", e.getNumTemporada());
        atributsEpisodi.put("numEpisodi", e.getNumEpisodi());
        atributsEpisodi.put("nomSerie", e.getNomSerie());
        atributsEpisodi.put("anyEstrena", e.getAnyEstrena());
        atributsEpisodi.put("url", e.getUrl());
        return atributsEpisodi;
    }

    public boolean esPelicula(String nomContingut) {
        return showTVTimeCataleg.esPelicula(nomContingut);
    }

    // Mètodes de WatchedHistory

    public boolean addPeliculaToWatchedHistoryList(String nomContingut, String correu, String data) throws Exception {
        // TODO: Pràctica 4: Cal afegir el contingut nomContingut a la WatchedHistory del client amb correu correu
        System.out.println("Model Facade: addToWatchedHistoryList -> nomContingut: " + nomContingut + " correu: " + correu);

        Persona persona = showTVTimePersones.findPersonaCartera(correu);
        Pelicula contingut = showTVTimeCataleg.findPelicula(nomContingut);

        persona.addToWatchedHistory(contingut, data, "Pelicula");

        return true;
    }

    public boolean addSerieToWatchedHistoryList(String nomContingut, String correu, String data) throws Exception {
        // TODO: Pràctica 4: Cal afegir el contingut nomContingut a la WatchedHistory del client amb correu correu
        System.out.println("Model Facade: addToWatchedHistoryList -> nomContingut: " + nomContingut + " correu: " + correu);

        Persona persona = showTVTimePersones.findPersonaCartera(correu);
        Serie contingut = showTVTimeCataleg.findSerie(nomContingut);

        persona.addToWatchedHistory(contingut, data, "Serie");

        return true;
    }

    public boolean addTemporadaToWatchedHistoryList(String nomContingut, int numTemporada, String correu, String data) throws Exception {
        // TODO: Pràctica 4: Cal afegir el contingut nomContingut a la WatchedHistory del client amb correu correu
        System.out.println("Model Facade: addTemporadaToWatchedHistoryList -> nomContingut: " + nomContingut + " correu: " + correu);

        Persona persona = showTVTimePersones.findPersonaCartera(correu);
        Temporada contingut = showTVTimeCataleg.findTemporada(nomContingut, numTemporada);

        persona.addToWatchedHistory(contingut, data, "Temporada");

        return true;
    }

    public boolean addEpisodiToWatchedHistoryList(String nomContingut, int numTemporada, int numEpisodi, String correu, String data) throws Exception {
        // TODO: Pràctica 4: Cal afegir el contingut nomContingut a la WatchedHistory del client amb correu correu
        System.out.println("Model Facade: addEpisodiToWatchedHistoryList -> nomContingut: " + nomContingut + " correu: " + correu);

        Persona persona = showTVTimePersones.findPersonaCartera(correu);
        Episodi contingut = showTVTimeCataleg.findEpisodi(nomContingut, numTemporada, numEpisodi);

        persona.addToWatchedHistory(contingut, data, "Episodi");

        return true;
    }

    public List<HashMap<Object, Object>> getWatchedHistory(String correu) {
        List<HashMap<Object, Object>> wishList = new ArrayList<>();
        // TO-DO: Pràctica 4: Cal retornar els continguts de la watchedHistory del client amb correu correu
        System.out.println("Model Facade: getWatchedHistory -> correu: " + correu );

        List<String> llista = showTVTimePersones.getWatchedHistory(correu);
        for (String element : llista) {
            HashMap<Object, Object> contingut = new HashMap<>();
            contingut.put("nom", element);
            wishList.add(contingut);
        }
        return wishList;
    }


    public List<HashMap<Object, Object>> getWatchNext(String correu) {
        List<HashMap<Object, Object>> contingutsTop = new ArrayList<>();
        // TO-DO: Pràctica 4: Cal retornar els continguts de la WatchNext List
        System.out.println("Model Facade: getWatchNext -> tipusContingut ");

        List<String> llista = showTVTimePersones.getWatchNext(correu, showTVTimeCataleg.getAllSeries());
        for (String element : llista) {
            HashMap<Object, Object> contingut = new HashMap<>();
            contingut.put("nom", element);
            contingutsTop.add(contingut);
        }

        return contingutsTop;
    }

    // Mètodes relatius a grups

    public List<HashMap<Object, Object>> visualitzarGrupsPerNom() throws Exception {
        Iterable<String> list = showTVTimeCataleg.visualitzarGrupsPerNom();
        List<HashMap<Object, Object>> grupsDisponibles = new ArrayList<>();
        int i;
        i = 0;
        for (String g : list) {
            HashMap<Object, Object> hashMap = new HashMap<>();
            hashMap.put("id", i++);
            hashMap.put("nom", g);
            grupsDisponibles.add(hashMap);
        }
        return grupsDisponibles;
    }
    public List<HashMap<Object, Object>> visualitzarGrupsPerNomNoFollowNoMember(String correuPersona){
        List<HashMap<Object, Object>> grupsDisponibles = new ArrayList<>();
        // TODO Pràctica 4: Cal  obtenir els grups en els què l'usuari no es ni follower ni membre
        // Per a cada grup cal omplir la hashMap que espera la vista

        List<GrupInteres> llistaGrups = showTVTimeCataleg.getAllGrupsInteres();
        int i = 0;
        for (GrupInteres g : llistaGrups) {
            if(!g.esFollower(correuPersona) && !g.esMember(correuPersona)){
                HashMap<Object, Object> hashMap = new HashMap<>();
                hashMap.put("id", i++);
                hashMap.put("nom", g.getNom());
                grupsDisponibles.add(hashMap);
            }
        }
        return grupsDisponibles;
    }

    // TODO Pràctica 4: Cal afegir un mètode per poder obtenir els grups en els què l'usuari no es ni follower ni membre
    public List<HashMap<Object, Object>> getFollowingGrupsPerPersona(String correuPersona)  throws Exception {

        System.out.println("Model Facade: getFollowingGrupsPerPersona -> correuPersona: " + correuPersona);
        // TODO Pràctica 4: Cal  obtenir els grups que segueix la persona amb correu "correuPersona"
        // Per a cada grup cal omplir la hashMap que espera la vista

        List<HashMap<Object, Object>> grupsDisponibles = new ArrayList<>();
        // TODO: Cal que omplis list amb llista de grups que segueix la persona
        // List<GrupInteres> list;
        //for (GrupInteres g : list) {
        //  HashMap<Object, Object> hashMap = new HashMap<>();
        //  hashMap.put("id", i++);
        //   hashMap.put("nom", g.getNom());
        //   grupsDisponibles.add(hashMap);
        //}

        List<GrupInteres> llistaGrups = showTVTimeCataleg.getAllGrupsInteres();
        int i = 0;
        for (GrupInteres g : llistaGrups) {
            if(g.esFollower(correuPersona)){
                HashMap<Object, Object> hashMap = new HashMap<>();
                hashMap.put("id", i++);
                hashMap.put("nom", g.getNom());
                grupsDisponibles.add(hashMap);

            }
        }
        return grupsDisponibles;
    }

    public List<HashMap<Object, Object>> getMemberGrupsPerPersona(String correuPersona) {
        // TODO Pràctica 4: Cal  obtenir els grups dels què és membre la persona amb correu "correuPersona"
        // Per a cada grup cal omplir la hashMap que espera la vista

        List<HashMap<Object, Object>> grupsDisponibles = new ArrayList<>();
        // TODO: Cal que omplis list amb llista de grups dels què és membre la persona
        // List<GrupInteres> list;
        //for (GrupInteres g : list) {
        //  HashMap<Object, Object> hashMap = new HashMap<>();
        //  hashMap.put("id", i++);
        //   hashMap.put("nom", g.getNom());
        //   grupsDisponibles.add(hashMap);
        //}
        List<GrupInteres> llistaGrups = showTVTimeCataleg.getAllGrupsInteres();
        int i = 0;
        for (GrupInteres g : llistaGrups) {
            if(g.esMember(correuPersona)){
                HashMap<Object, Object> hashMap = new HashMap<>();
                hashMap.put("id", i++);
                hashMap.put("nom", g.getNom());
                grupsDisponibles.add(hashMap);
            }
        }

        return grupsDisponibles;
    }

    public void addFollowerGrup(String nomUsuari, String nomGrup, String dataString) throws Exception {
        //Cal buscar la persona i el grup i despres cridar a afegir follower
        Persona persona = showTVTimePersones.findPersonaCartera(nomUsuari);
        GrupInteres grup = showTVTimeCataleg.findGrupInteres(nomGrup);
        // TODO Pràctica 4: Cal afegir l'usuari "persona" com a follower del grup "grup"

        grup.addFollower(persona, dataString);
        persona.notifyObservers();
    }

    public void addMemberGrup(String nomUsuari, String nomGrup, int punts, String dataString) throws Exception {
        //Cal buscar la persona i el grup i despres cridar a afegir member de showTVTimeGrups
        Persona persona = showTVTimePersones.findPersonaCartera(nomUsuari);
        GrupInteres grup = showTVTimeCataleg.findGrupInteres(nomGrup);
        // TODO Pràctica 4: Cal afegir l'usuari "persona" com a membre del grup "grup"

        grup.addMember(persona, dataString, punts);
        persona.notifyObservers();
    }

    public void addGrupFollower(String correuPersona, String nomGrup) throws Exception{

        Persona persona = showTVTimePersones.findPersonaCartera(correuPersona);
        GrupInteres grup = showTVTimeCataleg.findGrupInteres(nomGrup);
        grup.removeFollower(persona);
        persona.notifyObservers();
    }
    public void addFollowerMember(String correuPersona, String nomGrup, String dataString) throws Exception{

        Persona persona = showTVTimePersones.findPersonaCartera(correuPersona);
        GrupInteres grup = showTVTimeCataleg.findGrupInteres(nomGrup);
        grup.removeMember(persona, dataString);
        persona.notifyObservers();
    }


    public HashMap<String, String> sollicitarAcces(String tipusAcces, String correuPersona, String nomGrup) throws Exception{
        Persona persona = showTVTimePersones.findPersonaCartera(correuPersona);
        GrupInteres grup = showTVTimeCataleg.findGrupInteres(nomGrup);
        // TODO Pràctica 4: Cal sol.licitar accés l'usuari "persona" com a membre del grup "grup" segons el tipusAcces
        // TODO Cal retornar a la hash per exemple, amb la clau "tirada" el resultat de la tirada
        // TODO OPT mirar el que cal retornar en el cas de l'accès per Quizz a la classe EscenaTriviaJoc.java

        AddMemberStrategyFactory strategyFactory = new AddMemberStrategyImpl();
        AddMemberStrategy strategy = strategyFactory.createStrategy(tipusAcces);
        HashMap<String, String> tirada = strategy.addMember(grup, persona);
        return tirada;
    }
    public String comprovarAcces(String tipusAcces, String correuPersona, String nomGrup, String dadaAcces) throws Exception{

        Persona persona = showTVTimePersones.findPersonaCartera(correuPersona);
        GrupInteres grup = showTVTimeCataleg.findGrupInteres(nomGrup);
        // TODO Pràctica 4: comprova accés al grup segons el tipus d'acces
        // TODO Cal retornar al String si es "MEMBRE" o no
        if (tipusAcces.equals("RULETA")) {
            if (dadaAcces.equals("MEMBER")) {
                if (!grup.esMember(correuPersona)) {
                    return "MEMBER";
                } else {
                    return "NOT_MEMBER";
                }
            } else if (dadaAcces.equals("FOLLOWER")) {
                if (!grup.esFollower(correuPersona)) {
                    return "FOLLOWER";
                } else {
                    return "NOT_FOLLOWER";
                }
            }
        } else if (tipusAcces.equals("CODI")) {
            if (grup.codiValid(dadaAcces)) {
                if (!grup.esMember(correuPersona)) {
                    return "MEMBER";
                } else {
                    return "NOT_MEMBER";
                }
            } else {
                return "NOT_VALID_CODE";
            }
        } else if (tipusAcces.equals("QUIZZ")){
            if (grup.getRespostaPregunta(dadaAcces)) {
                if (!grup.esMember(correuPersona)) {
                    return "MEMBER";
                }
            }
        }
        return "NOT_MEMBER";
    }



    // TODO OPT: Pràctica 4: Mètodes per valorar



    // Mètodes de filtres per pel·lícules o sèries
    public List<HashMap<Object, Object>> getAllPelicules() {
        List<HashMap<Object, Object>> contingutsDisponibles = new ArrayList<>();
        int id = 0;
        for (Pelicula c : showTVTimeCataleg.getAllPelicules()) {
            HashMap<Object, Object> atributContingut = new HashMap<>();
            atributContingut.put("id", id++);
            String nom = c.getNom();
            atributContingut.put("nom", nom);
            contingutsDisponibles.add(atributContingut);
        }

        return contingutsDisponibles;
    }

    public List<HashMap<Object, Object>> getAllSeries() {
        List<HashMap<Object, Object>> contingutsDisponibles = new ArrayList<>();
        int id = 0;
        for (Serie c : showTVTimeCataleg.getAllSeries()) {
            HashMap<Object, Object> atributContingut = new HashMap<>();
            atributContingut.put("id", id++);
            String nom = c.getNom();
            atributContingut.put("nom", nom);
            contingutsDisponibles.add(atributContingut);
        }

        return contingutsDisponibles;
    }

    // Pel patro observer
    public void registerPerfilPersonaObserver(Observer observer, String correu) throws Exception {
        showTVTimePersones.findPersonaCartera(correu).registerPerfilObserver(observer);
    }
    public List<HashMap<Object,Object>> getTop10Valoracions(){
        List<HashMap<Object, Object>> topValoracionsList = new ArrayList<>();
        List<ContingutDigital> topValoracionsContingut = showTVTimeCataleg.getTopValoracions();


        int i = 0;
        for (ContingutDigital c : topValoracionsContingut) {
            HashMap<Object, Object> atributContingut = new HashMap<>();
            atributContingut.put("id", i++);
            atributContingut.put("nom", c.getNom());
            atributContingut.put("valor", c.getValoracioPunts());
            topValoracionsList.add(atributContingut);
            if(i == 10) break;
        }
        return topValoracionsList;
    }
    public void addValoracio(String tipusValoracio, String valoracio, String nomContingut, String correuPersona) throws Exception {

        Persona persona = showTVTimePersones.findPersonaCartera(correuPersona);
        ContingutDigital contingut = showTVTimeCataleg.findContingutDigital(nomContingut);

        if (contingut == null){
            System.out.println("Episodi nul");
        }

        AddValoracioStrategyFactory strategyFactory = new AddValoracioStrategyImpl();
        AddValoracioStrategy strategy = strategyFactory.createStrategy(tipusValoracio);
        strategy.addValoracio(contingut, persona, valoracio);
        persona.notifyObservers();
    }
    public List<HashMap<Object, Object>> getTop10IMDb() {
        List<HashMap<Object, Object>> topValoracionsList = new ArrayList<>();
        List<ContingutDigital> topValoracionsContingut = showTVTimeCataleg.getTopValoracionsIMDb();

        int i = 0;
        for (ContingutDigital c : topValoracionsContingut) {
            HashMap<Object, Object> atributContingut = new HashMap<>();
            atributContingut.put("id", i++);
            atributContingut.put("nom", c.getNom());
            atributContingut.put("valor", c.getValoracioPunts());
            topValoracionsList.add(atributContingut);
            if (i == 10) break;
        }
        return topValoracionsList;
    }
}
