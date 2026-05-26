package desafio.application;

import desafio.entites.Rent;

import java.util.Scanner;

public class Program {
    static void main() {
        Scanner sc = new Scanner(System.in);

        Rent r = new Rent("Maria", "Maria@gamil.com");
        Rent[] vect = new Rent[10];

        System.out.println("How many rooms will be rented");
        int n = sc.nextInt();
        sc.next();
        for (int i = 1; i < n; i++) {
            System.out.println("Rent # " + i + ": ");
            System.out.println("Name: ");
            String name = sc.nextLine();
            System.out.println("Email: ");
            String email = sc.nextLine();
            System.out.println("Room: ");
            int roomNumber = sc.nextInt();

            vect[roomNumber] = new Rent(name, email);
        }
        System.out.println();
        System.out.println("Busy rooms");
        for (int i = 0; i < 10; i++) {
            if (vect[i] != null) {
                System.out.println(vect[i]);
            }
        }
    }
}
