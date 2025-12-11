public class TomorHenger extends Hengerek{
    private double fajsuly;

    public TomorHenger(double sugar, double magassag,double fajsuly) {
        super(sugar,magassag);
        this.fajsuly = fajsuly;
    }
    public TomorHenger(double sugar, double magassag) {
        this(sugar, magassag, 1.0);
    }
    public double getFajsuly() {
        return fajsuly;
    }

    public double suly() {
        return terfogat() * fajsuly;
    }

    @Override
    public String toString() {
        return "Tomor" + super.toString() + ", fajsuly=" + fajsuly +
                ", suly=" + suly() + "}";
    }
}
