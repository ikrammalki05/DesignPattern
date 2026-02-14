package apres_flyweight;

import java.util.HashMap;
import java.util.Map;

public class StyleFactory {
    private static final Map<String, ButtonStyle> styles = new HashMap<>();

    public static ButtonStyle getStyle(String osType) {
        // On vérifie si le style existe déjà avant d'en créer un nouveau
        if (!styles.containsKey(osType)) {
            styles.put(osType, new ConcreteButtonStyle(osType));
        }
        return styles.get(osType);
    }
}