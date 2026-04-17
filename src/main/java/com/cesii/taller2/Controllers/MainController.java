package com.cesii.taller2.Controllers;

import com.cesii.taller2.Models.Coach;
import com.cesii.taller2.Models.Invocador;
import com.cesii.taller2.Utils.TeamsEnum;
import com.cesii.taller2.Utils.TiersEnum;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Stream;

@Controller
public class MainController {
    private List<String> resultado = new ArrayList<>();

    @GetMapping("/")
    public String Index() {
        return "index";
    }

    @GetMapping("/punto1")
    public String punto1(Model model) {
        resultado.clear();

        Invocador inv1 = new Invocador("Faker", TiersEnum.WORLDS, TeamsEnum.T1);
        Invocador inv2 = new Invocador("guma", TiersEnum.WORLDS, TeamsEnum.T1);
        Invocador inv3 = new Invocador("Keria", TiersEnum.WORLDS, TeamsEnum.T1);
        Invocador inv4 = new Invocador("Doran", TiersEnum.WORLDS, TeamsEnum.T1);
        Invocador inv5 = new Invocador("Onner", TiersEnum.WORLDS, TeamsEnum.T1);

        Stream.of(7, 5, 8, 6, 10).forEach(inv1::addKda);
        Stream.of(3, 4, 6, 5, 7).forEach(inv2::addKda);
        Stream.of(9, 10, 8, 7, 11).forEach(inv3::addKda);
        Stream.of(2, 3, 4, 2, 5).forEach(inv4::addKda);
        Stream.of(6, 6, 7, 8, 9).forEach(inv5::addKda);

        Stack<Invocador> jugadores = new Stack<>();
        jugadores.push(inv1);
        jugadores.push(inv2);
        jugadores.push(inv3);
        jugadores.push(inv4);
        jugadores.push(inv5);

        Coach coach = new Coach("Kkoma", TiersEnum.WORLDS, TeamsEnum.T1);
        Deque<Invocador> dequeJugadores = new ArrayDeque<>(jugadores);
        coach.setJugadores(dequeJugadores);

        model.addAttribute("NumeralPunto", "1");
        resultado.add("=== Stack de jugadores ===");
        jugadores.forEach(jugador -> resultado.add(jugador.toString()));

        model.addAttribute("coach", coach);
        model.addAttribute("resultado", resultado);

        return "result";
    }

    @GetMapping("/punto2")
    public String punto2(Model model) {
        resultado.clear();
        Stack<Invocador> jugadores = new Stack<>();

        jugadores.push(new Invocador("chovy", TiersEnum.REGIONAL, TeamsEnum.GENG));
        jugadores.push(new Invocador("ruler", TiersEnum.REGIONAL, TeamsEnum.GENG));
        jugadores.push(new Invocador("duro", TiersEnum.REGIONAL, TeamsEnum.GENG));
        jugadores.push(new Invocador("Kiin", TiersEnum.REGIONAL, TeamsEnum.GENG));
        jugadores.push(new Invocador("canyon", TiersEnum.REGIONAL, TeamsEnum.GENG));

        ListIterator<Invocador> invIterator = jugadores.listIterator();
        resultado.add("=== ListIterator ===");
        while (invIterator.hasNext()) {
            resultado.add(invIterator.next().toString());
        }

        Deque<Invocador> dequeJugadores = new ArrayDeque<>(jugadores);
        Coach coach = new Coach("Peanut", TiersEnum.REGIONAL, TeamsEnum.GENG);
        coach.setJugadores(dequeJugadores);
        resultado.add("=== Iterator ===");

        Iterator<Invocador> InvIterator = coach.getJugadores().iterator();
        while (InvIterator.hasNext()) {
            resultado.add(InvIterator.next().toString());
        }

        model.addAttribute("NumeralPunto", "2");
        model.addAttribute("resultado", resultado);
        model.addAttribute("coach", coach);

        return "result";
    }

    @GetMapping("/punto3")
    public String punto3(Model model) {
        resultado.clear();

        Stack<Invocador> jugadores = new Stack<>();
        jugadores.push(new Invocador("Canyon", TiersEnum.REGIONAL, TeamsEnum.GENG));
        jugadores.push(new Invocador("deft", TiersEnum.TIER1, TeamsEnum.DRX));
        jugadores.push(new Invocador("Bdd", TiersEnum.TIER1, TeamsEnum.KT));
        jugadores.push(new Invocador("Deokdam", TiersEnum.TIER1, TeamsEnum.KT));
        jugadores.push(new Invocador("Kiin", TiersEnum.REGIONAL, TeamsEnum.GENG));
        jugadores.push(new Invocador("Doran", TiersEnum.WORLDS, TeamsEnum.T1));
        jugadores.push(new Invocador("Onner", TiersEnum.WORLDS, TeamsEnum.T1));

        Deque<Invocador> dequeJugadores = new ArrayDeque<>(jugadores);
        resultado.add("=== Functional Programing Filtered Collection ===");
        dequeJugadores.stream()
                .filter(inv -> inv.getEquipo() == TeamsEnum.KT)
                .map(Invocador::toString)
                .forEach(resultado::add);

        model.addAttribute("NumeralPunto", "3");
        model.addAttribute("resultado", resultado);
        return "result";
    }

    @GetMapping("/punto4")
    public String punto4(Model model) {
        resultado.clear();
        Invocador inv = new Invocador("Faker", TiersEnum.TIER1, TeamsEnum.T1);
        Stream.of(7, 5, 8, 6, 10).forEach(inv::addKda);

        Function<Invocador, Integer> totalKda = (jug) -> jug.getKda().stream().mapToInt(Integer::intValue).sum();
        resultado.add("Total KDA de " + inv.getNombre() + ": " + totalKda.apply(inv));

        model.addAttribute("NumeralPunto", "4");
        model.addAttribute("resultado", resultado);
        return "result";
    }

    @GetMapping("/punto5")
    public String punto5(Model model) {
        resultado.clear();
        Invocador inv = new Invocador("Zeus", TiersEnum.WORLDS, TeamsEnum.HLE);
        Stream.of(9, 10, 8, 7, 11).forEach(inv::addKda);

        Function<Invocador, Integer> totalKda = (jug) -> jug.getKda().stream().mapToInt(Integer::intValue).sum();

        resultado.add(inv.verTotalKda(totalKda));

        model.addAttribute("NumeralPunto", "5");
        model.addAttribute("resultado", resultado);
        return "result";
    }

}
