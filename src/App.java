public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.print("Por favor, introduzca un número entero (de 5 cifras como máximo): ");
            int num = Integer.parseInt(System.console().readLine());
            boolean capicua = false;
            if (num < 10) {
                capicua = true;
            }
            if (!capicua && num < 100) {
                int primero = num / 10;
                int segundo = num % 10;
                if (primero == segundo) {
                    capicua = true;
                }
            }
            if (!capicua && num < 1000) {
                int primero = num / 100;
                int segundo = (num % 100) % 10;
                if (primero == segundo) {
                    capicua = true;
                }
            }
            if (!capicua && num < 10000) {
                int primero = num / 1000;
                int segundo = (num % 1000) / 100;
                int penultimo = ((num % 1000) % 100) / 10;
                int ultimo = ((num % 1000) % 100) % 10;
                if (primero == ultimo && penultimo == segundo) {
                    capicua = true;
                }
            }
            if (!capicua && num < 100000) {
                int primero = num / 10000;
                int segundo = (num % 10000) / 1000;
                int penultimo = (((num % 10000) % 1000) % 100) / 10;
                int ultimo = (((num % 10000) % 1000) % 100) % 10;
                if (primero == ultimo && penultimo == segundo) {
                    capicua = true;
                }
            }
            System.out.printf("El número introducido %s es capicúa.", ((capicua == true) ? "" : "no"));

        } catch (NumberFormatException e) {
            System.out.println("Debe introducir un número entero");
        } catch (Exception e) {
            System.out.println("Error inesperado");

        }
    }
}
