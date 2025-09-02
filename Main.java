public class Main{
    public static void main(String[] args){
        exercise10();
    }

    public static void exercise1(){
        System.out.println("Hello, World!");
        System.out.println("I am learning Java SE!");
    }

    public static void exercise2(String[] args){
        if (args.length < 4){
            System.out.println("Poucos argumentos inseridos");
        }
        else {
            int myage = Integer.parseInt(args[0]);
            double myheight = Double.parseDouble(args[1]);
            boolean ilikecoding = Boolean.parseBoolean(args[2]);
            char favChar = args[3].charAt(0);

            System.out.println("My age is: " + myage);
            System.out.println("My height is: " + myheight);
            System.out.println("I like coding?" + ilikecoding);
            System.out.println("Favorite Character: " + favChar);
        }      
    }

    public static void exercise3(){
        double a = 15;
        double b = 4;

        double sum = a + b;
        double difference = a - b;
        double product = a * b;
        double division = a / b;
        double remainder = a % b;

        System.out.println("sum: " + sum);
        System.out.println("difference: " + difference);
        System.out.println("product: " + product);
        System.out.println("division: " + division);
        System.out.println("remainder: " + remainder);
    }

    public static void exercise4(String[] args){
        if (args.length != 2){
            System.out.println("The items amount doesnt match");
        }
        else {
            int number1 = Integer.parseInt(args[0]);
            int number2 = Integer.parseInt(args[1]);
            if (number1 > number2){
                System.out.println("Number 1 is bigger");
            }
            else if (number2 > number1){
                System.out.println("Number 2 is bigger");
            }
            else {
                System.out.println("They are the same");
            }
        }

    }

    public static void exercise5(String[] args){
        if (args.length != 1){
            System.out.println("Não é possível indentificar");
        }
        else {
            String even = "Even";
            String odd = "Odd";
            int evenorodd = Integer.parseInt(args[0]);
            if (evenorodd % 2 != 0){
                System.out.println("The number is: " + odd);
            }
            else {
                System.out.println("The number is: " + even);
            }
        }
    }

    public static void exercise6(String[] args){
        int grade = Integer.parseInt(args[0]);
        String gradestring;

        if (grade >= 90){
            gradestring = "A";
        }
        else if (grade >= 75 && grade < 90){
            gradestring = "B";
        }
        else {
            gradestring = "C";
        }

        System.out.println("Grade is " + gradestring);
    }

    public static void exercise7(String[] args){
        int chosenvalue = Integer.parseInt(args[0]);
        switch (chosenvalue){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;            
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break; 
            default:
                System.out.println("Default");                                              
        }
        
    }

    public static void exercise8(){
        for (int i = 0; i <= 30; i++){
            if (i % 3 == 0){
                System.out.println(i);
            }
        }
    }

    public static void exercise9(){
        for (int i = 10; i >= 0; i--){
            System.out.println(i);
        }
        System.out.println("Blast off!");
    }

    public static void exercise10(){
        int i = 0;
        int inversesum = 10;
        while (i < 10){
            inversesum = 10 - i;
            i = i + 1;
            System.out.println(inversesum);

        }
    }
    // dd, sub, mul, div.
    public static void exercise11(String[] args){
        String operation = args[2];
        double number1 = Double.parseDouble(args[0]);
        double number2 = Double.parseDouble(args[1]);
        switch (operation){
            case "add":
                System.out.println(number1 + number2);
            case "sub":
                System.out.println(number1 - number2);
            case "mul":
                System.out.println(number1 * number2);
            case "div":
                System.out.println(number1 / number2);
        }
    }
}
