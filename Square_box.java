import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        System.out.println("Perttern: Square");
        System.out.println();

        Scanner input = new Scanner (System.in);

        System.out.print(" Enter the Size of Square: ");
        int Size = input.nextInt();

        for (int i = 1; i<=Size; i++){
            for (int j = 1; j<=Size; j++){

// 1st row and last row print 
                if (i == 1 || i == Size){
                    System.out.print("- ");
                }
// 1st column and last column print
                else if (j == 1 || j == Size){
                    System.out.print("| ");
                }
 // middele cell print , like a empty                   
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}