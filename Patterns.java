public class Patterns{
    public static void main(String[] args) {
     //SOLID RECTANGLE 
    {
        System.out.println("SOLID RECTANGLE");
    for(int i=1; i <= 4; i++){
       for(int j = 1; j<=5; j++){
        System.out.print("* ");
       }
       System.out.println("");
    }
    }
   //HOLLOW RECTANGLE
   {
     System.out.println("HOLLOW RECTANGLE");
    for(int i=1; i<=4; i++){
        for(int j= 1; j<=5; j++){
           if(i == 1 || j==1 || i==4 || j == 5){
            System.out.print("*");
           }
           else{
            System.out.print(" ");
           }
        }
        System.out.println("");
    }
    }
    //HALF PYRAMID 
    {
         System.out.println("HALF PYRAMID");
    for(int i = 1; i <= 4; i++){
        for(int j = 1; j <= i; j++){
            System.out.print("*");
        }
        System.out.println("");
    }
    }
   //INVERTED HALF PYRAMID 
   {
    System.out.println("INVERTED HALF PYRAMID");
   for (int i = 1; i <= 4; i++) {
       for (int j = 4; j >= i; j--) {
           System.out.print("*");
       }
       System.out.println("");
   }
   }
  //INVERTED HALF PYRAMID-ROTATED BY 180 DEGREE
  {
    System.out.println("INVERTED HALF PYRAMID-ROTATED BY 180 DEGREE");
  for (int i = 1; i <= 4; i++) {
      for (int space = 1; space  <= 4 - i; space ++) {
          System.out.print(" ");
      }
      for(int j = 1; j <= i ; j++){
        System.out.print("*");
      }
      System.out.println("");
  }
  }
   //HALF PYRAMID WITH NUMBER 
   {
     System.out.println("HALF PYRAMID WITH NUMBER");
   for(int i = 1; i<= 5; i++){
    for(int j = 1; j <= i; j++){
        System.out.print(j);
    }
    System.out.println("");
   }
   }
  //INVERTED HALF PYRAMID WITH NUMBER 
  {
    System.out.println("INVERTED HALF PYRAMID WITH NUMBER ");
  for(int i = 1; i <= 5; i++){
    for(int j = 1; j <= 5-i+1; j++){        //WE HAVE GIVE THE CONDITION N-I-1 BECAUSE WE HAVE TO PRINT IT IN DECENDING ORDER IN A ROW AND INTILISE FROM 1
        System.out.print(j);
    }
    System.out.println("");
  }
  }
   // FLOYD'S TRIANGLE
   {
    System.out.println("FLOYD'S TRIANGLE");
   int num = 1;
   for(int i = 1; i <= 5; i++){
    for(int j = 1; j <= i; j++){
         System.out.print(num);
         num++;
        }
    System.out.println("");
   }
   }
  //0-1 TRIANGLE
  {
        System.out.println("0-1 TRIANGLE");
  for(int i = 1; i <= 5; i++){
    for(int j = 1; j <= i ; j++){
        if((i+j)%2==0)
        System.out.print("1");
        else
        System.out.print("0");
    }
    System.out.println();
  }
  }
 //BUTERFLY PATTERN
 {
     System.out.println("BUTERFLY PATTERN");
int n=4;
//upper half
for(int i=1; i<=n; i++){
    //left part
    for (int j=1; j<=i; j++){
        System.out.print("*");
    }
    //space 
    int space= 2*(n-i);
    for(int j=1; j<=space; j++){
        System.out.print(" ");
    }
    //right part
    for(int j=1; j<=i; j++){
        System.out.print("*");
    }
    System.out.println("");
}
//lower half
for(int i=n; i>=1; i--){
    //left part
    for (int j=1; j<=i; j++){
        System.out.print("*");
    }
    //space 
    int space= 2*(n-i);
    for(int j=1; j<=space; j++){
        System.out.print(" ");
    }
    //right part
    for(int j=1; j<=i; j++){
        System.out.print("*");
    }
    System.out.println("");
}
    }
//SOLID RHOMBUS
{
    System.out.println("SOLID RHOMBUS");
int n=5;
for(int i = 1; i <= n; i++){
    //space 
    int space = n-i;
    for(int j = space; j >= 0; j--){
        System.out.print(" ");
    }
    for(int j = 1; j<=5; j++){
        System.out.print("*");
    }
    for(int j = 0; j <=space; j ++){
        System.out.print(" ");
    }
    System.out.println("");
}
    }
//STAR PYRAMID
{
      System.out.println("STAR PYRAMID");
int n=5;
for(int i=1; i<=n; i++){
    //space 
    int space= n-i;
    for(int j=space; j>=1; j--){
        System.out.print(" ");
    }
    //for stars
    for(int j=1; j<=i; j++){
        System.out.print("*");
    }
    //for right stars
    for(int j=0; j<i-1; j++){
        System.out.print("*");
    }
  System.out.println();
}
    }
//NUMBER PYRAMID
System.out.println("NUMBER PYRAMID");
    {
    int n=5;
    for(int i=1; i<=n; i++){
        int space= n-i ;
        for(int j=space; j>=1;j--){
            System.out.print(" ");
        }
        for(int j=1; j<=i; j++){
            System.out.print(i + " ");
        }
       System.out.println();
     }
    }
  }
}