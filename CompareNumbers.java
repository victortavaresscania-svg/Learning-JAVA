public class CompareNumbers {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java CompareNumbers <n1> <n2>");
            return;
        }
        double n1 = Double.parseDouble(args[0]);
        double n2 = Double.parseDouble(args[1]);

        if (Math.abs(n1 - n2) < 1e-9) {
            System.out.println("Equal (within tolerance).");
        } else if (n1 > n2) {
            System.out.println(n1 + " is larger than " + n2);
        } else {
            System.out.println(n2 + " is larger than " + n1);
        }
    }
}
