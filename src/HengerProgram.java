import java.util.ArrayList;
import java.util.List;

public class HengerProgram {

    private List<Hengerek> hengerek;

    public HengerProgram() {
        hengerek = new ArrayList<>();
    }

    public void lista() {
        hengerek.add(new Hengerek(2, 5));
        hengerek.add(new TomorHenger(3, 4, 2.5));
        hengerek.add(new Cso(5, 10, 0.5));
        hengerek.add(new Cso(4, 7, 1.0));
    }

    public double atlagTerfogat() {

        return 0;
    }

    public double csovekSulya() {

        return 0;
    }

    public void run() {
        lista();
        System.out.println("Hengerek száma: " + Hengerek.getHengerDarab());
        System.out.println("Átlag térfogat: " + atlagTerfogat());
        System.out.println("Csövek összsúlya: " + csovekSulya());
        System.out.println("\nLista:");
        hengerek.forEach(System.out::println);
    }

    public static void main(String[] args) {
        new HengerProgram().run();
    }
}
