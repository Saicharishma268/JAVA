//all the syntaxes for if conditions and loops are same as cpp
//import java.util.Scanner;
import java.util.Arrays;
public class loops_arrays {
    public static void main(String args[])
        {
           //compile time initialisation
/* 
              int a[]={10,20,30,40,50};

              for(int i=0;i<a.length;i++)
              {
               System.out.println(a[i]);
              }*/

              //runtime initialisation
              //Scanner sc=new Scanner(System.in);
            /*   int n=sc.nextInt();
              int b[]=new int[n];

              for(int i=0;i<b.length;i++)
              {
                b[i]=sc.nextInt();
              }
              for(int c:b)
              {
                System.out.println(c);
              }

              //run time initilaisation 2

              int k=sc.nextInt();
              char e[]=new char[k];
              for(int i=0;i<e.length;i++)
              {
                e[i]=sc.next().charAt(0);
              }

              for(char d:e)
              {
                System.out.println(d);
              }

              sc.close();
            






              //multidimensional arrays

              int s[][]=
              {
                {1,2,3},{4,5,6},{7,8,9}
              };

              // for each loop for multidimensinal arrays
              
             for(int ar[]:s)
              {
                for(int m:ar)
                {
                  System.out.print(m+" ");
                }
                System.out.println();

              }

                // normal for loop for multidimensioanl array

                for(int i=0;i<s.length;i++)
                {
                  for(int j=0;j<s[i].length;j++)
                  {
                    System.out.print(s[i][j]+" ");
                  }
                  System.out.println();
                }*/

            
                //taking row and column size from the user 
              /*   int row=sc.nextInt();
                int column=sc.nextInt();
                int arr[][]=new int[row][column];

                for(int i=0;i<row;i++)
                {
                  for(int j=0;j<column;j++)
                  {
                    arr[i][j]=sc.nextInt();
                  }
                }

                for(int k[]:arr)
                {
                  for(int a:k)
                  {
                    System.out.print(a+" ");
                  }
                  System.out.println();
                }*/



                // by using arrays class

                /*int a[]={10,20,60,40,30};
                System.out.println(Arrays.toString(a));

                //sort 
                Arrays.sort(a);
                System.out.println(Arrays.toString(a));

                 Arrays.sort(a,0,4);
                 System.out.println(Arrays.toString(a));

                 //fill
                 Arrays.fill(a,20);
                 System.out.println(Arrays.toString(a));

                 // to copy into a new array
                 int newarr[]=Arrays.copyOf(a,10);
                 System.out.println(Arrays.toString(newarr));

                 // binary search
                 System.out.println(Arrays.binarySearch(a,30));   //----> returns the index

                 //equal
                 System.out.println(Arrays.equals(a,newarr));*/


                 int arr1[][]={{1,2,3},{4,5,6}};
                 int arr2[][]={{1,5,4},{6,7,8}};
                   // to convert 2d array into string 
                 System.out.println(Arrays.deepToString(arr1));
                  System.out.println(Arrays.deepToString(arr2));

                  // to check the 2D array equality
                  System.out.println(Arrays.deepEquals(arr1,arr2));



                  //string methods
                  


                 




                

                





                
    
    
    
}
}
