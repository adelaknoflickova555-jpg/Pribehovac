import java.util.Scanner;

public class Pribehovac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Vítej v Příběhovači!");

        System.out.print("Napiš nějaké jméno: ");
        String jmeno = sc.nextLine();

        System.out.print("Napiš nějaké jídlo: ");
        String jidlo = sc.nextLine();

        System.out.print("Co děláš nejraději? (činnost): ");
        String cinnost = sc.nextLine();


        System.out.println("\n--- TVŮJ PŘÍBĚH ---");
        System.out.println(jmeno + " šel do restaurace, dal si " + jidlo + " a u toho začal " + cinnost + "!");
    }
}