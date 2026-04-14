public class Triangel extends Form {
    private double a, b, c; // tre sidor

    public Triangel(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double beräknaArea() {
        // Herons formel
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double beräknaOmkrets() {
        return a + b + c;
    }

    @Override
    public String getTyp() {
        return "Triangel (" + a + ", " + b + ", " + c + ")";
    }
}
