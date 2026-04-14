// Abstrakt basklass Form - kan inte instansieras direkt
public abstract class Form {

    // Abstrakt metod - MÅSTE implementeras av subklasser
    public abstract double beräknaArea();
    public abstract double beräknaOmkrets();
    public abstract String getTyp();

    // Konkret metod - ärvs av alla subklasser
    public void beskrivForm() {
        System.out.printf("  %s med area=%.2f och omkrets=%.2f%n",
            getTyp(), beräknaArea(), beräknaOmkrets());
    }
}
