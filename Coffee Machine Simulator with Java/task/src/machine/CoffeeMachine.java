package machine;

import java.util.Scanner;

public class CoffeeMachine {
    static int dollars = 550;
    static int water = 400;
    static int milk = 540;
    static int beans = 120;
    static int dispoCups = 9;

    enum MachineStatus {
        START,
        EXIT,
        BUY,
        FILL,
        TAKE,
        REMAINING,
        BACK,
        CLEAN
    };

    public static void printMissingIngredient(String ingredient) {
        System.out.format("Sorry, not enough %s!", ingredient);
        System.out.println();
        System.out.println("Write action (buy, fill, take, clean, remaining, exit):");
    }

    public static void displayMachineState(){
        System.out.println("The coffee machine has:");
        System.out.format("%d ml of water",  water );
        System.out.println();
        System.out.format("%d ml of milk", milk );
        System.out.println();
        System.out.format("%d g of coffee beans", beans );
        System.out.println();
        System.out.format("%d disposable cups", dispoCups );
        System.out.println();
        System.out.format("$%d of money", dollars);
        System.out.println();
    }

    static int countBuy = 0;

    public static CoffeeType buyCoffee(int coffeeType) {

        countBuy += 1;
        return switch (coffeeType) {
            case 1 -> new CoffeeType("espresso", 250, 0, 16, 4);
            case 2 -> new CoffeeType("latte", 350, 75, 20, 7);
            case 3 -> new CoffeeType("cappuccino", 200, 100, 12, 6);
            default -> throw new RuntimeException("Unknown coffee type");
        };
    }

    public static void calculWhenICanBuy ( int coffeeType){
        System.out.println("I have enough resources, making you a coffee!");
        System.out.println();
        CoffeeType poupi = buyCoffee(coffeeType);
        water -= poupi.water;
        milk -= poupi.milk;
        beans -= poupi.beans;
        dollars += poupi.money;
        dispoCups -= 1;
        System.out.println("Write action (buy, fill, take, clean, remaining, exit):");
    }

    public static void main (String[]args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Write action (buy, fill, take, clean, remaining, exit):");

            MachineStatus currentStatus = MachineStatus.START;
            while (currentStatus != MachineStatus.EXIT) {
                String actionInputChoose = scanner.nextLine();
                System.out.println();


                if (actionInputChoose.equals("buy")) {
                    if (countBuy >= 10) {
                        System.out.println("I need cleaning!");
                        System.out.println();
                    }
                    else {

                    currentStatus = MachineStatus.BUY;
                    System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu: ");
                    String actionInputChooseSelected = scanner.nextLine();

                    if (actionInputChooseSelected.equals("back")) {
                        currentStatus = MachineStatus.BACK;
                        continue;
                    }

                    int coffeeTypeInt = Integer.parseInt(actionInputChooseSelected);

                    if (actionInputChooseSelected.equals("1")) {
                        if (water >= 250 && beans >= 16) {
                            calculWhenICanBuy(coffeeTypeInt);
                        } else if (water < 250) {
                            printMissingIngredient("water");
                        } else if (beans < 16) {
                            printMissingIngredient("beans");
                        }
                    } else if (actionInputChooseSelected.equals("2")) {
                        if (water >= 350 && milk >= 75 && beans >= 20) {
                            calculWhenICanBuy(coffeeTypeInt);
                        } else if (water < 350) {
                            printMissingIngredient("water");
                        } else if (milk < 75) {
                            printMissingIngredient("milk");
                        } else if (beans < 20) {
                            printMissingIngredient("beans");
                        }
                    } else if (actionInputChooseSelected.equals("3")) {
                        if (water >= 200 && milk >= 100 && beans >= 12) {
                            calculWhenICanBuy(coffeeTypeInt);
                        } else if (water < 2000) {
                            printMissingIngredient("water");
                        } else if (milk < 100) {
                            printMissingIngredient("milk");
                        } else if (beans < 12) {
                            printMissingIngredient("beans");
                        }
                    }

                    }

                } else if (actionInputChoose.equals("fill")) {
                    currentStatus = MachineStatus.FILL;
                    System.out.println("Write how many ml of water you want to add: ");
                    int addWater = scanner.nextInt();
                    System.out.println("Write how many ml of milk you want to add:");
                    int addMilk = scanner.nextInt();
                    System.out.println("Write how many grams of coffee beans you want to add:");
                    int addBeans = scanner.nextInt();
                    System.out.println("Write how many disposable cups you want to add: ");
                    int addCups = scanner.nextInt();
                    System.out.println();
                    System.out.println("Write action (buy, fill, take, clean, remaining, exit):");

                    water += addWater;
                    milk += addMilk;
                    beans += addBeans;
                    dispoCups += addCups;

                } else if (actionInputChoose.equals("take")) {
                    currentStatus = MachineStatus.TAKE;

                    System.out.format("I gave you $%d", dollars);
                    System.out.println();

                    dollars = 0;

                } else if (actionInputChoose.equals("remaining")) {
                    currentStatus = MachineStatus.REMAINING;
                    displayMachineState();
                    System.out.println();
                    System.out.println("Write action (buy, fill, take, clean, remaining, exit):");

                } else if (actionInputChoose.equals("exit")) {
                    currentStatus = MachineStatus.EXIT;

                } else if (actionInputChoose.equals("clean")) {
                    currentStatus = MachineStatus.CLEAN;
                    countBuy = 0;
                    System.out.println("I have been cleaned!");
                    System.out.println();
                }
            }
            scanner.close();
        }
    }

