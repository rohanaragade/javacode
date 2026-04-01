public class DeligateNot {
    static void RtoOfficer() throws ArithmeticException {
        System.out.println("RtoOfficer");
        System.out.println(10 / 0);

    }

    static void RtoAgent() {
        System.out.println("RtoAgent");
        RtoOfficer();
    }

    static void RtoOffice() {
        System.out.println("RtoOffice");
        RtoAgent();
    }

    public static void main(String[] args) {
        RtoOffice();
    }
}
