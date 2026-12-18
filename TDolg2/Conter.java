package TDolg2;

public class Conter {

    static int count = 0;

    Conter() {
        count++;
    }

    public static void main(String[] args) {
        Conter c1 = new Conter();
        Conter c2 = new Conter();
        Conter c3 = new Conter();
        Conter c4 = new Conter();

        IO.println("Создано объектов: " + Conter.count);
    }
}