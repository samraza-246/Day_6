package General;

import java.util.Scanner;
import Marketing.sales;

public class Info {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int empid = sc.nextInt();
        String ename = sc.next();
        double basic = sc.nextDouble();

        sales s = new sales(empid, ename);

        double totalEarning = s.earnings(basic);

        System.out.println("The emp id of the employee is " + empid);
        System.out.println("The total earning is " + totalEarning);

        sc.close();
    }
}
