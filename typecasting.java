public class typecasting {
    public static void main(String args[])
    {
        //smaller -->higher (widening)
        int a=10;
        double b=a;
        System.out.println(b);

        //higher to smaller  (narrowing)

        double c=10.9;
        int d=(int)c;
        System.out.println(d);


    }
}
