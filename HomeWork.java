public class HomeWork {
    public static void helper(String[] args){
        start();
        IO.println("Давай посчитаеи корни квадратного уровнения!");
        IO.println("Введи коэффиценты квадратного уравнения через пробел ");
        String[] perexodnik = IO.readln().split(" ");
        double a = Double.parseDouble(perexodnik[0]);
        double b = Double.parseDouble(perexodnik[1]);
        double c = Double.parseDouble(perexodnik[2]);
        korni(a, b, c);
        for (int i = 0; i < 500; i++){
            String k = String.valueOf(i);
            String f = palindrom(k);
            IO.println(i + " : " + f);
        }

    }

    private static void start(){
        IO.println("Привет!");
    }

    private static void korni(double a, double b, double c){
        if (a != 0){
            double d = Math.pow(b, 2) - 4 * a * c;
            if (d < 0){
                IO.println("Корней нет!");
            } else if (d == 0) {
                if (b == 0){
                    IO.println("Корень этого уровнения " + 0 + "!");
                } else {
                    IO.println("Корень этого уравнения " + (-1 * b / (2 * a)) + "!");
                }
            } else {
                IO.println("Корни этого уровнения " + ((-1 * b + Math.pow(d, 0.5)) / (2 * a) + " и " + ((-1 * b - Math.pow(d, 0.5)) / (2 * a)) + "!"));
            }
        } else if (b != 0){
            IO.println("Корень этого уравнения " + (-1 * c / b) + "!");
        } else if (c != 0){
            IO.println("Это уравнение не имеет корней!");
        } else {
            IO.println("Любое число является корнем этого уравнения!");
        }
    }

    private static String palindrom(String a){
        int len = a.length();
        int s = 0;
        for (int i = 0; i < len; i++){
            short n = (short) (a.charAt(i) - '0');
            s = s + n;
        }
        if (s > 10){
            for (int i = 0; i < (len / 2); i++){
                if (a.charAt(i) != a.charAt(len - 1 - i)){
                    return "Твоё число не палиндром!";
                }
            }
            return "Твоё число палиндром!";
        }
        return "У твоего числа сумма цифр меньше 10!";
    }
}
