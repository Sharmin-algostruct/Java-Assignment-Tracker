// Methode Overloading problem solving 



class calculation{
  int cal( int x, int y){
    int sum = x + y ; 
    int sub= x - y ;
    int div = x / y;
    int mul = x * y; 
    System.out.println("Sumation: " + sum);
    System.out.println("Subtraction: " + sub);
    System.out.println("Division: " + div);
    System.out.println("Multipication: "+mul);
    return 0; 
  }

  float cal (float m, float n){
    float mark = m - n; 
    System.out.println("Float Value: " + mark);
    return 0 ; 
  }

  int cal(int s){ 
    System.out.println("Intiger: " +s);
    return 0;
  }
}
public class overloading {
  public static void main (String[] args){
    calculation sout = new calculation();
    sout.cal(44, 22);
    sout.cal(23.4f, 12.05f);
    sout.cal(23);
  }
}