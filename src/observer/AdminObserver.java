package observer;

public class AdminObserver implements Observer {

    @Override
    public void update(String pesan) {

        System.out.println(
                "\n[NOTIFIKASI ADMIN]");
        System.out.println(pesan);
    }
}