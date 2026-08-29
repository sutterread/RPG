public interface PersonajeBuilder {

    PersonajeBuilder conNombre(String nombre);

    PersonajeBuilder conRaza(String raza);

    PersonajeBuilder conClase(String clase);

    PersonajeBuilder conArma(String arma);

    PersonajeBuilder conArmadura(String armadura);

    // Se puede llamar múltiples veces seguidas antes de construir el personaje.
    PersonajeBuilder agregarHabilidad(String habilidad);

    PersonajeBuilder conMascota(String mascota);

    PersonajeBuilder conNivel(int nivel);

    // Entrega el objeto final e inmutable.
    Personaje build();
}