public class MetodosEstaticos {

    public static int abs(int x) {

        if (x < 0) return -x;
        else return x;
    }

    public static void main(String[] args) {

        int resultado = abs(-10);

        System.out.println(resultado);
    }
}