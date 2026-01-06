package combate;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do campeão 1: ");
        String name1 = sc.nextLine();
        System.out.print("Vida: ");
        int life1 = sc.nextInt();
        System.out.print("Ataque: ");
        int attack1 = sc.nextInt();
        System.out.print("Armadura: ");
        int armor1 = sc.nextInt();

        sc.nextLine();

        System.out.print("\nNome do campeão 2: ");
        String name2 = sc.nextLine();
        System.out.print("Vida: ");
        int life2 = sc.nextInt();
        System.out.print("Ataque: ");
        int attack2 = sc.nextInt();
        System.out.print("Armadura: ");
        int armor2 = sc.nextInt();

        System.out.print("\nQuantidade de turnos: ");
        int n = sc.nextInt();

        Champion c1 = new Champion(name1, life1, attack1, armor1);
        Champion c2 = new Champion(name2, life2, attack2, armor2);

        for (int i = 1; i <= n; i++) {
            if (c1.getLife() == 0 || c2.getLife() == 0) {
                break;
            }

            System.out.println("\nTURNO " + i);

            c1.takeDamage(c2);
            c2.takeDamage(c1);

            System.out.println(c1.status());
            System.out.println(c2.status());
        }

        System.out.println("\nFIM DO COMBATE");

        sc.close();
    }
}