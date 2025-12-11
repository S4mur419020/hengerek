public class Cso extends TomorHenger {
    private double falvastagsag;

    public Cso(double sugar, double magassag, double fajsuly, double falvastagsag) {
        super(sugar, magassag, fajsuly);
        this.falvastagsag = falvastagsag;
    }

    public Cso(double sugar, double magassag, double falvastagsag) {
        this(sugar, magassag, 1.0, falvastagsag);
    }

    public double getFalvastagsag() {
        return falvastagsag;
    }

    @Override
    public double terfogat() {
        double r = getSugar();
        double m = getMagassag();
        double belsoR = r - falvastagsag;
        return Math.PI * (r*r - belsoR*belsoR) * m;
    }

    @Override
    public String toString() {
        return "Cso{" +
                "sugar=" + getSugar() +
                ", magassag=" + getMagassag() +
                ", falvastagsag=" + falvastagsag +
                ", terfogat=" + terfogat() +
                "}";
    }
}
