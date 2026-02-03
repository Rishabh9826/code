public class loop {
    public static void main(String[] args) {
        int n = 12345;

        while (n > 0) {
            int lastdgit = n % 10;
            System.out.println(lastdgit);
            n = n / 10;
        }
        System.out.println();
    }
}
