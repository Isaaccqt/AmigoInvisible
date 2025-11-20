package com.isacalpar.ejecutable;
import java.time.LocalDate;
import java.time.LocalTime;

public class AmigoInvisible {
    public static String printError(String error){
        System.out.println("\n\t\033[31mERROR: " + error + "\033[0m\n");
        return error;
    }
    public static int [] fecha(){

        LocalDate f = LocalDate.now();
        LocalTime h = LocalTime.now();
        int anio = f.getYear();
        int mes = f.getMonthValue();
        int dia = f.getDayOfMonth();
        int hora = h.getHour();
        int minutos = h.getMinute();
        int segundos = h.getSecond();
        int diaSemana = f.getDayOfWeek().getValue();
        return new int[]{
            anio,
            mes,
            dia,
            hora,
            minutos,
            segundos,
            diaSemana
        };
    }
    private static int[] validaFecha(String f){  // "20/11/2025"  null "" "patatas/pescado/atún" "202900/-10/15"

        if (f == null)
            if (f == "");
            if (f == dia);

        }


        return new int[] {1, mes, 3};
    }

}
