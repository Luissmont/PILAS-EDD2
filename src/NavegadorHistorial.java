import java.util.Deque;
import java.util.LinkedList;


public class NavegadorHistorial {

    private final Deque<String> pilaAtras;
    private final Deque<String> pilaAdelante;

    private String urlActual;


    public NavegadorHistorial() {

        this.pilaAtras = new LinkedList<>();
        this.pilaAdelante = new LinkedList<>();
        this.urlActual = "Página de inicio"; // Valor inicial
    }



    public void visitar(String url) {
        if (url == null || url.trim().isEmpty()) {
            System.err.println("Error no se puede visitar una URL vacía.");
            return;
        }


        if (this.urlActual != null && !this.urlActual.equals("Página de inicio")) {
            this.pilaAtras.push(this.urlActual);
        }

        this.urlActual = url;

        this.pilaAdelante.clear();

        System.out.println(" Visitando: " + urlActual);
    }


    public String irAtras() {
        if (pilaAtras.isEmpty()) {
            System.out.println("Borde alcanzado no hay más historial para retroceder.");
            return this.urlActual;
        }

        this.pilaAdelante.push(this.urlActual);

        this.urlActual = this.pilaAtras.pop();

        System.out.println(" Retrocediendo a: " + urlActual);
        return this.urlActual;
    }


    public String irAdelante() {
        if (pilaAdelante.isEmpty()) {
            System.out.println("Borde alcanzado no hay más historial para avanzar.");
            return this.urlActual;
        }

        this.pilaAtras.push(this.urlActual);

        this.urlActual = this.pilaAdelante.pop();

        System.out.println(" Avanzando a: " + urlActual);
        return this.urlActual;
    }



    public String getUrlActual() {
        return urlActual;
    }


    public boolean puedeIrAtras() {
        return !pilaAtras.isEmpty();
    }


    public boolean puedeIrAdelante() {
        return !pilaAdelante.isEmpty();
    }
}