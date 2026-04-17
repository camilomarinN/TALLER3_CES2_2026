package com.cesii.taller2.Models;

import com.cesii.taller2.Utils.TeamsEnum;
import com.cesii.taller2.Utils.TiersEnum;

import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Coach {
    private String Nombre;
    private TiersEnum Categoria;
    private TeamsEnum Equipo;
    private Deque<Invocador> Jugadores;

    public Coach(){}

    public Coach(String nombre, TiersEnum categoria, TeamsEnum equipo) {
        Nombre = nombre;
        Categoria = categoria;
        Equipo = equipo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public TiersEnum getCategoria() {
        return Categoria;
    }

    public void setCategoria(TiersEnum categoria) {
        Categoria = categoria;
    }

    public TeamsEnum getEquipo() {
        return Equipo;
    }

    public void setEquipo(TeamsEnum equipo) {
        Equipo = equipo;
    }

    public Deque<Invocador> getJugadores() {
        return Jugadores;
    }

    public void setJugadores(Deque<Invocador> Jugadores) {
        this.Jugadores = Jugadores;
    }

    public List<String> mostrarJugadoresConKda() {
        List<String> info = new ArrayList<>();
        if (Jugadores != null) {
            for (Invocador inv : Jugadores) {
                String kdaString = inv.getKda() != null ? inv.getKda().toString() : "[]";
                info.add(inv.getNombre() + " - " + inv.getCategoria() + " - " + inv.getEquipo() + " - KDA: " + kdaString);
            }
        }
        return info;
    }

}
