public class Cirkel extends Form {
    private double radie;

    public Cirkel(double radie) {
        this.radie = radie;
    }

    @Override
    public double beräknaArea() {
        return Math.PI * radie * radie;
    }

    @Override
    public double beräknaOmkrets() {
        return 2 * Math.PI * radie;
    }

    @Override
    public String getTyp() {
        return "Cirkel (radie=" + radie + ")";
    }
}
