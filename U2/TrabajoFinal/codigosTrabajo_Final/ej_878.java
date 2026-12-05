import java.util.Scanner;

public class ej_878 {
    public static void main(String[] args) {
        int num_grupos=0, contador=0, num_registros=0, menor_consumo_general=1000, mayor_consumo_general=0, mas_de_800=0, menos_de_300=0, consumo_intermedios=0,
        registros_rechazados=0, registros_aceptados=0, mayor_consumo_individual=0, menor_consumo_individual=1000,
        consumo_energetico=0, total_consumo=0;
        float promedio=0.0f;
        int aux=1, aux_1=1;
        Scanner scanner = new Scanner(System.in);
        while (aux_1==1) {
            num_grupos=0; contador=0; num_registros=0; menor_consumo_general=1000; mayor_consumo_general=0; mas_de_800=0; menos_de_300=0; consumo_intermedios=0;
            registros_rechazados=0; registros_aceptados=0; mayor_consumo_individual=0; menor_consumo_individual=1000;
            consumo_energetico=0; total_consumo=0; promedio=0.0f;
            System.out.print("Ingrese la cantidad de grupos a procesar: ");
            num_grupos = scanner.nextInt();
        while(contador<num_grupos){
            menor_consumo_individual=1000;
            mayor_consumo_individual=0;
            aux=1;
            contador++;
            for (int i = 1; i < 16; i++) {
                System.out.println("Ingrese el consumo energetico del medidor "+ i +" del grupo "+ contador);
                consumo_energetico = scanner.nextInt();
                while (consumo_energetico<0 || consumo_energetico>1000){
                    System.out.println("Valor rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    consumo_energetico = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_consumo+=consumo_energetico;
                    if (consumo_energetico>mayor_consumo_individual){
                        mayor_consumo_individual=consumo_energetico;
                    }
                    if (consumo_energetico<menor_consumo_individual){
                        menor_consumo_individual=consumo_energetico;
                    }
                    if (consumo_energetico>mayor_consumo_general){
                        mayor_consumo_general=consumo_energetico ;
                    }
                    if (consumo_energetico<menor_consumo_general){
                        menor_consumo_general=consumo_energetico;
                    }
                    if(consumo_energetico<300){
                        menos_de_300++;
                    }else if (consumo_energetico>800){
                        mas_de_800++;
                    }else{
                        consumo_intermedios++;
                    }
            }
                System.out.println("El consumo mas alto registrado del grupo " + contador + " es: " + mayor_consumo_individual);
                System.out.println("El consumo mas bajo registrado del grupo " + contador + " es: " + menor_consumo_individual);
        }
        num_registros= registros_aceptados+registros_rechazados;
        promedio = (float) total_consumo / (float) registros_aceptados;
        while (aux==1) { 
            System.out.println("El numero de registros totales es: " + num_registros);
            System.out.println("El numero de registros aceptados es: " + registros_aceptados);
            System.out.println("El numero de registros rechazados es: " + registros_rechazados);
            System.out.println("El promedio del consumo energetico es: " + promedio);
            System.out.println("El mayor consumo energetico registrado entre todos los grupos es: " + mayor_consumo_general);
            System.out.println("El menor consumo energetico registrado entre todos los grupos es: " + menor_consumo_general);
            System.out.println("CLASIFICACION" );
            System.out.println("El numero de registros con un consumo energetico mayor a 800 kW/h es: " + mas_de_800);
            System.out.println("El numero de registros con un consumo energetico entre 300 y 800 kW/h es: " + consumo_intermedios);
            System.out.println("El numero de registros con un consumo energetico menor a 300 kW/h es: " + menos_de_300);
            System.out.println("Desea volver a imprimir los resultados? presione 1 para SI, si desea salir cualquier otro numero");
            aux = scanner.nextInt();
        }
            System.out.println("Desea ejecutar el programa de nuevo? presione 1 para SI, si desea salir cualquier otro numero");
            aux_1 = scanner.nextInt();
        }
        scanner.close();
    }
}
