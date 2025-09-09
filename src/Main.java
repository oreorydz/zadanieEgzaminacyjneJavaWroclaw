import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do{
            do {
                System.out.println("wpisz ilosc rzucanych kostek (3-10)");
                int liczbaKostek = scanner.nextInt();
                if(liczbaKostek>=3 && liczbaKostek<=10){
                    System.out.println(Arrays.toString(losowanie(liczbaKostek)));
                    break;
                }
            } while (true);
            System.out.println("jescze raz? (t/n)");
            String odpowiedz = scanner.nextLine();
            if(odpowiedz.equals("n")){
                break;
            } else if (odpowiedz.equals("t")) {

            }
            else{
                System.out.println("t/n");
            }
        } while (true);
    }
    static int[] losowanie(int liczbaKosci){
        int[] oczka = new int[liczbaKosci];
        oczka[0]=0;
        for(int i = 1; i <= liczbaKosci; i++){
            Random random = new Random();
            int rzut = (random.nextInt(6)+1);
            oczka[i]=rzut;
        }
        Arrays.sort(oczka);
        return oczka;
    }
    static void liczeniePkt(int listaOczek[]){
        int sumaTakichSamychOczek=0;
        for(int i=1; i<=listaOczek.length; i++){
            for(int j=0; j < i; j++){
                if(listaOczek[i]==listaOczek[j]){
                    break;
                }
            }
        }
    }
}