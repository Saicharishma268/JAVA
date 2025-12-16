
class demo{
    static int x=10;
    int y=20;
    void display()
    {
        int z=30;
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
    }

}


public class all_variables_2 {

    public static void main(String args[])
    {
        System.out.println(demo.x);
         demo d=new demo();
         System.out.println(d.y);
         d.display();
    
    }
    
}
