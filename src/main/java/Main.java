public class Main {
    public static void main(String[] args) {
        Account account = new Account(1000, 1000);
        new Thread(new Runnable() {
            @Override
            public void run() {
                account.transferFrom1To2(1000);
            }
        }).start();

        new Thread(new Runnable() {
            @Override
            public void run() {
               account.transferFrom2To1(1000);
            }
        }).start();

    }
}
