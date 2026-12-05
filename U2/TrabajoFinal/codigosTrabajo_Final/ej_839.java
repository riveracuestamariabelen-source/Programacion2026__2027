import java.util.Scanner;

public class ej_839 {
    public static void main(String[] args) {
        int num_lotes=0, contador=0, num_registros=0, menor_nivelAlcanzado_general=50, mayor_nivelAlcanzado_general=0, mas_de_50=0, menos_de_30=0, nivelAlcanzado_intermedios=0,
        registros_rechazados=0, registros_aceptados=0, mayor_nivelAlcanzado_individual=0, menor_nivelAlcanzado_individual=1000,
        nivel_alcanzado=0, total_nivelAlcanzado=0;
        float promedio=0.0f;
        int aux=1, aux_1=1;
        Scanner scanner = new Scanner(System.in);
        while (aux_1==1) {
            num_lotes=0; contador=0; num_registros=0; menor_nivelAlcanzado_general=50; mayor_nivelAlcanzado_general=0; mas_de_50=0; menos_de_30=0; nivelAlcanzado_intermedios=0;
            registros_rechazados=0; registros_aceptados=0; mayor_nivelAlcanzado_individual=0; menor_nivelAlcanzado_individual=1000;
            nivel_alcanzado=0; total_nivelAlcanzado=0;
            System.out.print("Ingrese la cantidad de lotes a procesar: ");
            num_lotes = scanner.nextInt();
        while(contador<num_lotes){
            menor_nivelAlcanzado_individual=1000;
            mayor_nivelAlcanzado_individual=0;
            aux=1;
            contador++;
            for (int i = 1; i < 16; i++) {
                System.out.println("Ingrese el nivel alcanzado en el registro "+ i +" del lote "+ contador);
                nivel_alcanzado = scanner.nextInt();
                while (nivel_alcanzado<20|| nivel_alcanzado>2000){
                    System.out.println("Valor rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    nivel_alcanzado = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_nivelAlcanzado+=nivel_alcanzado;
                    if (nivel_alcanzado>mayor_nivelAlcanzado_individual){
                        mayor_nivelAlcanzado_individual=nivel_alcanzado;
                    }
                    if (nivel_alcanzado<menor_nivelAlcanzado_individual){
                        menor_nivelAlcanzado_individual=nivel_alcanzado;
                    }
                    if (nivel_alcanzado>mayor_nivelAlcanzado_general){
                        mayor_nivelAlcanzado_general=nivel_alcanzado ;
                    }
                    if (nivel_alcanzado<menor_nivelAlcanzado_general){
                        menor_nivelAlcanzado_general=nivel_alcanzado;
                    }
                    if(nivel_alcanzado<30){
                        menos_de_30++;
                    }else if (nivel_alcanzado>1000){
                        mas_de_50++;
                    }else{
                        nivelAlcanzado_intermedios++;
                    }
            }
                System.out.println("El nivel mas alto registrado del lote " + contador + " es: " + mayor_nivelAlcanzado_individual);
                System.out.println("El nivel mas bajo registrado del lote " + contador + " es: " + menor_nivelAlcanzado_individual);
        }
        num_registros= registros_aceptados+registros_rechazados;
        promedio = (float) total_nivelAlcanzado / (float) registros_aceptados;
        while (aux==1) { 
            System.out.println("El numero de registros totales es: " + num_registros);
            System.out.println("El numero de registros aceptados es: " + registros_aceptados);
            System.out.println("El numero de registros rechazados es: " + registros_rechazados);
            System.out.println("El promedio de la produccion es: " + promedio);
            System.out.println("El nivel mas alto registrado entre todos los lotes es: " + mayor_nivelAlcanzado_general);
            System.out.println("El nivel mas bajo registrado entre todos los lotes es: " + menor_nivelAlcanzado_general);
            System.out.println("---------------------------------------" );
            System.out.println("El numero de registros con un nivel mayor a 50 es: " + mas_de_50);
            System.out.println("El numero de registros con un nivel entre 30 y 50 es: " + nivelAlcanzado_intermedios);
            System.out.println("El numero de registros con un nivel menor a 30 es: " + menos_de_30);
            System.out.println("Desea volver a imprimir los resultados? presione 1 para SI, si desea salir cualquier otro numero");
            aux = scanner.nextInt();
        }
            System.out.println("Desea ejecutar el programa de nuevo? presione 1 para SI, si desea salir cualquier otro numero");
            aux_1 = scanner.nextInt();
        }
        scanner.close();
    }
}
