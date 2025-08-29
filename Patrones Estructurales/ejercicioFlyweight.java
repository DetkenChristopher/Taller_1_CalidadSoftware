import java.util.HashMap;
import java.util.Map;


class TipoArbol {
    private String especie;
    private String color;
    private String textura;

    public TipoArbol(String especie, String color, String textura) {
        this.especie = especie;
        this.color = color;
        this.textura = textura;
    }

    public void mostrarAtributos(int x, int y) {
        System.out.println("Árbol: " + especie + 
                           ", Color: " + color + 
                           ", Textura: " + textura + 
                           ", Posición: (" + x + ", " + y + ")");
    }
}


class FabricaArboles {
    private static Map<String, TipoArbol> tipos = new HashMap<>();

    public static TipoArbol getTipoArbol(String especie, String color, String textura) {
        String key = especie + "-" + color + "-" + textura;
        if (!tipos.containsKey(key)) {
            tipos.put(key, new TipoArbol(especie, color, textura));
        }
        return tipos.get(key);
    }
}


class Arbol {
    private int x;
    private int y;
    private TipoArbol tipo;

    public Arbol(int x, int y, String especie, String color, String textura) {
        this.x = x;
        this.y = y;
        this.tipo = FabricaArboles.getTipoArbol(especie, color, textura);
    }

    public void mostrar() {
        tipo.mostrarAtributos(x, y);
    }
}


public class Main {
    public static void main(String[] args) {
        Arbol tipoArbol1 = new Arbol(10, 20, "Roble", "Verde", "Rugosa");
        Arbol tipoArbol2 = new Arbol(15, 25, "Pino", "Verde Oscuro", "Aserrada");
        Arbol tipoArbol3 = new Arbol(10, 20, "Roble", "Verde", "Rugosa");

        tipoArbol1.mostrar();
        tipoArbol2.mostrar();
        tipoArbol3.mostrar();
    }
}
