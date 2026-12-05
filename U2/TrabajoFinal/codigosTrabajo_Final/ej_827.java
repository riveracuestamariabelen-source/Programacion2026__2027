import java.util.Scanner;

public class ej_827 {
    public static void main(String[] args) {
        int num_vendedores=0, contador=0, num_registros=0, menor_cantidad_ventas=5000, mayor_cantidad_ventas=0, ventas_mayor_4000=0, ventas_menor_3000=0, ventas_intermedias=0,
        registros_rechazados=0, registros_aceptados=0, mas_ventas_individual=0, menos_ventas_individual=5000,
        ventas=0, total_ventas=0;
        float promedio=0.0f;
        int aux=1, aux_1=1;
        Scanner scanner = new Scanner(System.in);
        while (aux_1==1) {
            num_vendedores=0; contador=0; num_registros=0; menor_cantidad_ventas=5000; mayor_cantidad_ventas=0; ventas_mayor_4000=0; ventas_menor_3000=0; ventas_intermedias=0;
            registros_rechazados=0; registros_aceptados=0; mas_ventas_individual=0; menos_ventas_individual=5000;
            ventas=0; total_ventas=0; promedio=0.0f;
            System.out.print("Ingrese la cantidad de vendedores: ");
            num_vendedores = scanner.nextInt();
        while(contador<num_vendedores){
            menos_ventas_individual=5000;
            mas_ventas_individual=0;
            aux=1;
            contador++;
            for (int i = 1; i < 11; i++) {
                System.out.println("Ingrese el registro "+ i +" del vendedor "+ contador);
                ventas = scanner.nextInt();
                while (ventas<100 || ventas>5000){
                    System.out.println("Valor rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    ventas = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_ventas+=ventas;
                    if (ventas>mas_ventas_individual){
                        mas_ventas_individual=ventas;
                    }
                    if (ventas<menos_ventas_individual){
                        menos_ventas_individual=ventas;
                    }
                    if (ventas>mayor_cantidad_ventas){
                        mayor_cantidad_ventas=ventas;
                    }
                    if (ventas<menor_cantidad_ventas){
                        menor_cantidad_ventas=ventas;
                    }
                    if(ventas<3000){
                        ventas_menor_3000++;
                    }else if (ventas>4000){
                        ventas_mayor_4000++;
                    }else{
                        ventas_intermedias++;
                    }
            }
                System.out.println("La mayor cantidad de ventas registradas del vendedor " + contador + " es: " + mas_ventas_individual);
                System.out.println("La menor cantidad de ventas registradas del vendedor " + contador + " es: " + menos_ventas_individual);
        }
        num_registros= registros_aceptados+registros_rechazados;
        promedio = (float) total_ventas / (float) registros_aceptados;
        while (aux==1) { 
            System.out.println("El numero de registros totales es: " + num_registros);
            System.out.println("El numero de registros aceptados es: " + registros_aceptados);
            System.out.println("El numero de registros rechazados es: " + registros_rechazados);
            System.out.println("El promedio de las ventas es: " + promedio);
            System.out.println("La mayor cantidad de ventas entre todos los vendedores es: " + mayor_cantidad_ventas);
            System.out.println("La menor cantidad de ventas entre todos los vendedores es: " + menor_cantidad_ventas);
            System.out.println("CLASIFICACION VENTAS" );
            System.out.println("El numero de registros con mas de 4000 ventas es: " + ventas_mayor_4000);
            System.out.println("El numero de registros entre 3000 y 4000 ventases: " + ventas_intermedias);
            System.out.println("El numero de registros menores a 3000 ventas: " + ventas_menor_3000);
            System.out.println("Desea volver a imprimir los resultados? presione 1 para SI, si desea salir cualquier otro numero");
            aux = scanner.nextInt();
        }
            System.out.println("Desea ejecutar el programa de nuevo? presione 1 para SI, si desea salir cualquier otro numero");
            aux_1 = scanner.nextInt();
        }
        scanner.close();
    }
}
