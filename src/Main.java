
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

    static Integer myNumber =ThreadLocalRandom.current().nextInt(0, 100 + 1
    );;

    public static void main(String[]args){
        Guess();
    }
    public static void Guess(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bitte Zahl eingeben");
        Integer number = scanner.nextInt();
        BitteZahlEingeben(number);
    }

    public static void BitteZahlEingeben(Integer number ){
        if(number == myNumber){
            System.out.println("Richtig");
        } else{
            System.out.println("Falsch");
        }
        if(number < myNumber){
            System.out.println("Zu klein!");
        } if (number > myNumber){
            System.out.println("Zu gross!");
        }
        Guess();
    }
}