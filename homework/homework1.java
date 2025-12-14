

import java.util.Scanner;

public class homework1 {
    public static void main(String[] args) {
         char p;
         Scanner input=new Scanner(System.in);
        do
        {
         System.out.println("1.tem");
          System.out.println("2.wei");
           System.out.println("3.dis");
            System.out.println("4.Exit");
            
            int i=input.nextInt();
           
            switch (i){
                case 1:
                    System.out.println("a.c to f");
                    System.out.println("b.f to c");
                    //Scanner inpu=new Scanner(System.in);
                    System.out.println("enter your choice");
                    char m=input.next().charAt(0);
                 double ni;
                  System.out.println("enter your number");
            ni=input.nextDouble();
             
            if(m=='a'||m=='A'){
                double k=(9*ni/5)+32;
                System.out.println(k);

            }
             if(m=='b'||m=='B'){
                double k=(9*ni/5)+32;
                System.out.println(k);

            }
            

         break;
            case 2:
                System.out.println("a.kg to p");
                System.out.println("b.p to kg");
                System.out.println("enter your choice");
                    char j=input.next().charAt(0);
                    System.out.println("enter your number");
//Scanner inp=new Scanner(System.in);
            double niu=input.nextDouble();
           
            if(j=='a'||j=='A'){
                 double k=niu/1000;
                System.out.println(k);

            }
             if(j=='b'||j=='B'){
                  double k=niu*1000;
                System.out.println(k);

            }
            break;
            case 3:
                System.out.println("a.m to km");
                System.out.println("b.km to m");
//Scanner ino=new Scanner(System.in);
 
          
           System.out.println("enter your choice");
            char l=input.next().charAt(0);
            System.out.println("enter your number");
              double n=input.nextDouble();
            if(l=='a'||l=='A'){
                 double k=n*1000;
                System.out.println(k);

            }
             if(l=='b'||l=='B'){
                 double k=n/1000;
                System.out.println(k);

            }
            break;
case 4: 
          System.out.println("good bye!");
        break;
     

        }
        System.out.println("do you want to continue");
         p=input.next().charAt(0);
      
     
       
    }
     
  while(p!='q'&&p!='Q');
    
input.close();
}
}

