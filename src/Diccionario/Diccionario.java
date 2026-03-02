package Diccionario;

import java.util.HashMap;

public class Diccionario {
    static HashMap<String, String> diccionario = new HashMap<>(8);

    public Diccionario() {
        diccionario.put("caliente", "hot");
        diccionario.put("rojo", "red");
        diccionario.put("ardiente", "hot");
        diccionario.put("verde", "green");
        diccionario.put("agujetas", "stiff");
        diccionario.put("abrasador", "hot");
        diccionario.put("hierro", "iron");
        diccionario.put("grande", "big");
    }

    public String sinonimo(String palabra) {

        String sinonimo = "";
        int coma = 0;
        for (String key : diccionario.keySet()) {
            if (diccionario.get(palabra).equals(diccionario.get(key)) && !palabra.equals(key)) {
                sinonimo += String.format("%s", coma==0?key+", ":key);
                coma++;
            }
        }

        return sinonimo;
    }
}
