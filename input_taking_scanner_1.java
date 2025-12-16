import java.util.Scanner;
public class input_taking_scanner_1 {
    public static void main(String[] args)
    {
         Scanner sc=new Scanner(System.in);
         int a=sc.nextInt();
         float b=sc.nextFloat();
         short c=sc.nextShort();
         char d=sc.next().charAt(0);
         sc.nextLine();
         String s1=sc.nextLine();
         //sc.nextLine();
         String s2=sc.nextLine();
         boolean r=sc.nextBoolean();
         System.out.println("int "+a);
         System.out.println("float "+b);
        System.out.println("short "+c);
         System.out.println("char "+d);
          System.out.println("string s1 "+s1);
           System.out.println("string s2 "+s2);
           System.out.println("bool: "+r);


    }
    
    
}
