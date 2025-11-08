public class App {
    public static void main(String[] args) throws Exception {
        int anchura = Integer.parseInt(
                System.console().readLine("Por favor, introduzca la anchura del rectángulo (como mínimo 2): "));
        int altura = Integer.parseInt(
                System.console().readLine("Ahora introduzca la altura (como mínimo 2): "));

        if (anchura >= 2 && altura >= 2) {

            for (int i = 1; i <= altura; i++) {
                for (int j = 1; j <= anchura; j++) {
                    System.out.print((j == 1)? "* ": (j == anchura)? "* " : (i == 1) ? "* " : (i == altura) ? "* " : "  ");
                }
                System.out.println();
            }

        } else {
            System.out.println(
                    "Lo siento, los datos introducidos no son correctos, el valor mínimo para la altura y la anchura es 2.");
        }

    }
}
