package power;
import java.util.Scanner;
public class square {
    
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int x,y,z,a,b,fourthroot,square,fifth,sixth,cuberoot;
        System.out.println("Enter the first number");        
    
x=in.nextInt();
  square=x*x;  
 System.out.println("The square of the number is="+square);        
       // System.out.println(square); 
        
  System.out.println("Enter the second number");        
         
y=in.nextInt();
   cuberoot=y*y*y; 
System.out.println("The cuberoot of the number is="+cuberoot);            
      //  System.out.println(cuberoot); 
        
        
  System.out.println("Enter the third number");        
    
z=in.nextInt();
        
fourthroot=z*z*z*z;
      //  System.out.println(squareroot); 
        
System.out.println("The fourthroot of the number is="+fourthroot);
        //System.out.println(fourthroot); 
 System.out.println("Enter the a number");        
           
  a=in.nextInt();  
fifth=a*a*a*a*a; 
System.out.println("The fifthroot of the number is="+fifth);            
//System.out.println(fifth);        
// System.out.println("The end result is="+fifth); 
   System.out.println("Enter the  number");        
                
 b=in.nextInt();
  sixth=b*b*b*b*b*b;  
 System.out.println("The sixthroot of the number is ="+sixth);           
//System.out.println(sixth);         
        //System.out.println("The sixth root is="+sixth);
    }
    
}