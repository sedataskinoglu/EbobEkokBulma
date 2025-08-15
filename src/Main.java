import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int sayac = 1;

        Scanner input = new Scanner(System.in);
        System.out.print("1. sayiyi giriniz:");
        int n1 = input.nextInt();

        System.out.print("2. sayiyi giriniz:");
        int n2 = input.nextInt();
        int ebob = 1;

        if (n2 > n1) {
            while (sayac <= n1) {
                sayac++;
                if ((n1 % sayac == 0) && (n2 % sayac == 0)) {
                    ebob = sayac;
                }
            }
            System.out.println("ebob:" + ebob);
        }else
            while (sayac <= n1) {
                sayac++;
                if ((n1 % sayac == 0) && (n2 % sayac == 0)) {
                    ebob = sayac;
                }
            }
            System.out.println("ebob:" + ebob);

            int ekok = (n1*n2) / ebob;
        System.out.println("ekok:" +ekok);


    }
}