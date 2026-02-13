package com.miguecode.calculadoraEdades;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    /*
    Calculadora de Edades
    Crear un programa que permita a los usuarios calcular estadísticas simples sobre
    edades. El programa almacenará edades en un ArrayList, y permitirá a los usuarios realizar
    operaciones básicas.


    Funcionalidades
    1. Agregar Edad: Los usuarios podrán agregar edades a una lista. Cada edad debe ser un
    número entero.
    2. Calcular Promedio: El programa calculará y mostrará el promedio de las edades en la lista.
    3. Encontrar Edad Máxima: El programa encontrará y mostrará la edad máxima en la lista.
    4. Encontrar Edad Mínima: El programa encontrará y mostrará la edad mínima en la lista.
    5. Ver Lista de Edades: Los usuarios podrán ver la lista de edades ingresadas.
    6. Salir: Permite salir del programa.
    Instrucciones para el Usuario:
    Inicie el programa.
    1. Agregue edades a la lista proporcionando un número entero para cada una.
    2. Calcule el promedio de las edades en la lista.
    3. Encuentre la edad máxima en la lista.
    4. Encuentre la edad mínima en la lista.
    5. Vea la lista de edades en cualquier momento.
    6. Si desea salir del programa, seleccione "Salir".
     */
    static ArrayList<Short> edades = new ArrayList<Short>();
    static Scanner entrada = new Scanner(System.in);
    static void main(String[] args) {


        short opcion = 0;

        System.out.println("---- Bienvenido a su calculador de edades -----");
        do {
            imprimirMenu();
            try {
                opcion = Short.parseShort(entrada.nextLine());
                redireccionarOpcion(opcion);
            } catch (NumberFormatException e) {
                System.out.println("---- Error: Ingresaste un valor erroneo, intenta de nuevo ----");
            }

            System.out.println();
        }while (opcion != 6);


    }

    static void redireccionarOpcion(short opcion) {
        switch (opcion) {
            case 1:
                agregarEdad();
                break;
            case 2:
                calcularPromedio();
                break;
            case 3:
                edadMaxima();
                break;
            case 4:
                edadMinima();
                break;
            case 5:
                listarEdades();
                break;
            case 6:
                System.out.println("---- Ha salido del programa ----");
                break;
            default:
                System.out.println("---- Opcion incorrecta ----");
        }
    }

    static void imprimirMenu () {
        System.out.println("---- MENÚ ----");
        System.out.println("1. Agregar edad");
        System.out.println("2. Calcular promedio");
        System.out.println("3. Encontrar edad máxima");
        System.out.println("4. Encontrar edad mínima");
        System.out.println("5. Ver lista de edades");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }

    static void agregarEdad() {
        System.out.print("Ingrese la edad: ");
        short edad = Short.parseShort(entrada.nextLine());
        if (edad <= 0) {
            System.out.println("---- La edad no puede ser menor o igual a cero ----");
            return;
        }
        edades.add(edad);
        System.out.println("---- Edad ingresada correctamente ----");
    }

    static void calcularPromedio() {
        int sumaEdades = 0;
        double promedio;
        for(short edad: edades) {
            sumaEdades+=edad;
        }
        promedio = (double) sumaEdades/edades.size();
        System.out.printf("---- El promedio de edades es: %.2f", Math.round(promedio *100.0)/100.0);
    }

    static void edadMaxima() {
        short edadMaxima;

        if (estaVacio()) return;

        edadMaxima = edades.getFirst();
        for (int i = 1; i < edades.size(); i++) {
            if (edadMaxima < edades.get(i)) {
                edadMaxima = edades.get(i);
            }
        }
        System.out.printf("---- La edad maxima es %d ----\n", edadMaxima);
    }

    static void edadMinima () {
        short edadMinima;

        if (estaVacio()) return;

        edadMinima = edades.getFirst();
        for (int i = 1; i < edades.size(); i++) {
            if (edadMinima > edades.get(i)) {
                edadMinima = edades.get(i);
            }
        }
        System.out.printf("---- La edad maxima es %d ----\n", edadMinima);
    }

    static void listarEdades() {
        System.out.println("---- Edades ---- ");

        if (estaVacio()) return;

        for (short edad: edades) {
            System.out.println("- "+ edad + (edad > 1?" años":" año"));
        }
    }

    static boolean estaVacio() {
        if (edades.size() == 0) {
            System.out.println("---- No hay datos de edades ingresados ----");
            return true;
        }

        return false;
    }
}
