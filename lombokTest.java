package pio.daw.AEM.ProyMavenAEM;

public class lombokTest {

    public static void main(String[] args) {
        
        lombokLib usuario1 = new lombokLib();
        usuario1.setNombre("Carlos");
        usuario1.setApellido("Perez");
        usuario1.setEdad(28);
        usuario1.setEmail("carlos@ejemplo.com");

        lombokLib usuario2 = new lombokLib("Ana", "Gomez", 32, "ana@ejemplo.com");

        System.out.println("Usuario 1 Nombre: " + usuario1.getNombre());
        System.out.println("Usuario 1 Completo: " + usuario1.toString());
        
        System.out.println("Usuario 2 Email: " + usuario2.getEmail());
        System.out.println("Usuario 2 Completo: " + usuario2.toString());
        
        if(usuario1.equals(usuario2)) {
            System.out.println("Son iguales");
        } else {
            System.out.println("Son diferentes");
        }
    }
}