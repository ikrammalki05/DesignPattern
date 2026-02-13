package gui.factory;

import gui.products.Button;
import gui.products.Menu;
import gui.mac.MacButton;
import gui.mac.MacMenu;

public class MacFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Menu createMenu() {
        return new MacMenu();
    }
}
