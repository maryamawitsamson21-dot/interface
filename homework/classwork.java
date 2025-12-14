import java.util.Scanner;

public class classwork {
    public static void main(String[] args){
        String []lo={"addis","cat","dog"};
        for (int i=lo.length-1;i>=0;i--){
            System.out.println(lo[i]);
        }
int[]num={12,45,67,89,90};
int lar=num[0];
for(int i=1;i<num.length;i++){
    if(num[i]>lar){
        lar=num[i];
        

    }
}
System.out.println(lar);
String text="banana";
String find="na";
v h=new v();
int result=v.countSubstring(text,find);
System.out.println(find);
System.out.println(result);

}




    }
    class v{
        public static int countSubstring(String str ,String sub)
        {
            int count=0;
            int index=0;
            while((index=str.indexOf(sub,index))!=-1){
                count++;
                index+=sub.length();
            }
            return count;
        }
    }