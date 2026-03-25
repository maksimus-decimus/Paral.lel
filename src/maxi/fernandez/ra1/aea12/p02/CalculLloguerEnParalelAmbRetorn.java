package maxi.fernandez.ra1.aea12.p02;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CalculLloguerEnParalelAmbRetorn {

    private static final List<Immoble> llistaCompartida = new ArrayList<Immoble>();

    public static void main(String[] args) {

        System.out.println("=== Exemple 1: CompletableFuture amb retorn ===");

        // Llista inicial d'immobles
        List<Immoble> immobles = List.of(
                new Immoble(1, "Carrer Major 12", "Pis", 800, 19, 15),
                new Immoble(2, "Avinguda Diagonal 45", "Local", 1200, 19, 10),
                new Immoble(3, "Passatge Bellver 8", "Garatge", 150, 19, 5)
        );

        // Crear tasques
        List<CompletableFuture<Double>> futures = new ArrayList<>();

        for (Immoble im : immobles) {
            futures.add(calcularIngresNetRetornant(im));
        }

        // Esperar totes les tasques
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        // Mostrar resultats retornats
        System.out.println("\nResultats retornats:");
        futures.forEach(f -> System.out.println("Ingrés net: " + f.join()));

        // Mostrar llista compartida
        System.out.println("\nLlista compartida:");
        synchronized (llistaCompartida) {
            llistaCompartida.forEach(System.out::println);
        }
    }

    // ---------------- MÈTODE QUE RETORNA CompletableFuture<Double> ----------------

    private static CompletableFuture<Double> calcularIngresNetRetornant(Immoble im) {
        return CompletableFuture.supplyAsync(() -> {
            im.calcularIngresNet();

            synchronized (llistaCompartida) {
                llistaCompartida.add(im);
            }

            return im.getIngresNet();
        });
    }
}
