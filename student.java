import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class student {
    
    // static char a;
    // static String name;
    //  static int id;
    //  static double score;
    //  static int ser;
    //  static  Map<Integer,String> coll;
    public static void main(String[]args){
        char t;
        Scanner sca=new Scanner(System.in);
        
stu2 s=new stu2();

char ta;
// p = 0;

do{
    System.out.println("1.add");
System.out.println("2.view");
System.out.println("3.serch");
System.out.println("4.cal");

System.out.println("enter your choice ");
     int p=0;
     try{
     p=sca.nextInt();}
     catch (Exception e)
    {System.out.println("enter the correct number");}
     switch(p){
    case 1: s.input();
    break;
        case 2:
            System.out.println(s.see());
            break;
            case 3:s.serch();
            break;
                case 4:s.sco();
                break;
                default : System.out.println("enter the correct number");
}
System.out.println("enter choice");
ta=sca.next().charAt(0);
}while(ta!='q'&& ta!='Q');

    }

   
}
class stu2{
    Scanner sca=new Scanner(System.in);
      
     String name;
      int id;
      double score;
      int ser;
       Map<Integer,String> coll;
       char n;
       //char a=sca.next().charAt(0);
        void input(){
            try{
            System.out.println("enter your name");
            name=sca.nextLine();
            System.out.println("enter your score");
            score=sca.nextDouble();
             System.out.println("enter your id");
            id=sca.nextInt();
             
         coll =new HashMap<Integer,String>();
           coll.put(id, name);
           
             System.out.printf("you are successfully registered and your name and id and score are %s and %d and %f ",name,id,score);
            }
            catch(Exception e){
                 System.out.println("please enter the correct value");
            }
            finally{
                 System.out.println("Thank You");
            }
        }
        String see(){
return "your name "+ name+ " and id " +id +" and score" +score ;

        }
        void serch(){
            try{
           ser=sca.nextInt();
           for(Map.Entry<Integer,String>en:coll.entrySet()){
            int currentkey=en.getKey();
           if(ser==currentkey) 
        {
            System.out.println(this.name);
            System.out.println(this.score);
        }}}
        catch(Exception e){
            System.out.println("please enter the value"+ e);
        }
        finally{
            System.out.println("Thank You");
        }
        }
        void sco(){
             System.out.println("enter your score between 0 to 100");
             try{
             score=sca.nextDouble();}
             catch(Exception e){
                System.out.println("enter the correct number");
             }
             if(score>=0 && score <40)
                { System.out.println("low");}
               else if(score>=40 && score <70)
                  { System.out.println("medium");}
                 else if(score>= 70 && score <=100)
                  { System.out.println("high");}
                else  
                { System.out.println("invalid input");}
            }
            
        
    }


   