import java.util.Scanner;
class weightbmi{
    public static void main(String [] args)
{
    Scanner sc = new Scanner(System.in);
    System.out.println("Input Your height");
    double h= sc.nextDouble();
    System.out.println("Input Your Weight");
    double w= sc.nextDouble();
    double bmi = w/((h*h)/10000);
    System.out.println("BMI is" + bmi);
    }
}
