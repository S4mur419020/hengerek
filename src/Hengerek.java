public class Hengerek {
    private static int hengerDarab=0;
    private double sugar,magassag;

    public Hengerek(double sugar, double magassag) {
        this.sugar = sugar;
        this.magassag = magassag;
        hengerDarab++;
    }

    protected static void hengerdbCsokken() {
        Hengerek.hengerDarab--;
    }

    public static int getHengerDarab() {
        return hengerDarab;
    }

    public double getSugar() {
        return sugar;
    }

    public double getMagassag() {
        return magassag;
    }
    public double terfogat(){
        return Math.PI*sugar*sugar*magassag;
    }

    @Override
    public String toString() {
        return "Hengerek{" +
                "sugar=" + sugar +
                ", magassag= " + magassag +
                ", terfogat= "+ terfogat() +
                '}';
    }
}
