package ub.edu.controller;


import ub.edu.model.*;
import ub.edu.resources.ResourcesFacade;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class Controller {
    private ResourcesFacade resourcesFacade;
    private ModelFacade modelFacade;
    private ShowTVTimeCataleg showTVTimeCataleg;
    private ShowTVTimePersones showTVTimePersones;
    private SessionMemory sessionMemory;
    private static Controller uniqueInstance = new Controller(); // Pràctica 3 - Singleton

    private Controller() {
        this.showTVTimeCataleg = new ShowTVTimeCataleg();
        this.showTVTimePersones = new ShowTVTimePersones();

        this.modelFacade = ModelFacade.getInstance(showTVTimeCataleg, showTVTimePersones);
        this.sessionMemory = new SessionMemory();
        resourcesFacade = new ResourcesFacade(showTVTimeCataleg,showTVTimePersones, this.modelFacade);

        resourcesFacade.populateShowTVTimeCataleg();
        resourcesFacade.populateShowTVTimePersones();
        resourcesFacade.populateFollowersMembersGrups(); // TODO: Cal completar aquest mètode
    }

    // Aplicació del patró Singleton
    public static Controller getInstance() {
        return uniqueInstance;
    }

    // Aplicació del patró Observer
    public void registerPerfilPersonaObserver(Observer observer, String correu) {
        try {
            modelFacade.registerPerfilPersonaObserver(observer, correu);
        }
        catch (Exception e) {
            System.out.println(MessagesCAT.translate(e));
        }
    }

    public SessionMemory getSessionMemory() {
        return sessionMemory;
    }

    public String registrePersona(String user, String pass, String nom, String cognoms, String dni) {
        try {
            resourcesFacade.addNewPersona(user, pass, nom, cognoms, dni);
            return MessagesCAT.SuccessfulFindPersona.getMessage();
        } catch (Exception e) {
            return MessagesCAT.translate(e);
        }
    }

    public String loguejarPersona(String username, String password) {
        try {
            modelFacade.loguejarSociStatus(username, password);
            return MessagesCAT.SuccessfulLogin.getMessage();
        } catch (Exception e) {
            return MessagesCAT.translate(e);
        }
    }

   // Llistes de contiguts digitals i detalls concrets
    public List<HashMap<Object, Object>> visualitzarContingutsDigitalsPerNom() {
        return modelFacade.getAllContingutsDigitalsPerNom();
    }

    public boolean esPelicula(String nom) {
        return modelFacade.esPelicula(nom);
    }

    public List<HashMap<Object, Object>> visualitzarPelisPerNom() {
        return showTVTimeCataleg.getAllPeliculesPerNom();
    }

    public HashMap<Object, Object> getDetallsPelicula(String nomContingutAudiovisual) {
        return modelFacade.getDetallsPelicula(nomContingutAudiovisual);
    }

    public List<HashMap<Object, Object>> visualitzarSeriesPerNom() {
        return showTVTimeCataleg.getAllSeriesPerNom();
    }
    public HashMap<Object, Object> getDetallsSerie(String nomContingutAudiovisual) {
        return modelFacade.getDetallsSerie(nomContingutAudiovisual);
    }
    public List<HashMap<Object, Object>> getAllTemporadesDeSerie(String nomSerie) {
        return modelFacade.getAllTemporadesDeSerie(nomSerie);
    }
    public List<HashMap<Object, Object>> getAllEpisodis(String id, Integer idTemp) {
        return modelFacade.getAllEpisodis(id, idTemp);
    }
    public HashMap<Object, Object> getEpisodiDetalls(String idContingutAudiovisual, Integer numTemporada, Integer numEpisodi) {
        return modelFacade.getEpisodiDetalls(idContingutAudiovisual, numTemporada, numEpisodi);
    }
    public List<HashMap<Object, Object>> getAllTematiques() {
        return modelFacade.getAllTematiques();
    }

    // TO-DO Pràctica 4: Mètodes de gestió de la Watched History
    public boolean addToWatchedHistory(String nomContingut, String correuPersona) throws Exception {
        //TO-DO Pràctica 4: cal implementar aquest mètode a modelFacade
        String data = LocalDate.now().toString();
        return modelFacade.addPeliculaToWatchedHistoryList(nomContingut, correuPersona, data);
    }

    // TO-DO Pràctica 4: Mètodes de gestió de la Watched History
    public boolean addSerieToWatchedHistory(String nomSerie, String correuPersona) throws Exception {
        //TO-DO Pràctica 4: cal implementar aquest mètode a modelFacade
        String data = LocalDate.now().toString();
        return modelFacade.addSerieToWatchedHistoryList(nomSerie, correuPersona, data);
    }

    public boolean addTemporadaToWatchedHistory(String nomTemporada, int numTemporada, String correuPersona) throws Exception {
        //TO-DO Pràctica 4: cal implementar aquest mètode a modelFacade
        String data = LocalDate.now().toString();
        return modelFacade.addTemporadaToWatchedHistoryList(nomTemporada, numTemporada, correuPersona, data);
    }

    public boolean addEpisodeToWatchedHistory(String nomEpisodi, int numTemporada, int numEpisodi, String correuPersona) throws Exception {
        //TO-DO Pràctica 4: cal implementar aquest mètode a modelFacade
        String data = LocalDate.now().toString();
        return modelFacade.addEpisodiToWatchedHistoryList(nomEpisodi, numTemporada, numEpisodi, correuPersona, data);
    }

    public List<HashMap<Object, Object>> getWatchedHistory(String correuPersona) {
        try {
            //TO-DO Pràctica 4: cal implementar aquest mètode a modelFacade
            return modelFacade.getWatchedHistory(correuPersona);
        } catch (Exception e) {
            System.out.println(MessagesCAT.translate(e));
            ArrayList<HashMap<Object, Object>> missatge = new ArrayList<>();
            missatge.add(new HashMap<>(Collections.singletonMap("nom", MessagesCAT.translate(e))));
            return missatge;
        }
    }

    public List<HashMap<Object, Object>> getWatchNext( String correuPersona) {
        return modelFacade.getWatchNext(correuPersona);
    }

    // TODO Pràctica 4: Mètodes de gestió de grups
    public List<HashMap<Object, Object>> visualitzarGrupsPerNom() {
        // TODO  Practica 4 : canviar el mètode per a visualitzar tots els grups dels que no s'és follower ni membre
        List<HashMap<Object, Object>> llista = new ArrayList<>();
        try {
            llista = modelFacade.visualitzarGrupsPerNom();
            return llista;
        } catch (Exception e) {
            System.out.println(MessagesCAT.translate(e));
            ArrayList<String> missatge = new ArrayList<>();
            missatge.add(MessagesCAT.translate(e));
            llista.add(new HashMap<>(Collections.singletonMap("nom", missatge)));
            return llista;
        }
    }
    public List<HashMap<Object, Object>> visualitzarFollowingGrupsPerPersona(String correuPersona) {
        // TODO  Practica 4 : obtenir tots els grups dels què la persona és follower.
        try {
            return modelFacade.getFollowingGrupsPerPersona(correuPersona);
        } catch (Exception e) {
            System.out.println(MessagesCAT.translate(e));
            ArrayList<HashMap<Object, Object>> missatge = new ArrayList<>();
            missatge.add(new HashMap<>(Collections.singletonMap("nom", MessagesCAT.translate(e))));
            return missatge;
        }
    }
    public List<HashMap<Object, Object>> visualitzarMemberGrupsPerPersona(String correuPersona) {
        // TODO  Practica 4 : obtenir tots els grups dels què la persona és membre
        try {
            return modelFacade.getMemberGrupsPerPersona(correuPersona);
        } catch (Exception e) {
            System.out.println(MessagesCAT.translate(e));
            ArrayList<HashMap<Object, Object>> missatge = new ArrayList<>();
            missatge.add(new HashMap<>(Collections.singletonMap("nom", MessagesCAT.translate(e))));
            return missatge;
        }
    }

    public String addFollower2Grup(String nomUsuari, String nomGrup) {
        // TODO  Practica 4 : afegir persona com a follower del grup  mitjançant el modelFacade
        String dataString = LocalDate.now().toString();
        try {
            modelFacade.addFollowerGrup(nomUsuari, nomGrup, dataString);
            return MessagesCAT.SuccessfulAddFollowerGrup.getMessage();
        } catch (Exception e) {
            return MessagesCAT.translate(e);
        }
    }

    public String addMember2Grup(String nomUsuari, String nomGrup, int punts) {
        // TODO  Practica 4 : afegir persona com a membre del grup mitjançant el modelFacade
        String dataString = LocalDate.now().toString();
        try {
            modelFacade.addMemberGrup(nomUsuari, nomGrup, punts, dataString);
            return MessagesCAT.SuccessfulAddMemberGrup.getMessage();
        } catch (Exception e) {
            return (MessagesCAT.translate(e));
        }
    }



    // TODO  Pràctica 4: Solicitar accés
    public HashMap<String, String> sollicitarAcces(String tipusAcces, String correuPersona, String nomGrup) {
        try {
            return modelFacade.sollicitarAcces(tipusAcces, correuPersona, nomGrup);
        } catch (Exception e) {
            return (null);
        }
    }

    // TODO OPT Pràctica 4: Validar accés
    public String comprovarAcces(String tipusAcces, String correuPersona, String nomGrup, String dadaAcces) {
        try {
            return modelFacade.comprovarAcces(tipusAcces, correuPersona, nomGrup, dadaAcces);
        } catch (Exception e) {
            return (null);
        }
    }

    public void addGrup2Follower(String correuPersona, String nomGrup) {
        try {
            modelFacade.addGrupFollower(correuPersona, nomGrup);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void addFollower2Member(String correuPersona, String nomGrup) {
        String dataString = LocalDate.now().toString();
        try {
            modelFacade.addFollowerMember(correuPersona, nomGrup, dataString);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public List<HashMap<Object, Object>> getTop10Valoracions(){
        return modelFacade.getTop10Valoracions();
    }
    public void addValoracio(String tipusValoracio, String valoracio, String nom_obra_audiovisual, String correu_persona) {
        try {
            modelFacade.addValoracio(tipusValoracio, valoracio, nom_obra_audiovisual, correu_persona);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public List<HashMap<Object,Object>> getTop10IMDb(){
        return modelFacade.getTop10IMDb();
    }
}
