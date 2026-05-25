package patternPrinting; // 1. Added package statement at the very top

public class pattern1 { // 2. Class name matches 'pattern1.java' exactly
    public static void printPattern(int n) {
        for (int row = 1; row <= 2 * n - 1; row++) {
            int totalColsInRow;
            if (row <= n) {
                totalColsInRow = row;
            } else {
                totalColsInRow = 2 * n - row;
            }

            for (int col = 1; col <= totalColsInRow; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 5;
        printPattern(n);
    }
}









// package patternPrinting; // Package declaration folder name se match hona chahiye

// public class pattern1 {
//     public static void printPattern(int n) {
//         // Outer loop: Yeh decide karta hai ki total kitni lines (rows) print hongi.
//         // Agar n = 5 hai, toh total (2 * 5 - 1) = 9 rows print hongi.
//         for (int row = 1; row <= 2 * n - 1; row++) {
            
//             int totalColsInRow;
            
//             // Logic: Diamond ki upar wali halfe me stars badhte hain, aur niche kam hote hain.
//             if (row <= n) {
//                 // Agar row number 'n' se chota ya barabar hai (row 1 se 5),
//                 // toh jitna row number hai, utne hi stars print honge.
//                 totalColsInRow = row;
//             } else {
//                 // Agar row number 'n' se bada hai (row 6 se 9),
//                 // toh stars kam karne ke liye formula use hoga: 2 * n - row.
//                 // Example: row 6 ke liye -> 2 * 5 - 6 = 4 stars print honge.
//                 totalColsInRow = 2 * n - row;
//             }

//             // Inner loop: Yeh loop har ek row ke andar stars (* ) print karta hai.
//             // Yeh tab tak chalega jab tak 'col' ki value 'totalColsInRow' ke barabar nahi ho jaati.
//             for (int col = 1; col <= totalColsInRow; col++) {
//                 System.out.print("* ");
//             }

//             // Line Change: Jab ek row ke saare stars print ho jayein,
//             // toh cursor ko agli line par bhejne ke liye empty println() use kiya hai.
//             System.out.println();
//         }
//     }

//     public static void main(String[] args) {
//         int n = 5; // Yahan se aap pattern ki size badal sakte hain
//         printPattern(n); // Function ko call kiya pattern print karne ke liye
//     }
// }
