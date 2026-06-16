package ub.edu.model.cataleg;

import ub.edu.model.ED.Parell;
import ub.edu.model.ED.Trio;
import ub.edu.model.Persona;
import ub.edu.model.exceptions.CantBeMemberException;
import ub.edu.model.quizz.Pregunta;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class GrupInteresDinamic {

    public static final int puntuacioMinimaGrup = 55;

    private List<Parell<Persona, LocalDateTime>> llistaFollowers;
    private List<Trio<Persona, LocalDateTime, String>> llistaMembers;
    private Parell<Pregunta, String> pregunta;


    public GrupInteresDinamic() {
        this.llistaFollowers = new ArrayList<>();
        this.llistaMembers = new ArrayList<>();
    }

    public void addFollower(Persona p, String dataString) {
        LocalDateTime data;

        try {
            // Si la data prove de la base de dades
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            data = LocalDateTime.parse(dataString, formatter);
        }
        catch (Exception e) {
            // Si la data prove de donar-li al botó
            DateTimeFormatter formateadorFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate localDate = LocalDate.parse(dataString, formateadorFecha);
            data = localDate.atStartOfDay(); // Convertir a LocalDateTime
        }
        if (!llistaFollowers.contains(new Parell<>(p, data))) {
            llistaFollowers.add(new Parell<>(p , data));
        }
    }

    public void addMember(Persona p, String dataString, int puntuacio) {

        LocalDateTime data;

        try {
            // Si la data prove de la base de dades
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            data = LocalDateTime.parse(dataString, formatter);
        }
        catch (Exception e) {
            // Si la data prove de donar-li al botó
            DateTimeFormatter formateadorFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate localDate = LocalDate.parse(dataString, formateadorFecha);
            data = localDate.atStartOfDay(); // Convertir a LocalDateTime
        }
        if(puntuacio >= puntuacioMinimaGrup && !llistaMembers.contains(new Trio<>(p, data, puntuacio))) {
            String puntuacioString = Integer.toString(puntuacio);
            removeFollower(p);
            llistaMembers.add(new Trio<>(p, data, puntuacioString));
        }
    }
    public boolean esMember(String correuPersona) {
        for (Trio<Persona, LocalDateTime, String> member : llistaMembers) {
            if (member.getElement1().getName().equals(correuPersona)) return true;
        }
        return false;
    }
    public boolean esFollower(String correuPersona) {
        for (Parell<Persona, LocalDateTime> follower : llistaFollowers) {
            if (follower.getElement1().getName().equals(correuPersona)) return true;
        }
        return false;
    }
    public HashMap<String,String> addMemberViaRuleta(Persona persona) throws CantBeMemberException {
        Random random = new Random();
        int opcio = random.nextInt(3); // Genera un numero aleatori entre 0 i 2
        HashMap<String, String> tirada = new HashMap<>();

        if (opcio == 0) {
            tirada.put("tirada", "MEMBER");
        } else if (opcio == 1) {
            tirada.put("tirada", "RES,SEGUEIX INTENTANT");
        } else {
            tirada.put("tirada", "FOLLOWER");
        }
        return tirada;
    }
    public HashMap<String,String> addMemberViaQuizz(Persona persona) {
        return pregunta.getElement1().toHash();
    }
    public void removeFollower(Persona persona) {
        for (Parell<Persona, LocalDateTime> follower : llistaFollowers) {
            if (follower.getElement1().getName().equals(persona.getName())) {
                llistaFollowers.remove(follower);
                break;
            }
        }
    }
    public void removeMember(Persona persona) {
        for (Trio<Persona, LocalDateTime, String> member : llistaMembers) {
            if (member.getElement1().getName().equals(persona.getName())) {
                llistaMembers.remove(member);
                break;
            }
        }
    }
    public void addPregunta(Pregunta pregunta, String categoria) {
        this.pregunta = new Parell<>(pregunta, categoria);
    }
    public Parell<Pregunta, String> getPregunta() {
        return pregunta;
    }
    public boolean getRespostaPregunta(String resposta) {
        return pregunta.getElement1().comprovaResultat(resposta);
    }
}


