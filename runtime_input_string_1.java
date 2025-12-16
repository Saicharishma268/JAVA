public class runtime_input_string_1 {
  
    public static void main(String args[])
    {
        //String s1=args[0];
        //String s2=args[1];
        //System.out.println("string: "+s1+s2);


        //int a=Integer.parseInt(args[0]);
        //int b=Integer.parseInt(args[1]);
        //System.out.println("sum: "+(a+b));
        if(args.length == 0)
        {
            System.out.println("args is empty");
        }
        else
        {
        for(int i=0;i<args.length;i++)
        {
            System.out.println("output: "+args[i]);
        }
        }
    }
}
