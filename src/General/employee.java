package General;

public class employee {
    protected int empid;
    private String ename;

    public employee(int empid, String ename) {
        this.empid = empid;
        this.ename = ename;
    }

    public double earnings(double basic) {
        double da = 0.8 * basic;   // 80% of basic
        double hra = 0.15 * basic; // 15% of basic
        return basic + da + hra;
    }

    public String getName() {
        return ename;
    }
}
