public class Director {

    public Personaje guerreroPorDefecto(PersonajeBuilder builder) {
        return builder
                .conNombre("Thoren")
                .conRaza("enano")
                .conClase("guerrero")
                .conArma("hacha de guerra")
                .conArmadura("cota de malla")
                .agregarHabilidad("Golpe demoledor")
                .agregarHabilidad("Grito de guerra")
                .conNivel(1)
                .build();
    }

    public Personaje magoPorDefecto(PersonajeBuilder builder) {
        return builder
                .conNombre("Elyndra")
                .conRaza("elfo")
                .conClase("mago")
                .conArma("bastón arcano")
                .agregarHabilidad("Bola de fuego")
                .agregarHabilidad("Escudo mágico")
                .conMascota("familiar búho")
                .conNivel(1)
                .build();
    }

    public Personaje arqueroPorDefecto(PersonajeBuilder builder) {
        return builder
                .conNombre("Sylas")
                .conRaza("humano")
                .conClase("arquero")
                .conArma("arco largo")
                .conArmadura("armadura de cuero")
                .agregarHabilidad("Disparo certero")
                .agregarHabilidad("Lluvia de flechas")
                .conNivel(1)
                .build();
    }
}