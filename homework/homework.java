import java.util.InputMismatchException;
import java .util.Scanner;

public class homework {
    public void main(String[]args){
        System.out.println("1.Addition");
        System.out.println("2.sub");
        System.out.println("3.mul");
        System.out.println("4.div");
        System.out.println("5.quit");
        
        Scanner obj=new Scanner(System.in);
        calculator o=new calculator();
        System.out.println("if you want to get in the loop,only press y");
        char c;
        char y;
        c=obj.next().charAt(0);
        if (c=='y'){
            int choice=0;

        do{
            System.out.println("enter your choice");
           //choice=obj.nextInt();
            try{
                choice=obj . nextInt();
                
                
        }
        catch(InputMismatchException e){
            System.out.println("you have only enter enter an integer number  "+ e);
            break;
        }
         
         System.out.println("enter the first no");

         double a=obj.nextDouble();
         System.out.println("enter the second no");
        double b=obj.nextDouble();
         switch(choice){
            case 1:
               System.out.println(o.Addition(a,b));
               break;
               case 2:
                 System.out.println(o.sub(a,b));
                 break; 
                 case 3:
                 System.out.println(o.mul(a,b));
                 break; 
                 case 4:
                 System.out.println(o.div(a,b));
                 break;
                 
                 
                 case 5:
                break;
                 default:{System.out.println("wrong number");}
                 }
System.out.println("if you want to continue enter a value otherthan q and  Q");
y=obj.next().charAt(0);
         
        }
        while(y!='q'&&y!='Q');}
else{
    System.out.println("have a good day");
}
        
        
    }
        

    
    
    
    
}
class calculator{
    public double Addition(double a,double b)
    {
        return a+b;
    }
    public double sub(double a,double b)
    {
        return a-b;
    }
    public double mul(double a,double b)
    {
        return a*b;
    }
    public double div(double a,double b)
    {
        return a/b;
    }

}
