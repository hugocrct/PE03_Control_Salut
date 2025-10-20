package Practiques.PE03_Control_Salut;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PE03HugoCarrasco {
    public static void main(String[] args) {
        // Declaration of all the variables that will be used throughout the program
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
        float bmi = 0;
        float fcme = 220;
        float water = 0;
        int yearBirth = 2025;

        // Main loop to repeatedly display the menu until the user decides to exit
        while (bucle) {
            try {
                System.out.println("1) Write data.");
                System.out.println("2) Modify data.");
                System.out.println("3) View data.");
                System.out.println("0) Exit.");
                System.out.println("Choose an option:");
                option = scanner.nextInt();
            } catch (InputMismatchException e) {
                // Alert of an invalid input when selecting a menu option
                System.out.println("-----------------------------------------------------------");
                System.out.println("Invalid option! Please write a number (0 or 3).");
                System.out.println("-----------------------------------------------------------");
                scanner.nextLine();
            }

            // Switch statement to handle the selected menu option
            switch (option) {
                case 0:
                    // Exit the program by stopping the main loop
                    bucle = false;
                    break;

                case 1:
                    // Option 1: Collect user data for the first time
                    // Input and validation of user's name
                    while (wrongName) {
                        try {
                            System.out.println("What's your name? ");
                            name = scanner.next();
                            if (name.isEmpty()) {
                                System.out.println("You can't leave this field empty!");
                            } else {
                                wrongName = false;
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("You have to write a valid name!");
                            scanner.nextLine();
                        }
                    }

                    // Input and validation of user's age
                    while (wrongYear) {
                        try {
                            System.out.println("Write how old are you: ");
                            yearsOld = scanner.nextInt();
                            if (yearsOld > 0 && yearsOld <= 120) {
                                wrongYear = false;
                            } else {
                                System.out.println("You must enter a positive number smaller than 120!");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("You have to write a valid number!");
                            scanner.nextLine();
                        }
                    }

                    // Input and validation of user's weight
                    wrongWeight = true;
                    while (wrongWeight) {
                        try {
                            System.out.println("Write your weight in kg: ");
                            weight = scanner.nextFloat();
                            if (weight > 0 && weight < 400) {
                                wrongWeight = false;
                            } else {
                                System.out.println("You must enter a positive number smaller than 400!");
                            }
                        } catch (InputMismatchException ex) {
                            System.out.println("Invalid input! Please enter a number smaller than 400.");
                            scanner.nextLine();
                        }
                    }

                    // Input and validation of user's height
                    scanner.nextLine();
                    while (wrongHeight) {
                        System.out.println("Write your height in meters: ");
                        strHeight = scanner.nextLine().replace(',', '.');
                        try {
                            height = Float.parseFloat(strHeight);
                            if (height >= 0.5f && height <= 2.5f) {
                                wrongHeight = false;
                            } else {
                                System.out.println("You must enter a number between 0.5 and 2.5 meters!");
                            }
                        } catch (NumberFormatException ex) {
                            System.out.println("Invalid input! Please enter a valid number.");
                        }
                    }

                    // Ask the user if they want to go back to the main menu
                    yesNo = true;
                    try {
                        System.out.println("Do you want to go back to the main menu? (true/false)");
                        yesNo = scanner.nextBoolean();
                        if (!yesNo) {
                            bucle = false;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid answer, returning to the menu.");
                        scanner.nextLine();
                    }
                    break;

                case 2:
                    // Option 2: Modify previously entered user data
                    if (name.isEmpty() || yearsOld == 1001 || weight == 1001 || height == 1001) {
                        System.out.println("You have to write your data first!");
                        break;
                    } else {
                        System.out.println("Select the data you want to modify:");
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
                                // Modify user's name
                                wrongName = true;
                                while (wrongName) {
                                    try {
                                        System.out.println("What's your name? ");
                                        name = scanner.next();
                                        if (name.isEmpty()) {
                                            System.out.println("You can't leave this field empty!");
                                        } else {
                                            wrongName = false;
                                        }
                                    } catch (InputMismatchException e) {
                                        System.out.println("You have to write a valid name!");
                                        scanner.nextLine();
                                    }
                                }
                                System.out.println("Your name has been updated to: " + name);
                                break;

                            case 2:
                                // Modify user's age
                                wrongYear = true;
                                while (wrongYear) {
                                    try {
                                        System.out.println("Write your new age: ");
                                        yearsOld = scanner.nextInt();
                                        if (yearsOld > 0 && yearsOld <= 120) {
                                            wrongYear = false;
                                        } else {
                                            System.out.println("You must enter a positive number smaller than 120!");
                                        }
                                    } catch (InputMismatchException e) {
                                        System.out.println("You have to write a valid number!");
                                        scanner.nextLine();
                                    }
                                    System.out.println("Your age has been updated to: " + yearsOld);
                                }
                                break;

                            case 3:
                                // Modify user's weight
                                wrongWeight = true;
                                while (wrongWeight) {
                                    try {
                                        System.out.println("Write your new weight in kg: ");
                                        weight = scanner.nextFloat();
                                        if (weight > 0 && weight < 400) {
                                            wrongWeight = false;
                                        } else {
                                            System.out.println("You must enter a positive number smaller than 400!");
                                        }
                                    } catch (InputMismatchException ex) {
                                        System.out.println("Invalid input! Please enter a number smaller than 400.");
                                        scanner.nextLine();
                                    }
                                    System.out.println("Your weight has been updated to: " + weight + " kg");
                                }
                                break;

                            case 4:
                                // Modify user's height
                                wrongHeight = true;
                                scanner.nextLine();
                                while (wrongHeight) {
                                    System.out.println("Write your new height in meters: ");
                                    strHeight = scanner.nextLine().replace(',', '.');
                                    try {
                                        height = Float.parseFloat(strHeight);
                                        if (height >= 0.5f && height <= 2.5f) {
                                            wrongHeight = false;
                                            validAnwser = true;
                                        } else {
                                            System.out.println("You must enter a number between 0.5 and 2.5 meters!");
                                        }
                                    } catch (NumberFormatException ex) {
                                        System.out.println("Invalid input! Please enter a valid number.");
                                    }
                                    if (validAnwser) {
                                        System.out.println("Your height has been updated to: " + height + " meters");
                                    }
                                }
                                break;
                        }

                        // Ask the user if they want to go back to the main menu
                        yesNo = true;
                        try {
                            System.out.println("Do you want to go back to the main menu? (true/false)");
                            yesNo = scanner.nextBoolean();
                            if (!yesNo) {
                                bucle = false;
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid answer, returning to the menu.");
                            scanner.nextLine();
                        }
                    }
                    break;

                case 3:
                    // Option 3: Display all collected data and calculated information
                    bmi = weight / (height * height);
                    if (bmi <= 18.5) {
                        System.out.println("Your BMI is classified as 'underweight'");
                    } else if (bmi <= 24.9 && bmi > 18.5) {
                        System.out.println("Your BMI is classified as 'normal weight'");
                    } else if (bmi >= 25 && bmi <= 29.9) {
                        System.out.println("Your BMI is classified as 'overweight'");
                    } else {
                        System.out.println("Your BMI is classified as 'obesity'");
                    }

                    System.out.println("Your name is: " + name);

                    // Calculate expected maximum heart rate
                    fcme = fcme - yearsOld;
                    System.out.println("Your expected maximum heart rate is: " + fcme + " beats per minute");

                    // Calculate recommended daily water intake
                    water = (weight * 35) / 1000;
                    System.out.println("Recommended water intake: " + water + " liters per day");

                    // Calculate year of birth
                    yearBirth = 2025 - yearsOld;
                    System.out.println("Your year of birth is: " + yearBirth);

                    // Ask the user if they want to go back to the main menu
                    yesNo = true;
                    try {
                        System.out.println("Do you want to go back to the main menu? (true/false)");
                        yesNo = scanner.nextBoolean();
                        if (!yesNo) {
                            bucle = false;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid answer, returning to the menu.");
                        scanner.nextLine();
                    }
                    break;

                default:
                    // Alert of an invalid menu selection
                    System.out.println("Invalid option, please choose again:");
                    break;
            }
        }

        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
