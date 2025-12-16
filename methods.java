class Add{
     static int add(int a,int b)
    {
        return (a+b);
    }
     int addition(int a ,int b)
     {
          return (a+b);

     }
}

public class methods {
    public static void main(String args[])
    {
        int x=Add.add(3,6);
        System.out.println(x);
        Add obj=new Add();
        int ans= obj.addition(4,5);
         System.out.println(ans);
    }
    
}

