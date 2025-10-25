
public class DemoNavegador {

    public static void main(String[] args) {

        System.out.println("navegacio on");
        NavegadorHistorial navegador = new NavegadorHistorial();

        navegador.visitar("google.com");
        navegador.visitar("youtube.com");
        navegador.visitar("wikipedia.org");

        System.out.println("\nEstado actual: " + navegador.getUrlActual());

        System.out.println("\n Accion retroceder 1");

        System.out.println(" Accion retroceder 2");

        System.out.println("\nEstado actual: " + navegador.getUrlActual());

        System.out.println("\nManejo de borde retroceder de nuevo ");
        navegador.irAtras();

        System.out.println("\nEstado actual: " + navegador.getUrlActual());

        // 4. Avanzar (Forward)
        System.out.println("\n Accion avanzar 1");
        navegador.irAdelante(); // Vuelve a youtube.com

        System.out.println(" Accion avanzar 2");
        navegador.irAdelante();

        System.out.println("\nEstado actual: " + navegador.getUrlActual());

        // 5. Manejo de Borde (Intentar ir Adelante al límite)
        System.out.println("\n Manejo de borde Avanzar de nuevo ");
        navegador.irAdelante();

        System.out.println("\n Accion Visitar nueva URL ");
        navegador.visitar("amazon.com");

        System.out.println("\nEstado actual: " + navegador.getUrlActual());

        System.out.println("\n Comprobacion del borrado de adelante");
        System.out.println("¿Se puede avanzar ahora? " + navegador.puedeIrAdelante());
        navegador.irAdelante(); // Debe fallar
    }
}