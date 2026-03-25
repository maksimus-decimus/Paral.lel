package maxi.fernandez.ra1.aea12.p02;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CalculLloguerEnParalelSenseRetorn {

    private static final List<Immoble> llistaCompartida = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("=== Exemple 2: CompletableFuture amb Runnable (sense retorn) ===");

        // Llista inicial d'immobles
        List<Immoble> immobles = List.of(
                new Immoble(1, "Carrer Major 12", "Pis", 800, 19, 15),
                new Immoble(2, "Avinguda Diagonal 45", "Local", 1200, 19, 10),
                new Immoble(3, "Passatge Bellver 8", "Garatge", 150, 19, 5)
        );

        List<CompletableFuture<Void>> futures = new ArrayList<>();

        for (Immoble im : immobles) {
            futures.add(calcularIngresNetSenseRetorn(im));
        }

        // Esperar totes les tasques
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        // Mostrar llista compartida
        System.out.println("\nLlista compartida:");
        synchronized (llistaCompartida) {
            llistaCompartida.forEach(System.out::println);
        }

        System.out.println("Execució finalitzada.");
    }

    // ---------------- MÈTODE QUE RETORNA CompletableFuture<Void> ----------------

    private static CompletableFuture<Void> calcularIngresNetSenseRetorn(Immoble im) {
        return CompletableFuture.runAsync(() -> {
            im.calcularIngresNet();

            synchronized (llistaCompartida) {
                llistaCompartida.add(im);
            }
        });
    }
}
