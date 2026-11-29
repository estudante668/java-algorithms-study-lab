
import java.util.Locale;

public class RandomSeq {

    public static void main(String[] args) {

        if (args.length != 3) {
            System.err.println("Uso: java RandomSeq N lo hi");
            return;
        }

        int N = Integer.parseInt(args[0]);

        double lo = Double.parseDouble(args[1]);

        double hi = Double.parseDouble(args[2]);

        if (N <= 0 || !Double.isFinite(lo)
                || !Double.isFinite(hi) || lo >= hi
                || !Double.isFinite(hi - lo)) {

            System.err.println("Limites ou quantidade invalidos.");
            return;
        }

        for (int i = 0; i < N; i++) {

            double x = lo + Math.random() * (hi - lo);

            System.out.printf(Locale.US, "%.2f%n", x);
        }
    }
}
