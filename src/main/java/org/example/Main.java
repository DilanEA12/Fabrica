package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /*Programar una funcion que permita calcular el salario basico
        de un analista de datos de sura en contranto de practicas*/

        /* 1-calcular las cesantias
           2-Calcular los intereses de laas cesantias
           3-Calcular la prima de servicios
           4-Calcular las vacaciones
         */

        /*Paso1:Simulando el cliente para pedir datos*/
        Scanner leer = new Scanner(System.in);

        System.out.print("Digita el nombre completo de el empleado: ");
        String nombres = leer.nextLine();

        System.out.print("Digite la documento de el empleado: ");
        String documento = leer.nextLine();

        System.out.print("Digite el correo de el empleado: ");
        String correo = leer.nextLine();

        System.out.print("Digite la direccion de el empleado: ");
        String direccion = leer.nextLine();

        System.out.print("Digite el número de la cuenta de el empleado: ");
        String numeroCuenta = leer.nextLine();

        System.out.print("Digite el salario mensual de el empleado: ");
        Double salarioMensual = leer.nextDouble();

        System.out.print("Número de dias trabajados: ");
        Integer diasTrabajados = leer.nextInt();

        System.out.print("Valor de las horas extras: ");
        Integer valorHoraExtra = leer.nextInt();

        System.out.print("Número de horas extras: ");
        Integer cantidadHorasExtras = leer.nextInt();

        /*Llamando o subscribiendo contratos con las funciones*/

        /*Llamando a calcular cesantias*/
        Double cesantias = calcular_cesantias(salarioMensual,diasTrabajados);

        /*Llamando a calcular intereses de las cesantias*/
        Double interesesCesantias = calcular_intereses_cesantias(salarioMensual);

        /*Llamando Calcular prima de los servicios*/
        Double primaServicios = calcular_prima_servicios(salarioMensual,diasTrabajados);

        /*Llamando calcular las vacaciones*/
        Double vacaciones = calcular_vacaciones(salarioMensual);

        /*Salidas*/
        System.out.println("Cesantias: " + cesantias);
        System.out.println("Intereses de las cesantias: " + interesesCesantias);
        System.out.println("Prima de servicios: " + primaServicios);
        System.out.println("Vacaciones: " + vacaciones);

        Double totalLiquidacion = cesantias+interesesCesantias+primaServicios+vacaciones;
        System.out.println("\nTotal: " + totalLiquidacion);

    }
    /*Fabrica funciones*/

    public static Double calcular_cesantias (Double salarioMensual,Integer diasTrabajados){
        Double cesantias = salarioMensual*(diasTrabajados/360);
        return cesantias;
    }

    public static Double calcular_intereses_cesantias(Double salarioMensual){
        Double intereses = salarioMensual*0.12;
        return intereses;
    }

    public static Double calcular_prima_servicios (Double salarioMensual,Integer diasTrabajados) {
        Double prima = salarioMensual*(diasTrabajados/360);
        return prima;
    }

    public static Double calcular_vacaciones (Double salarioMensual) {
        Double vacaciones = salarioMensual*0.5;
        return vacaciones;
    }





}