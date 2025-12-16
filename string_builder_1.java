public class string_builder_1 {
    public static void main(String args[])
    {

/// string builder not synchronisation 

        StringBuilder sb=new StringBuilder("java");
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        System.out.println(sb.append("programming"));
        System.out.println(sb.insert(4,"language"));
        System.out.println(sb.replace(0,4,"python"));
        sb.delete(6,14);
        System.out.println(sb);
        sb.deleteCharAt(1);
        System.out.println(sb);



       

       

     
    }
}
