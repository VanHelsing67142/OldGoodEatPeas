public  class ClassWork {
    void main() {
        double prise = Integer.parseInt(IO.readln("Какая цена билета? "));
        int ago = Integer.parseInt(IO.readln("Сколько тебе лет? "));
        IO.println("Итоговая цена билета " + prise(prise, ago) + "!");
        int chislo = Integer.parseInt(IO.readln("Напиши любое число "));
        IO.println("Сумма цифр в этом числе = " + sum(chislo));
        String Palindrom = (palindrom(chislo) == 0) ? "не " : "";
        IO.println("Твоё число " + Palindrom + "палиндром!");
        int high = Integer.parseInt(IO.readln("Высота пирамиды "));
        piramida(high);
        int simple = Integer.parseInt(IO.readln("Проверить простое число или нет числа: "));
        String prm = (Simple(simple) == 0) ? " сложное!" : " простое!";
        IO.println("Твоё число" + prm);
        sieve(2, 100);

    }

    public static double prise(double prise, int ago) {
        if (prise < 0) {
            return -1;
        } else if (ago <= 7) {
            return 0;
        } else if (ago <= 17) {
            return prise / 2;
        } else if (ago >= 65) {
            return prise * 0.7;
        } else {
            return prise;
        }
    }

    public static int sum(int chislo) {
        if (chislo < 0) {
            chislo = -1 * chislo;
        }
        int s = 0;
        while (chislo > 0) {
            s += chislo % 10;
            chislo /= 10;
        }
        return s;
    }

    public static int palindrom(int chislo) {
        int s = 0;
        for (int i = 0; i < chislo + 1; i++) {
            if (Math.pow(10, i) > chislo) {
                s += i;
                break;
            }
        }
        if (s == 2){
            if (chislo % 10 == chislo / 10){
                return 1;
            } else {
                return 0;
            }
        }
        for (int i = 1; i <= (s + s % 2) / 2; i++) {
            int a = (int) (chislo % Math.pow(10, i) / Math.pow(10, i - 1));
            int b = (int) (chislo / Math.pow(10, s - i) % Math.pow(10, 1));
            if (a != b) {
                return 0;
            }
        }
        return 1;
    }

    void piramida(int a) {
        for (int i = 0; i < a; i++) {
            String p = "";
            for (int j = 1; j < 2 * a; j++) {
                if (a - i <= j) {
                    if (j <= a + i) {
                        p += "?";
                    } else {
                        p += "!";
                    }
                } else {
                    p += "!";
                }
            }
            IO.println(p);
        }
    }
    public static int Simple(int a){
        for (int i = 2; i <= Math.sqrt(a); i++){
            if (a % i == 0){
                return 0;
            }
        }
        if (a <= 1){
            return 0;
        }
        return 1;
    }
    void sieve(int a, int b){
        boolean[] sieve = new boolean[b+1];
        sieve[0] = true;
        sieve[1] = true;
        for (int i = 2; i <= Math.pow(b, 0.5); i++){
            if (!(sieve[i])){
                for (int j = i*i; j <= b; j+=i){
                    sieve[j] = true;
                }
            }
        }
        for (int i = a; i < b; i++){
            if (!sieve[i]){
                IO.print(i + " ");
            }
        }
    }
}