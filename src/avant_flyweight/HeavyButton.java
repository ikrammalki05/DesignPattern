package avant_flyweight;

public class HeavyButton {
    private String label;
    private int x, y;
    // Données de style (Intrinsèque) stockées à chaque instance
    private byte[] styleData = new byte[1024 * 10]; // 10 KB par bouton
    private String osType;

    public HeavyButton(String label, int x, int y, String osType) {
        this.label = label;
        this.x = x;
        this.y = y;
        this.osType = osType;
    }

    public void render() {
        System.out.println("Rendu du bouton " + osType + " '" + label + "' à (" + x + "," + y + ")");
    }
}