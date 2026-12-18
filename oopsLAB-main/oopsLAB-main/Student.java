import java.util.Scanner;

class Student{
   int USN;
   String name;
   
   void accept(){
      System.out.println("Enter your name: ");
      Scanner sc = new Scanner(System.in);
      
      name = sc.nextLine();
      
      System.out.println("Enter your USN: ");
      USN = sc.nextInt();
   }
   
   void display(){
      System.out.println("USN\tName");
      System.out.println(USN+"\t"+name);
   }
   
   public static void main(String args){
      Student sc = new Student();
      sc.accept();
      sc.display();
   }
   
}
