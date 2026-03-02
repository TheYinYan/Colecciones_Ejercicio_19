import Diccionario.Diccionario;

public class App {
    public static void main(String[] args) throws Exception {
        Diccionario diccionario = new Diccionario();
        String palabra = "";
        while (palabra.toLowerCase() != "salir") {
            palabra = System.console().readLine("Introduzca una palabra y le daré los sinónimos: ");
            String sinonimo = diccionario.sinonimo(palabra);
            if (!sinonimo.equals("")) {
                System.out.printf("Sinónimos de %s: %s%n",palabra,sinonimo);
            }else{
                System.out.println("No conozco sinónimos de esa palabra");
            }
        }
    }
}
