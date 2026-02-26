// class Hello
// {
//     public static void main(String arg[]){
        // byte b=127;
        // int a=12;
        // byte k=(byte)a;
        // System.out.println(k);

        // byte a=10;
        // byte b=30;
        // int result = a*b;

        // int num1=7;
        // int num2=3;
        // int num=num1*num2;
        // num1 --;

        // int result =++num1;
        // System.out.println(result);

        // int x=10;
        // int y =12;
        // boolean result = x <= y;
        // boolean result1= x==y;
        // System.out.println(result);
        //  System.out.println(result1);

        // int x=7;
        // int y=5;
        // int a=5;
        // int b=9;
        // boolean result = x>y || a<b || a>9;



// .... IF-ELSE.....Statement..//
  
// public class Main {
//     public static void main(String[] args) {
        // int x = 18;
        // int y=20;
       
        // if (x>11 && x>20){
        //     System.out.println("Hello");
        // } else {
        //      System.out.println("Bye");
        // }
        // int x=8;
        // int y=5;
        // int z=9;
        //     if (x>y && x>z){
        //         System.out.println(x);
        //     }
        //     else if(y>z){
        //         System.out.println(y);
        //     }else{
        //         System.out.println(z);
        //     }


        // for(int n=1; n<=7; n++){
        // if (n==1)
        //     System.out.println("Monday");
        // else if (n==2)
        //     System.out.println("Tuesday");
        // else if (n==3)
        //     System.out.println("Wednesday");
        // else if (n==4)
        //     System.out.println("Thursday");
        // else if (n==5)
        //     System.out.println("Friday");
        // else if (n==6)
        //     System.out.println("Saturday");
        // else
        //     System.out.println("Sunday");
        // } 
            
        //..TERNARY OPERATOR ( ?: )....//

            // int x=4;
            // int result=0;

            // // if(x%2==0)
            // //     result=10;
            // // else 
            // //     result=20;
            // // System.out.println(result);

            // result= x % 2==0 ? 10 : 20;
            // System.out.println(result);




//.....Switch Statement...//

// int n = 8;

// switch(n) {
//     case 1:
//         System.out.println("Monday");
       
//     case 2:
//         System.out.println("Tuesday");
      
//     case 3:
//         System.out.println("Wednesday");
      
//     case 4:
//         System.out.println("Thursday");
     
//     case 5:
//         System.out.println("Friday");
//         break;
//     case 6:
//         System.out.println("Saturday");
//         break;
//     case 7:
//         System.out.println("Sunday");
//     default:
//         System.out.println("Enter the vaild Number");
// }   





//.....Loop in Java...//
// 1. Nested while Loop..//
// int i=1;
// while(i<=5)
// {
//     System.out.println("Hello" +i);
//     int j=1;
//     while(j<=3){
//         System.out.println("Hi"+j);
//         j++;
//     }
//     i++;
// }




/*Do-while loop...//
int i=1;
do
{
    System.out.println("Hello" +i);
    
    i++;
}while(i<=5);
 
    }
}*/



///...ABOUT CLASS....///
/*class Calculator{
    int a;
    public int add(int n1 , int n2)
    {
        int r= n1 + n2;
        return r;
    }
}*/



// public class Main {
//       public static void main(String args[]) {
//         int num1=4;
//         int num2=5;
//         // int result= num1 +num2;
       
//         Calculator calc =new Calculator();
//         int result= calc.add(num1,num2);
//         System.out.println(result);

//       }
// }
  


//....METHOD..////
// class Computer
// {
//     public void playMusic()
//     {
//         System.out.println("Music Playing");
//     }
//     public String getMeAPen(int cost)
//     {
//         if (cost>=10)
//             return ("Pen");
//         else 
//             return "Nothing";
//     }

//     public class Demo
//     {
//         public static void main(String arg[]){
//             Computer obj = new Computer();
//             obj.playMusic();
//             String str = obj.getMeAPen(2);
//             System.out.println(str);

//         }
//     }
// }



// Adding three number..//

// class Calculator{
//     public int add(int n1 , int n2, int n3)
//     {
//         return (n1+n2+n3);
//     }
// }
// public class Computer{
//     public static void main(String arg[]){
//         Calculator obj = new Calculator();
//         int r1 =obj.add(3,4,8);
//         System.out .println(r1);
//     }

// }




// ......MULTIPLY TWO NUMBER...///

// class Calculator
// {
//         public int mul(int n1 , int n2)
//         {
//                 return n1*n2;
//         }
// }
// public class Computer
// {
//         public static void main(String arg[]){
//                 Calculator cal = new Calculator();
//                 int r1=cal.mul(5,4);
//                 System.out.println(r1); 
                
//         }
// }



// ......Array../////
// public class Computer
// {
//         public static void main(String arg[]){
//                 int nums[]=new int[4];
//                 nums[0]=1;
//                 nums[1]=2;
//                 nums[2]=4;
//                 nums[3]=5;
//                 for (int i=0;i<4;i++)
//                 {
//                         System.out.println(nums[i ]);
//                 }
                
//         }

// }





// ...for 3D Array...///

/*public class Computer
{
        public static void main(String arg[]){
                int nums[][]=new int[3][4];
             
                for (int i=0;i<3;i++)
                {
                        for(int j=0; j<4; j++) 
                   {
                          nums[i][j]=  (int)(Math.random()*100);
                          
                   }
                }
                for (int i=0;i<3;i++)
                {
                        for(int j=0; j<4; j++) 
                   {
                            System.out.print(nums[i][j] +" ");
                   }
                   System.out.println();
                
            
                } 
                  
                
        }

}*/


//Example on Array;//
//Use of Enhance for Loop//

/*class Student
{
        int rollno;
        String name;
        int marks;
        
}
public class Computer
{
      public static void main(String arg[]){
        Student s1 = new Student();
                s1.rollno=21;
                s1.name="Ayush";
                s1.marks=65;
        Student s2 = new Student();      
                s2.rollno=34;
                s2.name="Amit";
                s2.marks=88;
        Student s3 = new Student();      
                s3.rollno=45;
                s3.name="Rohit";
                s3.marks=95;
        Student students[] = new Student[3];
        students[0]=s1;
        students[1]=s2;
        students[2]=s3;
        
        
        // for (int i=0;i<students.length;i++)
        // {
        //         System.out.println(students[i].name +":"+ students[i].marks);
        // }
        for(Student stud : students)
        {
                System.out.println(stud.name + " : " +stud.marks); 
        }
        
                
        }
}*/








/****************************************************************** */
///..................STRING.........................................//

/*public class Computer{
        public static void main(String arg[]){
                String name = new String("Ayush");// create Constructor
                System.out.println("Hello" +" "+ name);  //Concatinate
            
        }
}*/

//..........String Buffer..........///

/*public class Computer{
        public static void main(String arg[]){
                StringBuffer sb = new StringBuffer("Ayush");
                sb.append(" " +"Prajapati")
                System.out.println(sb);
        }
}*/



/***********************************************************/
//............Static Keyword...........//

/*class Mobile
{
        String brand;
        int price;
        static String name;    //Static variable can be called as class name i.e "Mobile".
        public void show()
        {
             System.out.println(brand + " : " + price +" : " +name);
        }
}
public class Computer
{       
         public static void main(String arg[]){
                Mobile obj1 = new Mobile();
                obj1.brand="iphone";
                obj1.price=1800;
                Mobile.name="Smartphones";

                Mobile obj2 = new Mobile();
                obj2.brand="samsung";
                obj2.price=1500;
                Mobile.name="Smartphones";
                obj1.show();
                obj2.show();

        }
}*/




//*************************************************************//
//.............Encapsulation..............//

/*class Human
{       
        private int age =23;
        private String name="Ayush";
        public int getAge()
        {
                return age;
        }
        public void setAge(int a)
        {
                age=a;
        }


        
        public String getName()
        {
                return name;
        }
        public void setName(String n)
        {
                name=n;
        }

}
public class Computer
{
        public static void main(String arg[]){
                Human obj = new Human();
                obj.setAge(23);
                obj.setName("Ayush");
                System.out.println(obj.getName() + ":"+obj.getAge());
            
        }
}*/




//............Use OF THIS (i.e CURRENT OBJECT).......//
/*
class Human
{       
        private int age =23;
        private String name="Ayush";
        public int getAge()
        {
                return age;
        }
        public void setAge(int age)
        {
                this.age=age;    // THIS METHOD
        }


        
        public String getName()
        {
                return name;
        }
        public void setName(String name)
        {
                this.name=name;    // THIS METHOD
        }

}
public class Computer
{
        public static void main(String arg[]){
                Human obj = new Human();
                obj.setAge(23);
                obj.setName("Ayush");
                System.out.println(obj.getName() + ":"+obj.getAge());
            
        }
}*/




///**********************************************************************///
//.........CONSTRUCTOR........//
/*class Human

{       
        private int age;
        private String name;

        public Human()
        {
                System.out.println("in constructor");  ///constructor called
        }                                                 //automatic call

        public int getAge()
        {
                return age;
        }
        public void setAge(int age)
        {
                this.age=age;
        }


        
        public String getName()
        {
                return name;
        }
        public void setName(String name)
        {
                this.name=name;
        }

}
public class Computer
{
        public static void main(String arg[]){
                Human obj = new Human();
                System.out.println(obj.getName() + ":"+obj.getAge());
                obj.setAge(23);
                obj.setName("Ayush");
                // System.out.println(obj.getName() + ":"+obj.getAge());
            
        }
}*/






//......Parametrized Constructor....//

/*class Human

{       
        private int age;
        private String name;

        public Human()  // Default Constructor (normal constructor)
        {
          age=12;
          name="John";   
        } 
        
        public  Human (int a, String n)  // Parametrized Constructor
        {
                age=a;
                name=n;
        }

        public int getAge()
        {
                return age;
        }
        public void setAge(int age)
        {
                this.age=age;
        }


        
        public String getName()
        {
                return name;
        }
        public void setName(String name)
        {
                this.name=name;
        }

}
public class Computer
{
        public static void main(String arg[]){
                Human obj = new Human();
                Human obj1 = new Human(18,"Ayush");
                System.out.println(obj.getName() + ":"+obj.getAge());
                 System.out.println(obj1.getName() + ":"+obj1.getAge());
                
            
        }
}*/


/****************************************************************************/

//........THIS & SUPER CLASS............//(super()   means call the constructor of super class(Parent) )

/*class A    //Super class
{
    public A()
    {
        super();    // bydefault super is there 
        System.out.println(" in A");
    }
}
class B extends A     //subClass
{
     public B()
     {
        super();
        System.out.println("in B");
     }
     public B(int n)   /// Parametrazied constructor (it takes a value)
     {
        super();
        System.out.println("in B int");
     }
}

public class Computer
{
    public static void main(String arg[]){
        B obj =new B();
    }
}*/




//*************************************************************************************************************************************************************//

//.................INHERITANCE..................//
/*class Calc
{
        public int add(int n1, int n2)
        {
                return n1+n2;
        }
        public int sub(int n1, int n2)
        {
                return n1-n2;
        }
}
class AdvCalc extends Calc
{
        public int multi (int n1, int n2)
        {
                return n1*n2;
        }
        public int div (int n1, int n2)
        {
                return n1/n2;
        }
}
public class Computer
{
        public static void main(String arg[])
        {
                Calc obj = new Calc();
                int r1 = obj.add(4,5);
                int r2 = obj.sub(7,2);
                int r3 = obj.multi(7,2);
                int r4 = obj.div(16,2);
                System.out.println(r1+":"+r2 +":"+r3+ ":"+r4);
        }
}*/




//************************************************************************************************************************************************************//

//...........Polymorphisam......//

//Method OverRriding//
/*class A 
{
        public void show()
        {
              System.out.println("in A Show");  
        }

}
class B extends A{

}
public class Computer
{
        public static void main(String arg[]){
                A obj = new A();
                obj.show();  

                obj = new B();
                obj.show();

        }
}*/





//********************************************************************************************************************************************************************//

//.....Final....//(it used in Class, Method, Variable)

//1.Variable(to make it constant)
/*
public class Computer
{
        public static void main(String arg[])
        {
                final int num=8;
                //num=9;
                System.out.println(num);
        }
}*/



//2.Method(to stop method overriding)
//3. class (to stop inheritance)
/* 
final class Calc    

{
        public void show()
        {
                System.out.println(" by Ayush");
        }
        public void add(int a, int b)
        {
                System.out.println(a+b);
        }
}

// class AdvCalc extends Calc{    //(it can't access due to final keyword in class)

// }
public class Computer
{
        public static void main(String arg[])
        {
            Calc obj =new Calc();
            obj.show();
            obj.add(3,4);
        }
}
*/







//******************************************************************************************************************************************************************//
//.....UP CASTING....//
/*

class A
{
        public void show1()
         {
             System.out.println("in A show");
        }
class B extends A
{
        public void show2()
        {
                System.out.println("in B show");
        }
}
}
public class Computer
{
        public static void main(String arg[]){
                A obj =(A) new B();
                obj.show1();
        }
}*/






//****************************************************************************************************************************************************************//

//........ABSTRACT KEYWORD.......//
/*
abstract  class Car
{
        public abstract void drive();
        public abstract void fly();

        public void playMusic()
        {
                System.out.println("play Music");
        }
}
class  WagonR extends Car
{
        public void fly()
        {
                System.out.println("car is flying");
        }
        public void drive()
        {
                System.out.println("Driving");
        }
}


public class Computer
{
        public static void main(String arg[])
        {
            Car obj = new WagonR();
            obj.drive();
            obj.playMusic();  
            obj.fly();  
        }
}
*/



/**********************************************************************************************************************************************************/

//......Inner Class....//
/* 
class A
{
        int age;
        public void show()
        {
                System.out.println("in show");
        }
        class B             // {if the class is static the object is not needed so then we can write [A.B obj = new A.B obj1()]}
        {
                public void config()
                {
                        System.out.println("in Config");
                }
        }
}

public class Computer
{
        public static void main(String agr[])
        {
                A obj =new A();
                obj.show();
                A.B obj1 = obj1.new B();  // A.B obj1 =obj.new B(){obj of A will call}
                obj1.config();

        }
}
*/







//**********************************************************************************************************************************//


//...........Interface.....//{IN Interface all the method are public Abstract}
/*
interface A
{
        int age=23; 
        String area="mumbai";      // all the variable in interface are final and static
        void show();
        void config();
}
interface X
{
        void run();
}
class B implements A,X
{
        public void show()
        {
                System.out.println("in show");
        }
        public void config()
        {
                System.out.println("in config");
        }
        public void run()
        {
                System.out.println("running");
        }
        public B() {
        }
        
}
public class Computer
{
        public static void main(String arg[])
        {
              A obj;
              obj = new B();
              obj.show();
              obj.config(); 
              System.out.println(A.area);
        }
}
*/



/**************************************************************************************************************************************************************/

//..................................Annotation...............................//
/*
class A 
{
        public void showTheDataWhichBelongsToThisClass()
        {
                System.out.println("in A show");
        }
}
class B extends A
{
        @Override //this will show you error which you have done
        public void showTheDataWhichBelongsToThisClass()
        {
                System.out.println("in B show");
        }
}

public class Computer
{
        
        public static void main(String arg[])
        {
                B obj = new B();
                obj.showTheDataWhichBelongsToThisClass();
                
        }
}*/







//****************************************************************************************************************************************************//

//....................Functional Interface..................//
// Functional interface = it only has one method
/* 
@FunctionalInterface
interface A
{
        void show();
}
// class B implements A
// {
//         public void show()
//         {
//               System.out.println("in A show");
//         }
        
// }
public class Computer
{
        public static void main(String arg[])
        {
                A obj = ()-> System.out.println("in show");   // Lambda Expression
                
                        // public void show() // Annonyms in a class
                        
                                //System.out.println("in show");
                        
                
                obj.show();
        }
}
*/


//.... Example of Functional Interface.....//
// if we want to put input int it..!\
//.......Lambda Expression.......//

/* 
@FunctionalInterface
interface A
{

        void show(int i);
}
public class Computer
{
        public static void main(String arg[])
        {
                A obj = (i)->System.out.println("in show" + i);   // Lambda Expression
                obj.show(5);
        }
}
*/

//............Example of Lambda Expression............//
/* 
@FunctionalInterface
interface A
{
        int add(int i, int j);
}
public class Computer 
{
        public static void main( String arg[])
        {
                A obj = (i ,j)-> i+j;  //Lambda Function
                // public int add(int i, int j) // annonyms in class
                //         {
                //                 return i+j;
                //         }
              
                int result = obj.add(5,4);
                System.out.println(result);
        }
}
*/







//***************************************************************************************************************************************************************//
//..................Exception................//(Parent class exception at the end )
/* 
public class Computer
{
        public static void main(String arg[]){
                int i=2;
                int j=0;      
                int num[] = new int[5]; 
                String str=null;

                try
                {
                        j= 18/i;
                        System.out.println(num[1]);
                        System.out.println(num[5]);
                        System.out.println(str.length());
                }
                catch (ArithmeticException e)
                {
                        System.out.println("cannot divide by 0");
                }
                catch(ArrayIndexOutOfBoundsException e)
                {
                        System.out.println("Stay in your limits");
                }
                catch(Exception e)
                {
                        System.out.println("Something went wrong" + e);
                }
                System.out.println(j);
                System.out.println("Bye");
        }
}
*/





//.........THROW........//
/*
public class Computer
{
        public static void main(String arg[]){
                int i=20 ;
                int j=0;      
                
                try
                {
                        j= 18/i;
                        if (j==0)
                        {
                                throw new ArithmeticException("I don't wan t to print Zero");
                        }
                }        
                catch (ArithmeticException e)
                {
                        j=18/1;  // Handle Exception
                        System.out.println("thats the default output");
                }
               
                catch(Exception e)
                {
                        System.out.println("Something went wrong" + e);
                }
                System.out.println(j);
                System.out.println("Bye");
        }
}
*/


//.......THOW MY EXCEPTION.........//
/* 
class AyushException extends Exception
{
        public AyushException(String string)
        {
                super(string);
        }
}
public class Computer
{
        public static void main(String arg[]){
                int i=20 ;
                int j=0;      
                
                try
                {
                        j= 18/i;
                        if (j==0)
                        {
                                throw new AyushException("I don't wan't to print Zero");
                        }
                }        
                catch (AyushException e)
                {
                        j=18/1;  // Handle Exception
                        System.out.println("thats the default output");
                }
               
                catch(Exception e)
                {
                        System.out.println("Something went wrong" + e);
                }
                System.out.println(j);
                System.out.println("Bye");
        }
}
*/





//************************************************************************************************************************************************************************//

//..........To Take input from user.......//
/* 
import java.util.Scanner;
public class Computer
{
        public static void main(String arg[])
        {
                System.out.println("Enter a number");
                Scanner sc = new Scanner(System.in);
                int num = sc.nextInt();
                System.out.println(num);
        }
}
*/




//.....................TRY with resources (Finally)..................//
// when you want to close the resource we can use finally
/* 
import java.util.Scanner;
public class Computer
{
        public static void main(String arg[])
        {

                try
                {
                        Scanner sc = new Scanner(System.in);
                        int num = sc.nextInt();
                        System.out.println(num);

                        sc.close();
                }
                // catch(Exception e)
                // {
                //         System.out.println("get lost");
                        
                // }
                finally
                {
                        System.out.println("Byee");
                }
        
        }
}
*/








//**************************************************************************************************************************************//

//................Thread Concept(extends Thread)...................//


/* 
class A extends Thread 
{
        public void run()
        {
              for(int i=1;i<=10;i++)
              {
                  System.out.println("Hi");
                  try
                  {
                        Thread.sleep(10);
                  }catch (InterruptedException e)
                  {
                        e.printStackTrace();
                  }

                  

              }
        }
}

class B extends Thread
{
        public void run()
        {
              for(int i=1;i<=10;i++)
              {
                  System.out.println("Hello");
                  try{
                        Thread.sleep(10);
                  }catch (InterruptedException e){e.printStackTrace();}

              }
        }
}
public class Computer
{
        public static void main(String arg[])
        {
                A obj1 = new A();
                B obj2 = new B();

                obj1.start();
                obj2.start();
        }
}
*/







//......... thread(runnable) concept (implements runable)............//

// class A implements Runnable 
// {
//         public void run()
//         {
//               for(int i=1;i<=5;i++)
//               {
//                   System.out.println("Hi");
//                   try
//                   {
//                         Thread.sleep(10);
//                   }catch (InterruptedException e)
//                   {
//                         e.printStackTrace();
//                   }
//               }
//         }
// }

// class B implements Runnable
// {
//         public void run()
//         {
//               for(int i=1;i<=5;i++)
//               {
//                   System.out.println("Hello");
//                   try{
//                         Thread.sleep(10);
//                   }catch (InterruptedException e){e.printStackTrace();}

//               }
//         }
// }
// public class Computer
// {
//         public static void main(String arg[])
//         {
//                 Runnable obj1 = new A();
//                 Runnable obj2= new B();

//                 Thread t1 = new Thread(obj1);
//                 Thread t2 = new Thread(obj2);

//                 t1.start();
//                 t2.start();
//         }       
// }








//..................................Implements Runnable Thread with the help of Lambda function(in annonymous class).................................//

/* 
public class Computer
{
        public static void main(String arg[])
        {
             Runnable obj1 = ()->     // Lambda function
           {
                for (int i=1; i<=5; i++)
                {
                   System.out.println("Hii") ; 
                   try{Thread.sleep(5);}  catch(InterruptedException e)  {e.printStackTrace();}            
                   
                }
            
             };
         
              Runnable obj2 = ()->     // Lambda function
           {
                for (int i=1; i<=5; i++)
                {
                   System.out.println("Hello") ; 
                   try{Thread.sleep(5);}  catch(InterruptedException e)  {e.printStackTrace();}            
                   
                }
        };
            

             Thread t1 = new Thread(obj1);
             Thread t2 = new Thread(obj2);

             t1.start();
             t2.start();
        }
}
*/




//****************************************************************************************************************************************************//

//.......................... Collection Framework..................................//
//1. ArrayList...
/* 
import java.util.ArrayList;
public class Computer
{
        public static void main(String arg[])
        {
                ArrayList<Integer> nums = new ArrayList<Integer>();
                nums.add(3);
                nums.add(4);
                nums.add(5);
                nums.add(6);
                for ( int n : nums){
                        System.out.println(n);
                }
        }
}
*/




// 2. HashSet...
/* 
import java.util.HashSet;
public class Computer
{
        public static void main(String arg[])  
        {
                HashSet<Integer> set = new HashSet<Integer>();
                set.add(3);
                set.add(7);
                set.add(1);
                set.add(6);
                set.add(1);
                for ( int n : set){
                        System.out.println(n);
                }
        }
}
*/




//****************************************************************************************************//

//.........EXAMPLE OF ArrayList.........//
// Different Method to print the Array list

/*
import java.util.Arrays;
import java.util.List;
public class Computer
{
        public static void main(String arg[])
        {      
        
                List<Integer> nums = Arrays.asList(4,5,6,2);

        //Method 1:   
               //for(int i=0;i<nums.size();i++)
               //{
               // System.out.println(nums.get(i));
               //}

        //Method 2:
               //for (int n : nums)
               //{
               // System.out.println(n);
               //}

        // Method 3:
               nums.forEach(n->System.out.println(n));




        
        //         int sum =0;
        //        for(int n : nums)
        //        {
        //         if(n%2==0)
        //         {
        //                 n = n*2;
        //                 sum =sum +n;
        //         }
        //        }
        //         System.out.println(sum);

        }
}
*/




//**************************************************************************************************************************//
//................Stream API...................................
/*
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
public class Computer
{
        public static void main(String arg[])
        {      
                List<Integer> nums = Arrays.asList(4,5,6,2);
                Stream<Integer> s1 = nums.stream();
                Stream<Integer> s2= s1.filter(n-> n%2==0);
                Stream<Integer> s3=s2.map(n->n*2);
               
                 s3.forEach(n->System.out.println(n));
                
        }
*/