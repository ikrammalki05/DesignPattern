package apres_flyweight;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<GUIButton> buttons = new ArrayList<>();

        System.out.println("--- Démarrage : Version AVEC Flyweight ---");

        // On récupère le style Windows (créé une seule fois)
        ButtonStyle winStyle = StyleFactory.getStyle("Windows");

        // On crée 5 000 boutons légers
        for (int i = 0; i < 5000; i++) {
            buttons.add(new GUIButton("Bouton " + i, i, 10, winStyle));
        }

        buttons.get(0).display();
        System.out.println("5 000 objets légers créés.");
        System.out.println("Économie mémoire : Seul 1 objet de style (100KB) existe pour tous les boutons.");
    }
}