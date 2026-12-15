package ss.week6;

public class ConcatThread extends Thread {
    private static String text = ""; // global variable
    private String toe;

    public ConcatThread(String toeArg) {
        this.toe = toeArg;
    }

    public void run() {
        text = text.concat(toe);
    }

    public static void main(String[] args) throws InterruptedException {
        Thread one = new ConcatThread("one;");
        Thread two = new ConcatThread("two;");
        one.start();
        two.start();
        one.join();
        two.join();
        System.out.println(text);
    }
}
