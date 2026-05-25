public class pattern2 {
    static void pattern28(int n) {
        // Outer loop: Total rows handle karne ke liye (1 se lekar 2*n - 1 tak)
        for (int row = 1; row <= 2 * n - 1; row++) {
            int totalColsInRow;
            
            if (row > n) {
                totalColsInRow = 2 * n - row;
            } else {
                totalColsInRow = row;
            }
            
            int noofSpaces = n - totalColsInRow;

            for (int s = 0; s < noofSpaces; s++) {
                System.out.print(" ");
            }

            for (int col = 0; col < totalColsInRow; col++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 5; 
        pattern28(n); 
    }
}
