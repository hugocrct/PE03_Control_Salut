package Practiques.PE03_Control_Salut;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PE03HugoCarrasco {
    public static void main(String[] args) {
        boolean bucle = true;
        int option = -1;
        int yearsOld = 1001;
        String name = "";
        float weight = 1001;
        float height = 1001;
        String strHeight;
        Scanner scanner = new Scanner(System.in);
        boolean wrongHeight = true;
        boolean wrongName = true;
        boolean wrongYear = true;
        boolean yesNo = true;
        boolean wrongWeight = true;
        boolean validAnwser = false;
        float imc = 0;
        float fcme=220;
        float water=0;
        int yearBirth= 2025;
        while (bucle) {
            try {
                System.out.println("1) Write data.");
                System.out.println("2) Modify data.");
                System.out.println("3) View data.");
                System.out.println("0) Exit.");
                System.out.println("Choose an option:");
                option = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("-----------------------------------------------------------");
                System.out.println("Invalid option! Please write a number (0 or 3).");
                System.out.println("-----------------------------------------------------------");
                scanner.nextLine();
            }

            switch (option) {
                case 0:
                    bucle = false;
                    break;
                case 1:
                    System.out.println("-----------------------------------------------------------");
                    System.out.println("You have chosen option 1");
                    System.out.println("-----------------------------------------------------------");
                    //-----------------------------Name--------------------------------
                    while (wrongName) {
                        try {
                            System.out.println("What's your name? ");
                            name = scanner.next();
                            if (name.isEmpty()) {
                                System.out.println("You can't let this camp empty!!");
                            } else {
                                wrongName = false;
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("-----------------------------------------------------------");
                            System.out.println("You have to write a valid name!");
                            scanner.nextLine();
                            System.out.println("-----------------------------------------------------------");
                        }
                    }

                    //-----------------------------YO----------------------------------
                    System.out.println("-----------------------------------------------------------");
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
                            System.out.println("-----------------------------------------------------------");
                            System.out.println("You have to write a valid number!");
                            scanner.nextLine();
                            System.out.println("-----------------------------------------------------------");
                        }
                    }

                    //-----------------------------Weight--------------------------------
                    System.out.println("-----------------------------------------------------------");
                    wrongWeight = true;
                    while (wrongWeight) {
                        try {
                            System.out.println("Write how much do you weight (in kg): ");
                            weight = scanner.nextFloat();
                            if (weight > 0 && weight < 400) {
                                wrongWeight = false;
                            } else {
                                System.out.println("You have to introduce a positive number smaller than 400!");
                            }
                        } catch (InputMismatchException ex) {
                            System.out.println("-----------------------------------------------------------");
                            System.out.println("You have to introduce a positive number smaller than 400!");
                            scanner.nextLine();
                            System.out.println("-----------------------------------------------------------");
                        }
                    }
                    //-----------------------------Height--------------------------------
                    System.out.println("-----------------------------------------------------------");
                    scanner.nextLine();
                    while (wrongHeight) {
                        System.out.println("Write how tall are you (in meters): ");
                        strHeight = scanner.nextLine();
                        strHeight = strHeight.replace(',', '.');
                        try {
                            height = Float.parseFloat(strHeight);
                            if (height >= 0.5f && height <= 2.5f) {
                                wrongHeight = false;
                            } else {
                                System.out.println("You have to introduce a positive number bigger than 0.5 and smaller than 2.5!");
                            }
                        } catch (NumberFormatException ex) {
                            System.out.println("-----------------------------------------------------------");
                            System.out.println("Invalid input! Please try again with a number between '0.5' and '2.5'.");
                            System.out.println("-----------------------------------------------------------");
                        }
                    }
                    System.out.println("-----------------------------------------------------------");
                    yesNo = true;
                    try {
                        System.out.println("Do you want to go back to the main menu? (true/false)");
                        yesNo = scanner.nextBoolean();
                        if (!yesNo) {
                            bucle = false;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid anwser, going back onto the menu!");
                        scanner.nextLine();
                    }
                    break;
                    case 2:
                    System.out.println("-----------------------------------------------------------");
                    System.out.println("You have chosen option 2");
                    if (name.isEmpty() || yearsOld == 1001 || weight == 1001 || height == 1001) {
                        System.out.println("You have to write your data first!");
                        break;
                    } else {
                        System.out.println("Now you will have to choose what data do you want to modify:");
                        System.out.println("1) Name");
                        System.out.println("2) Age");
                        System.out.println("3) Weight");
                        System.out.println("4) Height");
                        System.out.println("Choose an option:");
                        try {
                            option = scanner.nextInt();
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input! Returning to main menu");
                            scanner.nextLine();
                            break;
                        }
                        switch (option) {
                            case 1:
                                wrongName = true;
                                while (wrongName) {
                                    try {
                                        System.out.println("What's your name? ");
                                        name = scanner.next();
                                        if (name.isEmpty()) {
                                            System.out.println("You can't let this camp empty!!");
                                        } else {
                                            wrongName = false;
                                        }
                                    } catch (InputMismatchException e) {
                                        System.out.println("-----------------------------------------------------------");
                                        System.out.println("You have to write a valid name!");
                                        scanner.nextLine();
                                        System.out.println("-----------------------------------------------------------");
                                    }
                                }
                                System.out.println("-----------------------------------------------------------");
                                System.out.println("Your name has changed succesfully, now you are: " + name);
                                System.out.println("-----------------------------------------------------------");
                                break;
                            case 2:
                                System.out.println("-----------------------------------------------------------");
                                wrongYear = true;
                                while (wrongYear) {
                                    try {
                                        System.out.println("Write how old are you now? ");
                                        yearsOld = scanner.nextInt();
                                        if (yearsOld > 0 && yearsOld <= 120) {
                                            wrongYear = false;
                                        } else {
                                            System.out.println("You have to introduce a positive number smaller than 120!");
                                        }
                                    } catch (InputMismatchException e) {
                                        System.out.println("-----------------------------------------------------------");
                                        System.out.println("You have to write a valid number!");
                                        scanner.nextLine();
                                        System.out.println("-----------------------------------------------------------");
                                    }
                                    System.out.println("-----------------------------------------------------------");
                                    System.out.println("Your age has changed succesfully, now you are: " + yearsOld + " years old");
                                    System.out.println("-----------------------------------------------------------");
                                }
                                break;
                            case 3:
                                System.out.println("-----------------------------------------------------------");
                                wrongWeight = true;
                                while (wrongWeight) {
                                    try {
                                        System.out.println("Write how much do you weight (in kg): ");
                                        weight = scanner.nextFloat();
                                        if (weight > 0 && weight < 400) {
                                            wrongWeight = false;
                                        } else {
                                            System.out.println("You have to introduce a positive number smaller than 400!");
                                        }
                                    } catch (InputMismatchException ex) {
                                        System.out.println("-----------------------------------------------------------");
                                        System.out.println("You have to introduce a positive number smaller than 400!");
                                        scanner.nextLine();
                                        System.out.println("-----------------------------------------------------------");
                                    }
                                    System.out.println("-----------------------------------------------------------");
                                    System.out.println("Your weight has changed succesfully, now you are: " + weight + " kg");
                                    System.out.println("-----------------------------------------------------------");
                                }
                                break;
                            case 4:
                                wrongHeight = true;
                                scanner.nextLine();
                                while (wrongHeight) {
                                    System.out.println("Write how tall are you (in meters): ");
                                    strHeight = scanner.nextLine();
                                    strHeight = strHeight.replace(',', '.');
                                    try {
                                        height = Float.parseFloat(strHeight);
                                        if (height >= 0.5f && height <= 2.5f) {
                                            wrongHeight = false;
                                            validAnwser = true;
                                        } else {
                                            System.out.println("You have to introduce a positive number bigger than 0.5 and smaller than 2.5!");
                                        }
                                    } catch (NumberFormatException ex) {
                                        System.out.println("Invalid input! Please try again with");
                                    }
                                    if (validAnwser) {
                                        System.out.println("-----------------------------------------------------------");
                                        System.out.println("Your height has changed succesfully, now you are: " + name + " metres");
                                        System.out.println("-----------------------------------------------------------");
                                    }
                                }
                                yesNo = true;
                                try {
                                    System.out.println("Do you want to go back to the main menu? (true/false)");
                                    yesNo = scanner.nextBoolean();
                                    if (yesNo == false) {
                                        bucle = false;
                                    }
                                } catch (InputMismatchException e) {
                                    System.out.println("Invalid answer, trying again...");
                                    scanner.nextLine();
                                }
                                break;
                        }
                    }
                    break;
                case 3:
                        System.out.println("-----------------------------------------------------------");
                        System.out.println("You have chosen option 3");
                        System.out.println("-----------------------------------------------------------");
                    //---------------------------IMC-----------------------------------------
                        imc= weight/height*height;
                        if (imc<=18.5){
                            System.out.println("Your IMC is 'low weight'");
                        }                  
                        else if (imc<=24.9 && imc>18.5){
                            System.out.println("Your IMC is 'average weight'");
                        }
                        else if (imc >= 25 && imc <= 29.9){
                            System.out.println("Your IMC is 'overweight'");
                        }
                        else {
                            System.out.println("Your IMC is 'obesity'");
                        }
                    //-------------------------------Expected maximum heart rate-------------------------
                    System.out.println("---------------------------------------------------------------");    
                    fcme=fcme-yearsOld;
                    System.out.println("Your expected maximum heart rate is " + fcme + " beats per seconds.");
                    //-----------------------------------Aigua recomanada----------------------------
                    System.out.println("-------------------------------------------------------------------");
                    water = (weight * 35) / 1000;
                    System.out.println("You must drink " + water + " litres of water a day.");
                    //----------------------------------Year of birth----------------------------------------
                    yearBirth= yearBirth-yearsOld;
                    System.out.println("You were born on the year " + yearBirth);
                    bucle = false;
                    break;
                default:
                    System.out.println("Invalid option, please choose again:");
                    break;
            }
        }
        scanner.close();
    }
}