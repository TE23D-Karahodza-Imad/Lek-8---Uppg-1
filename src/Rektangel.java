public class Rektangel extends Form {
    private double bredd;
    private double höjd;

    public Rektangel(double bredd, double höjd) {
        this.bredd = bredd;
        this.höjd = höjd;
    }

    @Override
    public double beräknaArea() {
        return bredd * höjd;
    }

    @Override
    public double beräknaOmkrets() {
        return 2 * (bredd + höjd);
    }

    @Override
    public String getTyp() {
        return "Rektangel (" + bredd + "x" + höjd + ")";
    }
}
