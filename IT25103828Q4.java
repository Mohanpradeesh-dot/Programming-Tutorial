public class IT25103828Q4 {
    public static void main(String[] args) {

        
        //Using WHILE loop (Rectangle)

        int row = 1;

        while (row <= 5) {          // 5 rows
            int col = 1;

            while (col <= 5) {      // 5 stars in each row
                System.out.print("* ");
                col++;
            }

            System.out.println();   // move to next line
            row++;
        }

        System.out.println(); // space between figures

        //Using FOR loop (Triangle)

        for (int i = 1; i <= 5; i++) {       // rows
            for (int j = 1; j <= i; j++) {   // stars
                System.out.print("* ");
            }
            System.out.println();            // next line
        }
    }
}
