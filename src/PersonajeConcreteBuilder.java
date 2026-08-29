import java.util.ArrayList;
import java.util.List;


public class PersonajeConcreteBuilder implements PersonajeBuilder {

    private String nombre;
    private String raza;
    private String clase;
    private String arma;
    private String armadura;
    private final List<String> habilidades = new ArrayList<>();
    private String mascota;
    private int nivel = 1;

    @Override
    public PersonajeBuilder conNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    @Override
    public PersonajeBuilder conRaza(String raza) {
        this.raza = raza;
        return this;
    }

    @Override
    public PersonajeBuilder conClase(String clase) {
        this.clase = clase;
        return this;
    }

    @Override
    public PersonajeBuilder conArma(String arma) {
        this.arma = arma;
        return this;
    }

    @Override
    public PersonajeBuilder conArmadura(String armadura) {
        this.armadura = armadura;
        return this;
    }

    @Override
    public PersonajeBuilder agregarHabilidad(String habilidad) {
        if (habilidad != null && !habilidad.isBlank()) {
            this.habilidades.add(habilidad);
        }
        return this;
    }

    @Override
    public PersonajeBuilder conMascota(String mascota) {
        this.mascota = mascota;
        return this;
    }

    @Override
    public PersonajeBuilder conNivel(int nivel) {
        this.nivel = nivel;
        return this;
    }

    @Override
    public Personaje build() {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalStateException("El nombre es obligatorio para construir el personaje.");
        }
        if (raza == null || raza.isBlank()) {
            throw new IllegalStateException("La raza es obligatoria para construir el personaje.");
        }
        if (clase == null || clase.isBlank()) {
            throw new IllegalStateException("La clase es obligatoria para construir el personaje.");
        }

        return new Personaje(nombre, raza, clase, arma, armadura, habilidades, mascota, nivel);
    }
}