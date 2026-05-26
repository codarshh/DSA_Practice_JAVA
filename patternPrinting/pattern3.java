
import java.util.*;

public class pattern3 {
    public static void main(String[] args) {
      
      for(int i=1;i<=4;i++){
        for(int j=1;j<=4;j++){
          if(i%2==0){
            System.out.print((char)(i+64) + " ");
          }else{
            System.out.print((char)(i+96) + " ");
          }
        }
        System.out.println();
      }
    }
}