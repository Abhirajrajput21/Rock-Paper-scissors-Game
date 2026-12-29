import java.util.Random;
import java.util.Scanner;

import javax.print.DocFlavor.STRING;

public class start {
    public static void main(String[] args) {
        
        // System.out.println(" Hello abhi! ");

    //     int num1 = 45;
    //     int num2 = 78;

    // num1 *=2;

    // System.out.println(num1+num2);

    // System.out.println(num1-num2);

    // System.out.println(num1*num2);

    // System.out.println(num1/num2);

//   assigenment opperator;
    // System.out.println(num1 % num2);

    // System.out.println(num1++);

    // System.out.println(++num1);

    // System.out.println(num1--);

    // System.out.println(--num1);

    // TAKIMG USER INPUT

        // Scanner scan = new Scanner(System.in);
        // System.out.println("enter an input");
        // int age = scan.nextInt();
        

        // String name = "abhi";
        // String channel = "codewithabhi";
        // System.out.println(name);
        // System.out.println(name + " from \" " + channel);
        // System.out.println(name.length());
        // System.out.println(name.toLowerCase());
        // System.out.println(name.toUpperCase());

        // int num1 = 4, num2=7;
        // System.out.println(Math.max(num1, num2));
        // System.out.println(Math.min(num1, num2));
        // System.out.println(Math.sqrt(6));

        // IF-ELSE CONDITION

        // if(age > 18){
        //     System.out.println("you are adult");

        // }
        // else if(age < 18){
        //     System.out.println("you r kid");
        // }
        // else{
        //     System.out.println("you r kid");
        // }

        // SWITCH STATMENT
         
        // switch (age) {
        //     case 1:
        //         System.out.println("sunday");
        //         break;
        //     case 2:
        //         System.out.println("monday");
        //         break;
        //     case 3:
        //         System.out.println("tuesday");
        //         break;
        //     case 4:
        //         System.out.println("wednesday");
        //         break;
        //     case 5:
        //         System.out.println("thursday");
        //         break;
        //      case 6:
        //         System.out.println("friday");
        //         break;
        //      case 7:
        //         System.out.println("saturday");
        //         break;    
        //     default:
        //         System.out.println("you did not match any case");
        //         break;
        // }

        // LOOPS

        // int i = 0;
        // while (i<100){
        // System.out.println(i);
        // i+=1;
        // }

        // do-while [ek baar chalna hi hai ]

        // int j = 0;
        // do {
        //     System.out.println(j);
        //     j+=1;
        // }while(j<10);

        // for - loop 

        // for(int i =0; i<20;i++){
        //     System.out.println(i);
        // }

        // ARRAYS

        // int [] marks ={1,2,3,5};
        // marks[2]= 98;
        // // System.out.println(marks[0]);

        // for(int i =0; i<marks.length;i++){
        //     System.out.println(marks[i]);
        // }

        // System.out.println("this is for each loop");

        // // FOR- EACH LOOP 
        // for(int value:marks){
        //     System.out.println(value);
        // }

        // 2d arrays 

        // int [][] matrix = {{1,2,3}, 
        //                   {4,5,6}};
        // System.out.println(matrix[0][1]);

        // String [] cars ={"creta", "lambo", "defender", "virtus"} ;
        // for(String value:cars){
        //     System.out.println(value);
        // }

        // String name = "Abhiraj";
        // System.out.println(name.equalsIgnoreCase("abhiraj"));
        // name =name.toLowerCase();
        // System.out.println(name);

        // String text = "To Lower Case";
        // text = text.replace(" ", "_");
        // System.out.println(text); 
        
        // String letter = "dear <|name|>, thanks a lot";
        // letter = letter.replace("<|name|>", "abhi");
        // System.out.println(letter);

        // String mystring = "this string contains double and  triple spaaces";
        // System.out.println(mystring.indexOf("  "));
        // System.out.println(mystring.indexOf("   "));

        // int age;
        // System.out.println("enter you age :");
        // Scanner sc = new Scanner(System.in);
        // age = sc.nextInt();
        // System.out.println("enter you age :" + age);

        // if(age > 50){
        //     System.out.println("you r adult !");
        // }
        // else if(age > 40){
        //     System.out.println("you r married");
        // }
        // else if(age > 30){
        //     System.out.println("you r un-married !");
        // }
        // else{
        //     System.out.println("you are kid !");
        // }

        // int m1,m2,m3;
        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter your phy marks");
        // m1=sc.nextInt();
        // System.out.println("enter your bio marks");
        // m2=sc.nextInt();
        // System.out.println("enter your maths marks");
        // m3=sc.nextInt();
        // float avg =(m1+m2+m3)/3.0f;
        // System.out.println("you overall percentage is :"+ avg);
        // if(avg >= 40 && m1 >=33 && m2>= 33 && m3>=33){
        //     System.out.println("you have been promoted");
        // }
        // else{
        //     System.out.println("sorry, you are fail");
        // }

        // byte m1,m2,m3;
        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter phy marks");
        // m1=sc.nextByte();
        // System.out.println("enter bio marks");
        // m2=sc.nextByte();
        // System.out.println("enter maths marks");
        // m3=sc.nextByte();
        
        // float avg = (m1+m2+m3)/3.0f;
        // System.out.println("your overall percentage is :" + avg );
        // if(avg >= 40 && m1>=33 && m2>=33 && m3>=33){
        //     System.out.println("you are pass");
        // }
        // else{
        //     System.out.println("you are fail");
        // }

        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter your income");
        // float tax =0;
        // float income =sc.nextFloat();
        
    //     if(income < 2.5f){
    //         tax = tax+0;
    //    }
    //    else if (income > 2.5f && income <=5f) {
    //         tax = tax + 0.05f * (income - 2.5f);
    //    }
    //    else if (income >5f && income <=10f) {
    //         tax = tax + 0.05f * (income - 2.5f);
    //         tax = tax + 0.2f *(income - 5f);
    //    }
    //    else if (income > 10f) {
    //         tax = tax + 0.05f * (income - 2.5f);
    //         tax = tax + 0.2f *(income - 5f);
    //         tax = tax + 0.3f * (income - 10f);
    //    }
    //    System.out.println("total tax paid by an emplyoee : " + tax);

    // Scanner sc = new Scanner(System.in);
    // System.out.println("enter no. for week : ");
    // int day=sc.nextInt();
    // switch (day) {
    //     case 1 -> System.out.println("monday");
    //     case 2 -> System.out.println("tuesday");
    //     case 3 -> System.out.println("wednesday");
    //     case 4 -> System.out.println("thrusday");
    //     case 5 -> System.out.println("friday");
    //     case 6 -> System.out.println("saturday");
    // }
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter your year");
        // int year = sc.nextInt();
        // if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)){
        //     System.out.println(year + " Is a leap year ");
        // }
        // else{
        //     System.out.println(year +" Is not a leap year !");
        // }
        
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter your website");
        // String website = sc.next();
        // if(website.endsWith(".org")){
        //     System.out.println("This is an organization website");
        // }
        // else if (website.endsWith(".com")) {
        //     System.out.println("This is an commercial website");
        // }
        // else if (website.endsWith(".in")) {
        //     System.out.println("This is an indian website");
        // }
        // else{
        //     System.out.println("you enterd wrong website");
        // }

        Scanner sc = new Scanner(System.in);
        System.out.println("input 0 =ROCK;\ninput 1 =PAPER;\ninput 2 =SCISSORS;" );
        int humaninput =sc.nextInt();
            if (humaninput <=2) {
                System.out.println("game start , wait for opponent");
            }
            else{
                System.out.println("Enter number from 0 to 2");
            }

        Random random = new Random();
        int computerinput = random.nextInt(3);
        System.out.println("COMPUTER VALUE :" + computerinput);
        if (humaninput == 0 && computerinput == 2) {
            System.out.println(" HUMAN WON ");
        }
        else if (humaninput == 0 && computerinput ==0) {
            System.out.println("MATCH TIE , TRY AGAIN ");
        }
        else if (humaninput == 0&& computerinput ==1) {
            System.out.println(" COMPUTER WON ");
        }
        else if (humaninput == 1&& computerinput ==0) {
            System.out.println(" HUMAN WON ");
        }
        else if (humaninput == 1&& computerinput ==2) {
            System.out.println(" COMPUTER WON ");
        }
        else if (humaninput == 1&& computerinput ==1) {
            System.out.println(" MATCH TIE , TRY AGAIN ");
        }
        else if (humaninput == 2&& computerinput ==0) {
            System.out.println(" COMPUTER WON ");
        }
        else if (humaninput == 2&& computerinput ==1) {
            System.out.println(" HUMAN WON ");
        }
        else if (humaninput == 2&& computerinput ==2) {
            System.out.println(" MATCH TIE , TRY AGAIN ");
        }
        else{
            System.out.println("what are you doing , select no. from 0 to 2");
    }


}
}

















