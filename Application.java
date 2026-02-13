package gui;

import gui.factory.GUIFactory;
import gui.products.Button;
import gui.products.Menu;

public class Application {

    private Button button;
    private Menu menu;

    public Application(GUIFactory factory) {
        button = factory.createButton();
        menu = factory.createMenu();
    }

    public void renderUI() {
        button.render();
        menu.render();
    }
}
