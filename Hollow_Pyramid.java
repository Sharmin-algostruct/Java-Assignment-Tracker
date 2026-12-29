public class Main{
    public static void main(String[] args){

        int size_p = 5; 
        int i, j; 

        for (i = 1; i <= size_p; i++){
            for (j = 1; j <= size_p-i ; j++){
                System.out.print(" ");
            }
            for (j = 1; j<=i; j++){

                if (i == 3 || i== 4 ){
                    System.out.print("");
                }
            
                else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}




