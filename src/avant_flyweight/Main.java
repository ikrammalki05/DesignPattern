package avant_flyweight;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<HeavyButton> buttons = new ArrayList<>();

        System.out.println("--- Démarrage : Version SANS Flyweight ---");

        // Création de 5 000 boutons Windows
        for (int i = 0; i < 5000; i++) {
            buttons.add(new HeavyButton("Bouton " + i, i, 10, "Windows"));
        }

        buttons.get(0).render();
        System.out.println("5 000 objets 'lourds' ont été créés en mémoire.");
        System.out.println("Chaque bouton transporte ses propres 100KB de données.");
    }
}