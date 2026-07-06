public class Test {
    public static void main(String[] args) {

        // P1: ¿qué imprimen estas dos líneas?
        int x = 7;
        int y = 2;
        System.out.println(x / y);
        System.out.println(x % y);

        // P2: ¿esta línea compila? ¿por qué?
        float f = 3.14;
        System.out.println(f);

        // P3: ¿qué letras imprime? (ojo: no hay breaks)
        int dia = 2;
        switch (dia) {
            case 1: System.out.println("A");
            case 2: System.out.println("B");
            case 3: System.out.println("C");
            default: System.out.println("D");
        }
    }
}