package Practiques.PE03_Control_Salut;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PE03HugoCarrasco {
    public static void main(String[] args) {
        // First we will be declaring our variables
        boolean bucle = true;
        int option;
        int yearsOld = 0;

        //After declaring the first variables we will start showing the menu to the user
        System.out.println("1) Write data.");
        System.out.println("2) Modify data.");
        System.out.println("3) View data.");
        System.out.println("Choose an option:");
        //We may scan the next int for knowing where the user wants to go
        Scanner scanner = new Scanner(System.in);
        option = scanner.nextInt();
        // Once we have it scanned we will do a "bucle" just to ensure 100% that the user is gonna introduce exactly what we want to.
        while (bucle) {
            if (option == 1) {
                boolean wrong = true;
                while (wrong) {
                    try {
                        System.out.println("Write how old are you: ");
                        yearsOld = scanner.nextInt();
                        if (yearsOld > 0 && yearsOld <= 120) {
                            wrong = false;
                        } else {
                            System.out.println("You have to introduce a positive number smaller tan 120!");
                            }
                    } catch (InputMismatchException e) {
                        scanner.nextInt();
                        while (wrong){
                        if (yearsOld > 0 && yearsOld <= 120) {
                            System.out.println("You have to introduce a positive number smaller tan 120!");
                            yearsOld= scanner.nextInt();
                            }
                        else {
                            wrong = true;
                        }
                        }
                            }
                }
            } else if (option == 2) {
                System.out.println("You have chosen option 2");
                bucle = false;
            } else if (option == 3) {
                System.out.println("You have chosen option 3");
                bucle = false;
            } else {
                System.out.println("Invalid option, please choose again:");
                option = scanner.nextInt();
            }
        }
        scanner.close();
    }
}
