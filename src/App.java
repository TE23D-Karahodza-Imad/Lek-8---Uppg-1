// Uppgift lek 8 uppg 1: Polymorfism (obligatorisk)
// Abstrakt basklass Form, subklasser Cirkel, Rektangel, Triangel

public class App {
    public static void main(String[] args) {

        // Polymorfism: lagra olika formobjekt i en array av typ Form
        Form[] former = {
            new Cirkel(5),
            new Rektangel(4, 6),
            new Triangel(3, 4, 5)
        };

        System.out.println("=== Geometriska former ===");

        // Loopa igenom alla former med polymorfism
        for (Form f : former) {
            System.out.println("\n" + f.getTyp() + ":");
            System.out.printf("  Area: %.2f%n", f.beräknaArea());
            System.out.printf("  Omkrets: %.2f%n", f.beräknaOmkrets());
            f.beskrivForm(); // överskuggad metod
        }

        System.out.println();

        // Hitta formen med störst area
        Form störst = former[0];
        for (Form f : former) {
            if (f.beräknaArea() > störst.beräknaArea()) {
                störst = f;
            }
        }
        System.out.printf("Formen med störst area är: %s (%.2f)%n", störst.getTyp(), störst.beräknaArea());
    }
}
