package com.mycompany.buclesanimados;

public class Buclesanimados {
    public static void main(String[] args) {
        String[] ciudades = {"Quito", "Guayaquil", "Cuenca"};
        String[] semanas = {"Semana 1", "Semana 2"};
        String[] dias = {"Lun", "Mar", "Mie", "Jue", "Vie", "Sab", "Dom"};

        double[][][] temperaturas = new double[ciudades.length][semanas.length][dias.length];

        // Quito
        temperaturas[0][0] = new double[]{13.5, 14.2, 14.0, 13.8, 15.1, 16.0, 15.5};
        temperaturas[0][1] = new double[]{12.9, 13.1, 13.8, 14.4, 14.0, 15.2, 15.0};
        // Guayaquil
        temperaturas[1][0] = new double[]{26.0, 26.5, 27.2, 28.0, 28.5, 29.1, 28.7};
        temperaturas[1][1] = new double[]{25.8, 26.2, 27.0, 27.5, 28.3, 28.9, 29.0};
        // Cuenca
        temperaturas[2][0] = new double[]{14.0, 14.4, 14.6, 15.0, 15.2, 15.5, 15.3};
        temperaturas[2][1] = new double[]{13.8, 14.0, 14.2, 14.7, 15.0, 15.1, 15.0};

        double[][] promedios = new double[ciudades.length][semanas.length];

        for (int c = 0; c < ciudades.length; c++) {                // ciudades
            for (int s = 0; s < semanas.length; s++) {             // semanas
                double suma = 0.0;
                for (int d = 0; d < dias.length; d++) {            // días
                    suma += temperaturas[c][s][d];
                }
                promedios[c][s] = suma / dias.length;
            }
        }

        // Resultados
        System.out.println("Promedio de temperaturas por Ciudad y Semana (°C):\n");
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("Ciudad: " + ciudades[c]);
            for (int s = 0; s < semanas.length; s++) {
                System.out.printf("  %s: %.2f °C%n", semanas[s], promedios[c][s]);
            }
            System.out.println();
        }

        System.out.println("Detalle diario:");
        for (int c = 0; c < ciudades.length; c++) {
            for (int s = 0; s < semanas.length; s++) {
                System.out.print(ciudades[c] + " - " + semanas[s] + ": ");
                for (int d = 0; d < dias.length; d++) {
                    System.out.printf("%s=%.1f ", dias[d], temperaturas[c][s][d]);
                }
                System.out.println();
            }
        }
    }
}
