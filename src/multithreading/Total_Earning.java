package multithreading;

public class Total_Earning {

    int total;

    public void print() {
        for (int i = 0; i <= 10; i++) {
            total = total + 100;
        }
    }

    public static void main(String[] args) {
        Total_Earning obj = new Total_Earning();
        System.out.println(obj.total);
    }
}
