public class Main {

    public static void main(String[] args) {

        // 1) Personaje bien equipado (construcción manual, encadenada)
        Personaje bienEquipado = new PersonajeConcreteBuilder()
                .conNombre("Kaelis")
                .conRaza("elfo")
                .conClase("arquero")
                .conArma("arco élfico")
                .conArmadura("armadura de cuero reforzado")
                .agregarHabilidad("Tiro múltiple")
                .agregarHabilidad("Paso silencioso")
                .agregarHabilidad("Visión de águila")
                .conMascota("lobo Fenrir")
                .conNivel(5)
                .build();

        // 2) Personaje con atributos mínimos (solo los obligatorios)
        Personaje minimo = new PersonajeConcreteBuilder()
                .conNombre("Bruk")
                .conRaza("humano")
                .conClase("guerrero")
                .build();

        // 3) Personaje desde plantilla predefinida (usando el Director)
        Director director = new Director();
        Personaje mago = director.magoPorDefecto(new PersonajeConcreteBuilder());

        // Impresión de las fichas ──
        System.out.println(bienEquipado.ficha());
        System.out.println(minimo.ficha());
        System.out.println(mago.ficha());
    }
}