public class IT25103828Q3 {

    // Method to check whether number is even or odd
    public static boolean findEvenOrOdd(int i) {
        if (i % 2 == 0) {
            return true;   // Even
        } else {
            return false;  // Odd
        }
    }

    public static void main(String[] args) {

        int number = 8;

        boolean result = findEvenOrOdd(number);

        if (result == true) {
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }
    }
}
