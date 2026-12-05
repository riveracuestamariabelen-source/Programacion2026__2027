import java.util.Scanner;

public class ej_345 {
    public static void main(String[] args) {
        int num_repartidores=0, contador=0, num_registros=0, 
        registros_rechazados=0, registros_aceptados=0, mayor_cantidad_de_entregas=0, menor_cantidad_de_entregas=100, 
        mayor_cantidad_de_entregas_individual=0, menor_cantidad_de_entregas_individual=100,
        entregas, total_entregas=0;
        float promedio;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de repartidores a registrar: ");
        num_repartidores = scanner.nextInt();
        while(contador<num_repartidores){
            mayor_cantidad_de_entregas_individual=0;
            menor_cantidad_de_entregas_individual=500;
            contador++;
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese el registro "+ i +" del repartidor numero "+ contador);
                entregas = scanner.nextInt();
                while (entregas<0 || entregas>500){
                    System.out.println("Registro rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    entregas = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_entregas+=entregas;
                    if (entregas>mayor_cantidad_de_entregas_individual){
                        mayor_cantidad_de_entregas_individual=entregas;
                    }
                    if (entregas<menor_cantidad_de_entregas_individual){
                        menor_cantidad_de_entregas_individual=entregas;
                    }
                    if (entregas>mayor_cantidad_de_entregas){
                        mayor_cantidad_de_entregas=entregas;
                    }
                    if (entregas<menor_cantidad_de_entregas){
                        menor_cantidad_de_entregas=entregas;
                    }
                    
            }
                System.out.println("La mayor cantidad de entregas del repartidor " + contador + " es: " + mayor_cantidad_de_entregas_individual);
                System.out.println("La menor cantidad de entregas del repartidor " + contador + " es: " + menor_cantidad_de_entregas_individual);
        }
        num_registros= num_registros+registros_aceptados+registros_rechazados;
        promedio = (float) total_entregas / (float) registros_aceptados;
        System.out.println("El numero de registros totales es: " + num_registros);
        System.out.println("El numero de registros aceptados es: " + registros_aceptados);
        System.out.println("El numero de registros rechazados es: " + registros_rechazados);
        System.out.println("El promedio de las entregas es: " + promedio);
        System.out.println("CLASIFICACION DE REGISTROS POR CANTIDAD DE ENTREGAS:" );
        System.out.println("La mayor cantidad de entregas registrada es: " + mayor_cantidad_de_entregas);
        System.out.println("La menor cantidad de entregas registrada es: " + menor_cantidad_de_entregas);
        scanner.close();
    }
}
