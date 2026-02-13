package gui.factory;

import gui.products.Button;
import gui.products.Menu;
import gui.windows.WindowsButton;
import gui.windows.WindowsMenu;

public class WindowsFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Menu createMenu() {
        return new WindowsMenu();
    }
}
