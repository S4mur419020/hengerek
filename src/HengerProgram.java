import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class HengerProgram {

    private List<Hengerek> hengerek;

    public HengerProgram() {
        hengerek = new ArrayList<>();
    }

    public double atlagTerfogat() {
        double osszV=0;
        for(Hengerek h : hengerek){
            osszV += h.terfogat();
        }
        return osszV / Hengerek.getHengerDarab();
    }

    public double csovekSulya() {

        double osszS = 0;
        for (Hengerek h : hengerek) {
            if (h instanceof Cso c) {
                osszS += c.suly();
            }
        }
        return osszS;
    }

    public void run() {
        Hengerek h1=new Hengerek(2, 5);
        Hengerek h2=new Hengerek(1, 4);
        Hengerek th1=new TomorHenger(6, 2, 3);
        Hengerek th2=new TomorHenger(3, 4, 2.5);
        Hengerek cs1=new Cso(1, 1,1);
        Hengerek cs2=new Cso(4, 7,1);
        hengerek.add(h1);
        hengerek.add(h2);
        hengerek.add(th1);
        hengerek.add(th2);
        hengerek.add(cs1);
        hengerek.add(cs2);
        System.out.println("V: "+cs1.terfogat());
        int db=Hengerek.getHengerDarab();
        System.out.println("A programban felhasznált hengerek: "+ db);

        System.out.println("Hengerek térfogata: " +Hengerek.getHengerDarab());
        System.out.println("Hengerek átlag térfogat: " +atlagTerfogat());
        System.out.println("Csövek súlya: " +csovekSulya());
        System.out.println("Össz darab: "+Hengerek.getHengerDarab());
        System.out.println("\nLista:");
        hengerek.forEach(System.out::println);
    }

    public static void main(String[] args) {
        new HengerProgram().run();
    }
}
