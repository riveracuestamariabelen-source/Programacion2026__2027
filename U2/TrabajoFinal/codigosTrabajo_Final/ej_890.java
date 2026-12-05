import java.util.Scanner;

public class ej_890 {
    public static void main(String[] args) {
        int num_grupos=0, contador=0, num_registros=0, menor_produccion_general=1000, mayor_produccion_general=0, mas_de_1000=0, menos_de_500=0, produccion_intermedios=0,
        registros_rechazados=0, registros_aceptados=0, mayor_produccion_individual=0, menor_produccion_individual=1000,
        unidades=0, total_unidades=0;
        float promedio=0.0f;
        int aux=1, aux_1=1;
        Scanner scanner = new Scanner(System.in);
        while (aux_1==1) {
            num_grupos=0; contador=0; num_registros=0; menor_produccion_general=1000; mayor_produccion_general=0; mas_de_1000=0; menos_de_500=0; produccion_intermedios=0;
            registros_rechazados=0; registros_aceptados=0; mayor_produccion_individual=0; menor_produccion_individual=1000;
            unidades=0; total_unidades=0;
            System.out.print("Ingrese la cantidad de grupos a procesar: ");
            num_grupos = scanner.nextInt();
        while(contador<num_grupos){
            menor_produccion_individual=1000;
            mayor_produccion_individual=0;
            aux=1;
            contador++;
            for (int i = 1; i < 16; i++) {
                System.out.println("Ingrese las unidades producidas en el registro "+ i +" del grupo "+ contador);
                unidades = scanner.nextInt();
                while (unidades<20|| unidades>2000){
                    System.out.println("Valor rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    unidades = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_unidades+=unidades;
                    if (unidades>mayor_produccion_individual){
                        mayor_produccion_individual=unidades;
                    }
                    if (unidades<menor_produccion_individual){
                        menor_produccion_individual=unidades;
                    }
                    if (unidades>mayor_produccion_general){
                        mayor_produccion_general=unidades ;
                    }
                    if (unidades<menor_produccion_general){
                        menor_produccion_general=unidades;
                    }
                    if(unidades<500){
                        menos_de_500++;
                    }else if (unidades>1000){
                        mas_de_1000++;
                    }else{
                        produccion_intermedios++;
                    }
            }
                System.out.println("La produccion mas alta registrada del grupo " + contador + " es: " + mayor_produccion_individual);
                System.out.println("La produccion mas baja registrada del grupo " + contador + " es: " + menor_produccion_individual);
        }
        num_registros= registros_aceptados+registros_rechazados;
        promedio = (float) total_unidades / (float) registros_aceptados;
        while (aux==1) { 
            System.out.println("El numero de registros totales es: " + num_registros);
            System.out.println("El numero de registros aceptados es: " + registros_aceptados);
            System.out.println("El numero de registros rechazados es: " + registros_rechazados);
            System.out.println("El promedio de la produccion es: " + promedio);
            System.out.println("La produccion mas alta registrada entre todos los grupos es: " + mayor_produccion_general);
            System.out.println("La produccion mas baja registrada entre todos los grupos es: " + menor_produccion_general);
            System.out.println("---------------------------------------" );
            System.out.println("El numero de registros con una produccion mayor a 1000 unidades es: " + mas_de_1000);
            System.out.println("El numero de registros con una produccion entre 500 y 1000 unidades es: " + produccion_intermedios);
            System.out.println("El numero de registros con una produccion menor a 500 unidades es: " + menos_de_500);
            System.out.println("Desea volver a imprimir los resultados? presione 1 para SI, si desea salir cualquier otro numero");
            aux = scanner.nextInt();
        }
            System.out.println("Desea ejecutar el programa de nuevo? presione 1 para SI, si desea salir cualquier otro numero");
            aux_1 = scanner.nextInt();
        }
        scanner.close();
    }
}
