public class IT25103828Q1 {
    public static void main(String[] args) {

        // a) Declare variables
        int miles, yards;
        double kilometers;

        // b) Initialize values for a marathon
        miles = 26;
        yards = 385;

        // c & d) Calculate kilometers and store the result
        kilometers = (miles + yards / 1760.0) * 1.609;

        // Output the result
        System.out.println("Marathon distance in kilometers: " + kilometers);
    }
}