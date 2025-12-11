public class Cso extends TomorHenger {
    private double falvastagsag;

    public Cso(double sugar, double magassag, double fajsuly, double falvastagsag) {
        super(sugar, magassag, fajsuly);
        this.falvastagsag = falvastagsag;
    }

    public Cso(double sugar, double magassag, double falvastagsag) {
        this(sugar, magassag, 1, falvastagsag);
    }

    public double getFalvastagsag() {
        return falvastagsag;
    }

    @Override
    public double terfogat() {
        Hengerek belso=new Hengerek(this.getSugar()-this.falvastagsag,this.getMagassag());
        return super.terfogat()- belso.terfogat();
    }

    @Override
    public String toString() {

        return "Cso{" +
                "sugar=" + getSugar() +
                ", magassag= " + getMagassag() +
                ", falvastagsag= " + falvastagsag +
                ", terfogat= " + terfogat() +
                "}";
    }
}
