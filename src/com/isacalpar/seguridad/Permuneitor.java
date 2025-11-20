package com.isacalpar.seguridad;

import com.isacalpar.ejecutable.AmigoInvisible;

public class Permuneitor {

    public static void main(String[] args) {
        String mensaje = "Holaqsdfndsdjfnasdf";
        String clave = "hola";
        String mensajeEncriptado = encriptar(mensaje, clave);
       String mensajeDes = desencriptar(mensajeEncriptado, clave);
       String codigoHas = huella(mensajeEncriptado);
        System.out.println(mensajeEncriptado);
        System.out.println(mensajeDes);
        System.out.println(codigoHas);

    }

    private static final String ALFABETO = "aáàbcçdeéèfghiiïjklmnñoóòpqrstuúüüvwxyz \t! ><.,;:+-*/^%&(){}[]@~ \\ºª0123456789" +
            "AÁÀBCÇDEÉÈFGHIÍÏJKLMNÑOÓÒPQRSTUÚÙÜVWXYZ";

    public static String encriptar(String mensaje, String clave){
        String permutacion = "";
        if (mensaje.isEmpty() || clave.isEmpty()){
            String s = AmigoInvisible.printError("Introduzca un mensaje y clave!!");
        }
        for(int i = 0; i < clave.length(); i++) {
            char letra = clave.charAt(i);
            if(ALFABETO.indexOf(letra) >= 0)        //Esto significa que el alfabeto tiene el caracter
                if (permutacion.indexOf(letra) < 0){
                    permutacion += letra;
            }
            }

        for(int i = ALFABETO.length() -1; i >= 0; i--){ // Menor estricto verifica que caracter no se encuentra
            char caracter = ALFABETO.charAt(i);
            if (permutacion.indexOf(caracter) < 0){
                permutacion += caracter;
            }

        }
        String resultado = "";
       for (int i = 0; i < mensaje.length(); i++){
           char c = mensaje.charAt(i);
           int pos = ALFABETO.indexOf(c);
           if (pos >= 0){
               resultado += permutacion.charAt(pos);
           }else{
               resultado += c;
           }

       }
        return resultado;
    }


    public static String desencriptar(String mensaje, String clave){
        String permutacion = "";
        if (mensaje.isEmpty() || clave.isEmpty()){
            throw new IllegalArgumentException("Introduzca un mensaje y clave!!");
        }
        for(int i = 0; i < clave.length(); i++) {
            char letra = clave.charAt(i);
            if(ALFABETO.indexOf(letra) >= 0)        //Esto significa que el alfabeto tiene el caracter
                if (permutacion.indexOf(letra) < 0){
                    permutacion += letra;
                }
        }

        for(int i = ALFABETO.length() -1; i >= 0; i--){ // Menor estricto verifica que caracter no se encuentra
            char caracter = ALFABETO.charAt(i);
            if (permutacion.indexOf(caracter) < 0){
                permutacion += caracter;
            }

        }
        String resultado = "";
        for (int i = 0; i < mensaje.length(); i++){
            char c = mensaje.charAt(i);
            int pos = permutacion.indexOf(c);
            if (pos >= 0){
                resultado += ALFABETO.charAt(pos);
            }else{
                resultado += c;
            }
        }
        return resultado;
    }

    private static String huella(String mensaje){
        if(mensaje.equals(null) || mensaje.isEmpty()){
            return "0000000000";
        }
        int primo = 17, tama = mensaje.length(), mitad = tama / 2, h1 = tama, h2 = Integer.MAX_VALUE - mitad;
        for (int i = 0; i < mitad; i++){
           char c1 = mensaje.charAt(i), c2 = mensaje.charAt(tama-i-1);
           h1 = h1 * primo + (c1 ^ c2);
           h2 = (h2-c2) - c1 * primo;
        }
        int resul = h1 ^ h2;
        if (resul < 0 ){
            resul = resul + Integer.MAX_VALUE;
        }
        String resulTexto = String.valueOf(resul);
        while(resulTexto.length() < 10){
            resulTexto = "0";
        }
        return resulTexto;
    }
}

