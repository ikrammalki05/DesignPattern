package gui;

import gui.factory.GUIFactory;
import gui.factory.MacFactory;
import gui.factory.WindowsFactory;

public class Main {

    public static void main(String[] args) {

        String os = "Mac"; // tester avec "Windows"

        GUIFactory factory;

        if (os.equalsIgnoreCase("Windows")) {
            factory = new WindowsFactory();
        } else {
            factory = new MacFactory();
        }

        Application app = new Application(factory);
        app.renderUI();
    }
}
