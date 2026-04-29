import java.util.Scanner;
class abc{
    public static void main(String [] args)
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("input first subject mark");
    double f = sc.nextDouble();
    System.out.println("input second subject mark");
    double s = sc.nextDouble();
    System.out.println("input third subject mark");
    double t = sc.nextDouble();
    double total = (f + s + t);
    double ave = total / 3;
    System.out.println("total is" + total);
    System.out.println("average is" + ave);

    if(ave>=50){
        System.out.println("Pass");
    }
    else{
        System.out.println("Fail");
    }

    }
}