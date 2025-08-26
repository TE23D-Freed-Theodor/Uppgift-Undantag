import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner tb = new Scanner(System.in);
        int[] array = new int[4];
        System.out.println(Arrays.toString(array));

        int val = 0;
        while (val != 4) {
            System.out.println("MENY: ");
            System.out.println("1. Lägg in tal i arrayen på en viss plats");
            System.out.println("2. Nollställ ett tal i arrayen på en viss plats");
            System.out.println("3. Flytta ett tal i arrayen från en plats till en annan,");
            System.out.println("4. Avsluta");
            int tal = 0;
            int plats = 0;
            int ny_plats = 0;
            System.out.println("Array:" + Arrays.toString(array));
            System.out.print("Ange val:");

            try {
                val = tb.nextInt();

                switch (val) {
                    case 1 -> {
                        System.out.print("Ange tal:");
                        tal = tb.nextInt();
                        try {
                            System.out.print("Ange plats:");
                            plats = tb.nextInt();
                            array[plats] = tal;
                        } catch (InputMismatchException x) {
                            System.out.println("FEL! Du måste skriva en siffra.");
                            tb.nextLine();
                        } catch (ArrayIndexOutOfBoundsException e) {
                            System.out.println("FEL! Platsen måste vara 0-3.");
                        }
                    }
                    case 2 -> {
                        try {
                            System.out.print("Ange plats som ska nollställas (0-3): ");
                            plats = tb.nextInt();
                            array[plats] = 0;
                        } catch (InputMismatchException e) {
                            System.out.println("FEL! Du måste skriva en siffra.");
                            tb.nextLine();
                        } catch (ArrayIndexOutOfBoundsException e) {
                            System.out.println("FEL! Platsen måste vara 0-3.");
                        }
                    }
                    case 3 -> {
                        try {
                            System.out.print("Ange plats för tal som ska flyttas (0-3): ");
                            plats = tb.nextInt();
                            System.out.print("Ange ny plats dit talet ska flyttas (0-3): ");
                            ny_plats = tb.nextInt();
                            int temp = array[ny_plats];
                            array[ny_plats] = array[plats];
                            array[plats] = temp;
                        } catch (InputMismatchException e) {
                            System.out.println("FEL! du måste skriva en siffra.");
                            tb.nextLine();
                        } catch (ArrayIndexOutOfBoundsException e) {
                            System.out.println("FEL! platsen måste vara 0-3.");
                        }
                    }
                    case 4 -> System.out.println("Ajöken");

                    default -> System.out.println("Fel val, välj en siffra 1-4");
                }
            } catch (InputMismatchException x) {
                System.out.println("NEJ! SKRIV EN SIFFRA");
                tb.nextLine();
            }

        }
        tb.close();
    }

}