import java.util.Scanner;
import java.io.IOException;
import java.util.Random;
public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    public static void main(String[] args) throws InterruptedException, IOException {
        //variables
        String anyKey;
        int dice, typeDice;
        boolean exit = false, advSettings = false;

        //welcome message
        welcome();
        while(!exit){
            //options of dice
            System.out.println("\nDices available:");
            System.out.println("-".repeat(16));
            System.out.println("1 - d4 || 2 - d6 || 3 - d20\n");
            System.out.println("press 4 to exit");
            System.out.print("Choose the number of the dice to be rolled: ");
            dice = scanner.nextInt();
            //more settings - advantage or disadvantage roll
            if(dice != 0 && dice < 4){
                System.out.println("\nAdd advanced settings? (Y/N): ");
                scanner.nextLine();
                advSettings = scanner.nextLine().trim().toUpperCase().contains("Y");  
            }

            switch (dice) {
            case 1 ->{
                typeDice = 5;
                rollDice(advSettings, typeDice);
            }
            case 2 ->{
                typeDice = 7;
                rollDice(advSettings, typeDice);
            }
            case 3 ->{
                typeDice = 21;
                rollDice(advSettings, typeDice);
            }
            case 4 ->{
                System.out.println("-".repeat(40));
                System.out.println("\nThank you for using the D&D Dice Roller.");
                System.out.println("Until next RPG session!");
                exit = true;
            }
            default ->{
                clearScreen();
                System.out.println("\nInvalid choice, please try again.");
                System.out.println("Press any key and then Enter to return.");
                scanner.next();
                anyKey = scanner.nextLine();
                clearScreen();
            }
        }
        }
        scanner.close();
    }
    static void clearScreen() throws InterruptedException, IOException{
        //variables
        //get the OS
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")){
            //for Windows:
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        }
        else{
            //for Linux or macOS
            new ProcessBuilder("sh", "-c","clear").inheritIO().start().waitFor();
        }
    }
    static void welcome(){
        String aplication = "RPG Dice Roller", symbol = "=";
        System.out.printf("%s", symbol.repeat(30));
        System.out.println();
        System.out.printf("%s\n", aplication);
        System.out.printf("%s", symbol.repeat(30));
    }
    static void rollDice(boolean advSettings, int typeDice) throws InterruptedException, IOException{
        clearScreen();
        //variables
        int advDisvantage = 0, howMany, dice, result = 0, advResult, disResult;

        //ask how many dices and check if it's a negative number or zero
        do{
            System.out.println("How many dices: ");
            howMany = scanner.nextInt();
            if(howMany <= 0){
                System.out.println("This number is invalid, please enter a number equal to or greater than 1.");
            }
        }while(howMany <= 0);
            
        //rolling dice
        for(int i = 1; i <= howMany; i++){
            dice = random.nextInt(1, typeDice);
            printDie(dice, typeDice);
            System.out.printf("Dice %d: %d\n", i, dice);
            result += dice;
        }System.out.println("Result: "+ result);

        //check if it has a disvantage or advantage
        if(advSettings){
            do{
                System.out.println("\n1 - Advantage || 2 - Disvantage");
                advDisvantage = scanner.nextInt();
                switch(advDisvantage){
                    case 1 -> {
                        //call advantageDisvantage method
                        advResult = advantageDisvantage(result, typeDice, howMany);
                        //compare the results and show the highest
                        if(advResult < result){
                            System.out.printf("\nYour advantage result is: %d", result);
                        }
                        else{
                            System.out.printf("\nYour advantage result is: %d", advResult);
                        }
                    }
                    case 2 -> {
                        disResult = advantageDisvantage(result, typeDice, howMany);
                        //compare the results and show the lower
                        if(disResult > result){
                            System.out.printf("\nYour disvantage result is: %d", result);
                        }
                        else{
                            System.out.printf("\nYour disvantage result is: %d", disResult);
                        }
                    }
                    default -> {
                        System.out.println("\nPlease, enter 1 or 2");
                        System.out.println("Press any key and Enter to continue.");
                        scanner.nextLine();
                        String anyKey = scanner.nextLine();
                    }
                }
            }while(advDisvantage == 0 || advDisvantage > 2);
        }
        System.out.println("\n\nPress any key and then Enter to return.");
        scanner.next();
        String anyKey = scanner.nextLine();
        clearScreen();
    }
    static int advantageDisvantage(int result, int typeDice, int howMany){
        //variables
        int advResult = 0, diceResult;
        for(int i = 1; i <= howMany; i++){
            diceResult = random.nextInt(1, typeDice);
            printDie(diceResult, typeDice);
            System.out.printf("2° roll - Dice %d: %d\n", i, diceResult);
            advResult += diceResult;
        }System.out.println("Result: "+ advResult);
        return advResult;
    }
    static void printDie(int dice, int typeDice){
        if (typeDice == 7){
            String dice1 = """
                     --------
                    |        |
                    |   ██   |
                    |        |
                     --------
                    """;
            String dice2 = """
                     --------
                    | ██     |
                    |        |
                    |     ██ |
                     --------
                    """;
            String dice3 = """
                     --------
                    | ██     |
                    |   ██   |
                    |     ██ |
                     --------
                    """;
            String dice4 = """
                     --------
                    | ██  ██ |
                    |        |
                    | ██  ██ |
                     --------
                    """;
            String dice5 = """
                     --------
                    | ██  ██ |
                    |   ██   |
                    | ██  ██ |
                     --------
                    """;
            String dice6 = """
                     --------
                    | ██  ██ |
                    | ██  ██ |
                    | ██  ██ |
                     --------
                    """;
            switch (dice) {
                case 1 -> System.out.print(dice1);
                case 2 -> System.out.print(dice2);
                case 3 -> System.out.print(dice3);
                case 4 -> System.out.print(dice4);
                case 5 -> System.out.print(dice5);
                case 6 -> System.out.print(dice6);
            }
        }
        if (typeDice == 21){
            String dice1 = """
                     ◢■■■◣
                    ■   1  ■
                     ◥■■■◤
                    """;
            String dice2 = """
                     ◢■■■◣
                    ■   2  ■
                     ◥■■■◤
                    """;
            String dice3 = """
                     ◢■■■◣
                    ■   3  ■
                     ◥■■■◤
                    """;
            String dice4 = """
                     ◢■■■◣
                    ■   4  ■
                     ◥■■■◤
                    """;
            String dice5 = """
                     ◢■■■◣
                    ■   5  ■
                     ◥■■■◤
                    """;
            String dice6 = """
                     ◢■■■◣
                    ■   6  ■
                     ◥■■■◤
                    """;
            String dice7 = """
                     ◢■■■◣
                    ■   7  ■
                     ◥■■■◤
                    """;
            String dice8 = """
                     ◢■■■◣
                    ■   8  ■
                     ◥■■■◤
                    """;
            String dice9 = """
                     ◢■■■◣
                    ■   9  ■
                     ◥■■■◤
                    """;
            String dice10 = """
                     ◢■■■◣
                    ■  10  ■
                     ◥■■■◤
                    """;
            String dice11 = """
                     ◢■■■◣
                    ■  11  ■
                     ◥■■■◤
                    """;
            String dice12 = """
                     ◢■■■◣
                    ■  12  ■
                     ◥■■■◤
                    """;
            String dice13 = """
                      
                     ◢■■■◣
                    ■  13  ■
                     ◥■■■◤
                    """;
            String dice14 = """
                     ◢■■■◣
                    ■  14  ■
                     ◥■■■◤
                    """;
            String dice15 = """
                     ◢■■■◣
                    ■  15  ■
                     ◥■■■◤
                    """;
            String dice16 = """
                     ◢■■■◣
                    ■  16  ■
                     ◥■■■◤
                    """;
            String dice17 = """
                     ◢■■■◣
                    ■  17  ■
                     ◥■■■◤
                    """;
            String dice18 = """
                     ◢■■■◣
                    ■  18  ■
                     ◥■■■◤
                    """;
            String dice19 = """
                     ◢■■■◣
                    ■  19  ■
                     ◥■■■◤
                    """;
            String dice20 = """
                     ◢■■■◣
                    ■  20  ■
                     ◥■■■◤
                    """;
            switch (dice) {
                case 1 -> System.out.print(dice1);
                case 2 -> System.out.print(dice2);
                case 3 -> System.out.print(dice3);
                case 4 -> System.out.print(dice4);
                case 5 -> System.out.print(dice5);
                case 6 -> System.out.print(dice6);
                case 7 -> System.out.print(dice7);
                case 8 -> System.out.print(dice8);
                case 9 -> System.out.print(dice9);
                case 10 -> System.out.print(dice10);
                case 11 -> System.out.print(dice11);
                case 12 -> System.out.print(dice12);
                case 13 -> System.out.print(dice13);
                case 14 -> System.out.print(dice14);
                case 15 -> System.out.print(dice15);
                case 16 -> System.out.print(dice16);
                case 17 -> System.out.print(dice17);
                case 18 -> System.out.print(dice18);
                case 19 -> System.out.print(dice19);
                case 20 -> System.out.print(dice20);
            }
        }
    }
}

