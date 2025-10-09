package Practiques.PE03_Control_Salut;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PE03HugoCarrasco {
    public static void main(String[] args) {
        boolean bucle = true;
        int option;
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
        boolean wrongWeight= true;
        boolean validAnwser=false;
        while (bucle) {
            System.out.println("1) Write data.");
            System.out.println("2) Modify data.");
            System.out.println("3) View data.");
            System.out.println("0) Exit.");
            System.out.println("Choose an option:");
            option = scanner.nextInt();

            switch (option) {
                case 0 :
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
                    System.out.println("-----------------------------------------------------------");
                    yesNo=true;
                    System.out.println("Do you want to go back to the main menu? (true/false)");
                    yesNo = scanner.nextBoolean();
                    if (yesNo==false) {
                        bucle = false;
                    }
                    }
                    break;
                case 2:
                    System.out.println("-----------------------------------------------------------");
                    System.out.println("You have chosen option 2");
                    if (name.isEmpty() || yearsOld == 1001 || weight == 1001 || height == 1001) {
                        System.out.println("You have to write your data first!");
                        break;
                    }
                    else {
                    System.out.println("Now you will have to choose what data do you want to modify:");
                    System.out.println("1) Name");
                    System.out.println("2) Age");
                    System.out.println("3) Weight");
                    System.out.println("4) Height");
                    System.out.println("Choose an option:");
                    option= scanner.nextInt();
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
                                        validAnwser= true;
                                    } else {
                                        System.out.println("You have to introduce a positive number bigger than 0.5 and smaller than 2.5!");
                                    }
                                } catch (NumberFormatException ex) {
                                    System.out.println("Invalid input! Please try again with");
                                }
                            if (validAnwser){
                            System.out.println("-----------------------------------------------------------");
                            System.out.println("Your height has changed succesfully, now you are: " + name + " metres");
                            System.out.println("-----------------------------------------------------------");
                        }
                    }
                    yesNo=true;
                    try{
                        System.out.println("Do you want to go back to the main menu? (true/false)");
                        yesNo = scanner.nextBoolean();
                        if (yesNo==false) {
                        bucle = false;}
                    }
                    catch(Exception e){
                        System.out.println("Invalid answer, trying again...");
                    }
                    }
                    break;
                }
                case 3:
                    System.out.println("-----------------------------------------------------------");
                    System.out.println("You have chosen option 3");
                    System.out.println("-----------------------------------------------------------");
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