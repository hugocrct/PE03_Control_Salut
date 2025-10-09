package Practiques.PE03_Control_Salut;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PE03HugoCarrasco1 {
    public static void main(String[] args) {
        boolean bucle = true;
        int option;
        int yearsOld = 0;
        String name;
        float weight = 0;
        float height = 0;
        System.out.println("1) Write data.");
        System.out.println("2) Modify data.");
        System.out.println("3) View data.");
        System.out.println("Choose an option:");
        Scanner scanner = new Scanner(System.in);
        option = scanner.nextInt();
        while (bucle) {
            if (option == 1) {
                boolean wrongName = true;
                    //-----------------------------Name--------------------------------
                while (wrongName) {
                    try {
                        System.out.println("Whats your name? ");
                        name = scanner.next();
                        if (name.isEmpty()){
                            System.out.println("You have to write a name!");
                        }
                        else {
                            wrongName = false;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("You have to write a valid name!");
                        scanner.nextLine();
                    }
                }
                    
                    //-----------------------------YO----------------------------------
                boolean wrongYear = true;
                while (wrongYear) {
                    try {
                        System.out.println("Write how old are you: ");
                        yearsOld = scanner.nextInt();
                        if (yearsOld > 0 && yearsOld <= 120) {
                            wrongYear = false;
                        } else {
                            System.out.println("You have to introduce a positive number smaller than 120!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("You have to write a valid number!");
                        scanner.nextLine();
                    }
                }
                //-----------------------------Weight--------------------------------
                boolean wrongWeight = true;
                while (wrongWeight) {
                    try {
                        System.out.println("Write how much do you weight (in kg): ");
                        weight = scanner.nextFloat();
                        Float.toString(weight);
                        if (weight > 0 && weight < 400) {
                            wrongWeight = false;
                        } else {
                            System.out.println("You have to introduce a positive number smaller than 400!");
                        }
                    } catch (InputMismatchException ex) {
                        System.out.println("You have to introduce a positive number smaller than 400!");
                        scanner.nextLine();
                    }
                }
                //-----------------------------Height--------------------------------
                boolean wrongHeight = true;
                while (wrongHeight) {
                    try {
                        System.out.println("Write how tall are you (in meters): ");
                        height = scanner.nextFloat();
                        if (height > 0.5 && height < 2.5) {
                            wrongHeight = false;
                        } else {
                            System.out.println("You have to introduce a positive number bigger than 0.5 and smaller than 2.5!");
                        }
                    } catch (InputMismatchException ex) {
                        System.out.println("You have to introduce a positive number bigger than 0.5 and smaller than 2.5!");
                        scanner.nextLine();
                    }
                }
                bucle = false;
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
