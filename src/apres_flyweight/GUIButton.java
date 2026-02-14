package apres_flyweight;

public class GUIButton {
    private int x, y;
    private String label;
    private ButtonStyle style; // Référence vers l'objet partagé

    public GUIButton(String label, int x, int y, ButtonStyle style) {
        this.label = label;
        this.x = x;
        this.y = y;
        this.style = style;
    }

    public void display() {
        style.draw(label, x, y);
    }
}