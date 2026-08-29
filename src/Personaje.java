import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Personaje {

    private final String nombre;
    private final String raza;
    private final String clase;
    private final String arma;
    private final String armadura;
    private final List<String> habilidades;
    private final String mascota;
    private final int nivel;

    Personaje(String nombre, String raza, String clase, String arma,
              String armadura, List<String> habilidades, String mascota, int nivel) {
        this.nombre = nombre;
        this.raza = raza;
        this.clase = clase;
        this.arma = arma;
        this.armadura = armadura;
        this.habilidades = Collections.unmodifiableList(new ArrayList<>(habilidades));
        this.mascota = mascota;
        this.nivel = nivel;
    }

    public String ficha() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Ficha de personaje ===\n");

        agregarSiExiste(sb, "Nombre", nombre);
        agregarSiExiste(sb, "Raza", raza);
        agregarSiExiste(sb, "Clase", clase);
        sb.append("Nivel: ").append(nivel).append("\n");
        agregarSiExiste(sb, "Arma", arma);
        agregarSiExiste(sb, "Armadura", armadura);

        if (!habilidades.isEmpty()) {
            sb.append("Habilidades: ").append(String.join(", ", habilidades)).append("\n");
        }

        agregarSiExiste(sb, "Mascota/compañero", mascota);

        return sb.toString();
    }

    private void agregarSiExiste(StringBuilder sb, String etiqueta, String valor) {
        if (valor != null && !valor.isBlank()) {
            sb.append(etiqueta).append(": ").append(valor).append("\n");
        }
    }

    @Override
    public String toString() {
        return ficha();
    }
}