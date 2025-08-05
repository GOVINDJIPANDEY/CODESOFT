import java.util.Scanner;

public class Studentgradecalculator {
    public static float totalMarks;
    public static float yourpercentage;

    public static void main(String[] args) {
         marksinput();
         percentage();
        yourgrade();



    }
      public static void marksinput(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter marks of Hindi");
        int hindi = sc.nextInt();
        System.out.println("enter marks of English");
       int English = sc.nextInt();
       System.out.println("enter the marks of Physics");
       int Physics = sc.nextInt();
       System.out.println("enter the marks of Chemistry");
       int Chemistry = sc.nextInt();
       System.out.println("enter the marks of maths");
       int maths = sc.nextInt();
    

        totalMarks = hindi + English + maths +Physics + Chemistry;
        System.out.println("total marks is " + totalMarks + "/500");
        
        
        } 

        public static void percentage(){

            yourpercentage = (totalMarks/500)*100;
         System.out.println("your percentage is " + yourpercentage + "%");
        }


        public static void yourgrade(){

        if(yourpercentage>=90 && yourpercentage < 100){
            System.out.println(" your grade is : A+");

        }
        else if(yourpercentage >= 80 &&  yourpercentage < 90){
            System.out.println(" your garde is :  A");

        }
        else if (yourpercentage >=70 && yourpercentage <80){
            System.out.println(" your grade is : B");

        }
        else if(yourpercentage >= 60 && yourpercentage <70){
        System.out.println( " your grade is : c");
        }
        else if(yourpercentage >= 50 && yourpercentage < 60){
            System.out.println(" your grade is : D");
        }
        else if(yourpercentage >=35 && yourpercentage <50){
            System.out.println(" your grade is : E");

        }
        else if(yourpercentage<35){
            System.out.println(" your are : fail
            ");
        };

        };

    
}
