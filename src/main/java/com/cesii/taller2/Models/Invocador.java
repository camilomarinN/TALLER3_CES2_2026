package com.cesii.taller2.Models;

import com.cesii.taller2.Utils.TeamsEnum;
import com.cesii.taller2.Utils.TiersEnum;
import java.util.Stack;
import java.util.function.Function;

public class Invocador {
    private String Nombre;
    private TiersEnum Categoria;
    private TeamsEnum Equipo;
    private Stack<Integer> kda = new Stack<>();

    public Invocador(){}

    public Invocador(String nombre, TiersEnum categoria, TeamsEnum equipo) {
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

    public Stack<Integer> getKda() {
        return kda;
    }

    public void setKda(Stack<Integer> kda) {
        this.kda = kda;
    }

    public void addKda(Integer kda){
        this.kda.push(kda);
    }

    @Override
    public String toString(){
        return this.getNombre() + " - " + this.getCategoria() + " - " + this.getEquipo();
    }

    public String verTotalKda(Function<Invocador, Integer> funcion) {
        int total = funcion.apply(this);
        return("El total de KDA de " + this.Nombre + " es: " + total);
    }

}

