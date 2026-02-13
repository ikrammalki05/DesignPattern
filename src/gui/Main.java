package gui;

public class Main {
    public static void main(String[] args) {

        String os = "Windows"; // tu peux tester avec "Mac"

        if (os.equalsIgnoreCase("Windows")) {
            WindowsButton button = new WindowsButton();
            WindowsMenu menu = new WindowsMenu();

            button.render();
            menu.render();

        } else if (os.equalsIgnoreCase("Mac")) {
            MacButton button = new MacButton();
            MacMenu menu = new MacMenu();

            button.render();
            menu.render();
        }
    }
}
