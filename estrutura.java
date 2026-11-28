public class Estrutura {

    public static void main(String[] args) {

        if (args.length < 2) {

            System.out.println("Informe dois numeros.");
            return;
        }

        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);

        int resultado = a + b;

        System.out.println(resultado);
    }
}