

public class Main {
    public static void main(String[] args) throws InterruptedException{

        //usei os threads pra fazer isso
        int segundos = 0;

        while (true) {
            System.out.printf("Cronômetro: %02d:%02d\n", segundos / 60, segundos % 60);
            segundos++;
            Thread.sleep(1000);
        }

    }
}