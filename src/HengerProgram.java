import java.util.ArrayList;
import java.util.List;

public class HengerProgram {

    private List<Hengerek> hengerek;

    public HengerProgram() {
        hengerek = new ArrayList<>();
    }

    public double atlagTerfogat() {

        return 0;
    }

    public double csovekSulya() {

        return 0;
    }

    public void run() {
        Hengerek h1=new Hengerek(2, 5);
        Hengerek h2=new Hengerek(1, 4);
        TomorHenger th1=new TomorHenger(6, 2, 3);
        TomorHenger th2=new TomorHenger(3, 4, 2.5);
        Cso cs1=new Cso(5, 1,9);
        Cso cs2=new Cso(4, 7,1);
        hengerek.add(h1);
        hengerek.add(h2);
        hengerek.add(th1);
        hengerek.add(th2);
        hengerek.add(cs1);
        hengerek.add(cs2);
        int db=Hengerek.getHengerDarab();
        System.out.println("A programban felhasznált hengerek: "+ db);
        System.out.println("\nHengerek térfogata: " +Hengerek.getHengerDarab());
        System.out.println("\nHengerek átlag térfogat: " +atlagTerfogat());
        System.out.println("\nCsövek súlya: " +csovekSulya());
        System.out.println("\nLista:");
        hengerek.forEach(System.out::println);
    }

    public static void main(String[] args) {
        new HengerProgram().run();
    }
}
