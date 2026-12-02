import java.util.Scanner;


public class PatternPrinter {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int menuChoice;
        int n;
        int height;

        while (true) {

            System.out.println("Welcome !\n");
            System.out.println("1. Multiplication Table\n" +
                    "2. FizzBuzz\n" +
                    "3. Patterns\n" +
                    "4. Exit");

            do {
                System.out.println("Choose below: ");
                if (scanner.hasNextInt()) {
                    menuChoice = scanner.nextInt();
                    if (menuChoice < 1 || menuChoice > 4) {
                        System.out.println("Invalid option, try again.");
                    }
                } else {
                    scanner.next();
                    System.out.println("That's not a number, try again !");
                    menuChoice = 0;
                }

            } while (menuChoice < 1 || menuChoice > 4);

            if (menuChoice == 4) {
                break;
            }

            if(menuChoice == 1){
                do {
                    System.out.println("Type in a number: ");
                    if (scanner.hasNextInt()) {
                        n = scanner.nextInt();
                        if (n < 1) {
                            System.out.println("Invalid number,must be 1 or greater. Try again.");
                        }
                    } else {
                        scanner.next();
                        System.out.println("That's not a number, try again !");
                        n = 0;
                    }

                } while (n < 1);

                for(int i = 1; i <= n; i++){
                    for (int j = 1; j <= n; j++){
                        System.out.printf("%4d" ,i*j);
                    }
                    System.out.println();
                }
                System.out.println();
            }else if (menuChoice == 2){
                for(int i = 1; i <= 100; i++){
                    if(i % 3 == 0 && i % 5 == 0){
                        System.out.println("FizzBuzz");
                    } else if (i % 3 == 0) {
                        System.out.println("Fizz");
                    } else if (i % 5 == 0) {
                        System.out.println("Buzz");
                    }else {
                        System.out.println(i);
                    }
                }
                
            } else if (menuChoice == 3) {
                do{
                    System.out.println("Enter the height: ");
                    if(scanner.hasNextInt()){
                        height = scanner.nextInt();
                        if(height < 1){
                            System.out.println("Invalid height, try again !");
                        }
                    }else {
                        scanner.next();
                        System.out.println("That's not a number, try again !");
                        height = 0;
                    }
                }while (height < 1);

                for(int row = 1; row <= height; row++){
                    for(int star = 1; star <= row; star++){
                        System.out.print("*");
                    }
                    System.out.println();
                }

                System.out.println();

                for(int row = 1; row <= height; row++){
                    for(int star = 1; star <= height; star++){
                        if(row == 1 || row == height || star == 1 || star ==height){
                            System.out.print("*");
                        } else{
                        System.out.print(" ");
                        }

                    }
                    System.out.println();
                }
                System.out.println();

                for(int row = 1; row <= height; row++){
                    for(int space = 1; space <= height - row; space++){
                        System.out.print(" ");
                    }
                    for(int star = 1; star <= row *2 -1; star++){
                        System.out.print("*");
                    }

                    System.out.println();
                    System.out.println();
                }

                }




        }

        scanner.close();
    }
}