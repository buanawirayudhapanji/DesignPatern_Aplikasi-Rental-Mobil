package observer;

public class CustomerObserver implements Observer {

    @Override
    public void update(String pesan) {

        System.out.println(
                "\n[NOTIFIKASI PELANGGAN]");
        System.out.println(pesan);
    }
}