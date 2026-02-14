package apres_flyweight;

public class ConcreteButtonStyle implements ButtonStyle {
    private final String osType;
    // Les 100 KB de données ne sont chargés qu'une seule fois par type d'OS
    private final byte[] sharedVisualData = new byte[1024 * 100];

    public ConcreteButtonStyle(String osType) {
        this.osType = osType;
        System.out.println(">> [Flyweight] Chargement unique des ressources pour : " + osType);
    }

    @Override
    public void draw(String label, int x, int y) {
        System.out.println("Dessin du bouton " + osType + " '" + label + "' à (" + x + "," + y + ")");
    }
}