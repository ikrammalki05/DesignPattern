package gui.factory;

import gui.products.Button;
import gui.products.Menu;

public interface GUIFactory {
    Button createButton();
    Menu createMenu();
}
