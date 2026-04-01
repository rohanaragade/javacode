public class Deligate {
    static void RtoOfficer() throws InterruptedException  {
        System.out.println("RtoOfficer");
        Thread.sleep(0);

    }

    static void RtoAgent()  throws InterruptedException {
        System.out.println("RtoAgent");
        RtoOfficer();
    }

    static void RtoOffice() throws InterruptedException {
        System.out.println("RtoOffice");
        RtoAgent();
    }

    public static void main(String[] args) throws InterruptedException  {
        RtoOffice();
    }
}

