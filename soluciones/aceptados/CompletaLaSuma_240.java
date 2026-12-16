
import java.io.*;
import java.util.StringTokenizer;

public class CompletaLaSuma_240 {

    private static class Numero {

        final int base, peso, minimo;

        Numero(String texto) {
            int valor = 0;
            int posicion = 0;

            for (int i = 0; i < texto.length(); i++) {
                char c = texto.charAt(i);
                valor *= 10;

                if (c == '-') {
                    posicion = i;
                } else {
                    valor += c - '0';
                }
            }

            int p = 1;

            for (int i = posicion + 1; i < texto.length(); i++) {
                p *= 10;
            }

            base = valor;
            peso = p;
            minimo = posicion == 0 && texto.length() > 1 ? 1 : 0;
        }

        int completar(int digito) {
            return base + digito * peso;
        }
    }

    private static String resolver(Numero a, Numero b, Numero c) {

        long objetivo = (long) c.base - a.base - b.base + 9L * c.peso;

        boolean bPrimero = b.peso <= c.peso;

        int pesoBajo = bPrimero ? b.peso : c.peso;
        int pesoAlto = bPrimero ? c.peso : b.peso;

        int minBajo = bPrimero ? b.minimo : 0;
        int maxBajo = bPrimero ? 9 : 9 - c.minimo;

        int minAlto = bPrimero ? 0 : b.minimo;
        int maxAlto = bPrimero ? 9 - c.minimo : 9;

        long factor = pesoAlto / pesoBajo;

        String solucion = null;

        for (int x = a.minimo; x <= 9; x++) {

            long resto = objetivo - (long) x * a.peso;

            if (resto < 0 || resto % pesoBajo != 0) {
                continue;
            }

            long q = resto / pesoBajo;

            if (q < minBajo) {
                continue;
            }

            long desde = Math.max(
                    minAlto,
                    (Math.max(0L, q - maxBajo) + factor - 1) / factor
            );

            long hasta = Math.min(
                    maxAlto,
                    (q - minBajo) / factor
            );

            if (desde > hasta) {
                continue;
            }

            if (desde < hasta || solucion != null) {
                return "VARIAS";
            }

            int alto = (int) desde;
            int bajo = (int) (q - factor * alto);

            int y = bPrimero ? bajo : alto;
            int z = 9 - (bPrimero ? alto : bajo);

            solucion = a.completar(x) + " "
                    + b.completar(y) + " "
                    + c.completar(z);
        }

        return solucion == null ? "IMPOSIBLE" : solucion;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(System.out)
        );

        String linea;

        while ((linea = br.readLine()) != null) {

            StringTokenizer st = new StringTokenizer(linea);

            if (!st.hasMoreTokens()) {
                continue;
            }

            Numero a = new Numero(st.nextToken());
            Numero b = new Numero(st.nextToken());
            Numero c = new Numero(st.nextToken());

            bw.write(resolver(a, b, c));
            bw.newLine();
        }

        bw.flush();
    }
}
