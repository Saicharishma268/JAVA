import java.util.Arrays;
public class strings_1 {
    public static void main(String args[])
    {
        /*String s=new String("java");
        String s1="java";
        String s2="java";
        // string is immutable 
        // (===) ->(reprsents the reference whether they points to same refermce or not ),of the variable here strings which are in " " as both are same they both pointed to same refernce 
        // " " (literals) stores in string constant loop
        // by using new keyword two objects created where one is in heap memory and one in stirng constant loop 
        // NEW --> address will different from " " address 
        // equals checks the same values or not 
        System.out.println(s1==s2);
         System.out.println(s1==s);
          System.out.println(s2==s);
          System.out.println(s==s2);
        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s));


        String a1="java";
        a1=a1.concat(" programming");     // here still the new string cretaes in new reference the a1 updated to new refernce 
        System.out.println(a1); 

        String a2="java";
        a2.concat("programming");   // here the new string stores in another refernce in the memory but the a2 still points to old refernce 
        System.out.println(a2);*/

        //string methods


        String s1="java programming";
        String s2="JAVA programming";
        String s3=" python programming";
        String s4="python";
        String s5="java is fun,java is powerful";

        System.out.println(s1.length());
        System.out.println(s1.charAt(5));
        System.out.println(s1.equals(s2));
        System.out.println(s1.equalsIgnoreCase(s2));
        System.out.println(s1.indexOf('j'));
        System.out.println(s1.lastIndexOf('a'));
        System.out.println(s1.replace('a','p'));
        System.out.println(s1.replaceAll("p","z"));   // takes as string 
        System.out.println(s1.replaceFirst("a","m")); // takes as string
        System.out.println(s1.toUpperCase());
        //here everytime it changes from the original string if you store like s1=s1.toUpperCase() then
        // here next change will come from alr eady occured change



       s3=s3.trim();
       System.out.println(s3);
       System.out.println(s3.substring(7,15));
       System.out.println(s3.substring(5));
       System.out.println(s3.contains("python"));
       System.out.println(s3.compareTo(s4));
       char s6[]=s3.toCharArray();
       System.out.println(Arrays.toString(s6));
       String s7[]=s3.split(" ");
       System.out.println(Arrays.toString(s7));
       s1=s1.concat(s3);
       System.out.println(s1);
       System.out.println(s1.isEmpty());

       






        








    }
}
