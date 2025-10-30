package Algoritmos.TP4_1.Ej2h;

public class cantLetras {
    // devuelve cuántas letras tiene el numero pasado por parametro
    static int letrasPorNumero(int n) {
        int res = 0;

        // Casos base 1..15
        String[] base = {
            "",           // 0 (no se usa)
            "uno",        // 1
            "dos",        // 2
            "tres",       // 3
            "cuatro",     // 4
            "cinco",      // 5
            "seis",       // 6
            "siete",      // 7
            "ocho",       // 8
            "nueve",      // 9
            "diez",       // 10
            "once",       // 11
            "doce",       // 12
            "trece",      // 13
            "catorce",    // 14
            "quince"      // 15
        };

        if (n >= 1 && n <= 15) {
            res = base[n].length();

        } else if (n >= 16 && n <= 19) {
            // 16..19: "dieci" + unidad
            res = "dieci".length() + letrasPorNumero(n - 10);

        } else if (n >= 20 && n <= 29) {
            // 20..29: "veinte" o "veinti" + unidad
            if (n == 20) {
                res = "veinte".length();
            } else {
                res = "veinti".length() + letrasPorNumero(n - 20);
            }

        } else if (n >= 30 && n <= 99) {
            // 30..99: decena [+ "y" + unidad]
            String[] decenas = {
                "", "", "veinte", "treinta", "cuarenta", "cincuenta",
                "sesenta", "setenta", "ochenta", "noventa"
            };
            int d = n / 10;
            int u = n % 10;
            if (u == 0) {
                res = decenas[d].length();               // 30,40,...,90
            } else {
                res = decenas[d].length() + 1 + letrasPorNumero(u); // +1 por la "y"
            }

        } else if (n == 100) {
            // 100 exacto
            res = "cien".length();

        } else if (n >= 101 && n <= 199) {
            // 101..199: "ciento" + resto
            res = "ciento".length() + letrasPorNumero(n - 100);

        } else if (n >= 200 && n <= 999) {
            // 200..999
            int centenas = n / 100;
            int resto = n % 100;

            String palabraCentena;
            switch (centenas) {
                case 2:  palabraCentena = "doscientos";    break;
                case 3:  palabraCentena = "trescientos";   break;
                case 4:  palabraCentena = "cuatrocientos"; break;
                case 5:  palabraCentena = "quinientos";    break; // irregular
                case 6:  palabraCentena = "seiscientos";   break;
                case 7:  palabraCentena = "setecientos";   break; // irregular
                case 8:  palabraCentena = "ochocientos";   break;
                case 9:  palabraCentena = "novecientos";   break; // irregular
                default: palabraCentena = "";              break;
            }

            if (resto == 0) {
                res = palabraCentena.length();             // 200,300,...,900
            } else {
                res = palabraCentena.length() + letrasPorNumero(resto);
            }

        } else if (n == 1000) {
            res = "mil".length();
        } else {
            // fuera de rango 1..1000 → res queda en 0
            res = 0;
        }

        return res;
    }

    static int totalLetras(int n) {
        int cantLetras = 0;
        if (n != 0)
            cantLetras = totalLetras(n - 1) + letrasPorNumero(n);
        return cantLetras;
    }

    public static void main(String args[]){
        int total = totalLetras(5);
        System.out.println(total);
    }
}
