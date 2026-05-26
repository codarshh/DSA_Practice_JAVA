import java.util.*;

public class pattern6 {
    public static void main(String[] args) {
      
      for(int i=0;i<4;i++){
        for(int j=0;j< 4;j++){
          if((i==0 || i==3) || (j==0 || j==3)){
          System.out.print("*"+" ");
          }
          else{
            System.out.print(" " + " "); // first space is for printing space and second space is for giving space 
          }
        }
        
        System.out.println();
      }
    }
}