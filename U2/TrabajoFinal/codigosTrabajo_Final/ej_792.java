import java.util.Scanner;

public class ej_792 {
    public static void main(String[] args) {
        int num_trabajadores=0, contador=0, num_registros=0, menor_cantidad_horas=240, mayor_cantidad_horas=0, horas_mayor_200=0, horas_menor_100=0, horas_intermedias=0,
        registros_rechazados=0, registros_aceptados=0, mas_horas_individual=0, menos_horas_individual=240,
        horas=0, total_horas=0;
        float promedio=0.0f;
        int aux=1, aux_1=1;
        Scanner scanner = new Scanner(System.in);
        while (aux_1==1) {
            num_trabajadores=0; contador=0; num_registros=0; menor_cantidad_horas=240; mayor_cantidad_horas=0; horas_mayor_200=0; horas_menor_100=0; horas_intermedias=0;
            registros_rechazados=0; registros_aceptados=0; mas_horas_individual=0; menos_horas_individual=240;
            horas=0; total_horas=0; promedio=0.0f;
            System.out.print("Ingrese la cantidad de trabajadores: ");
            num_trabajadores = scanner.nextInt();
        while(contador<num_trabajadores){
            menos_horas_individual=240;
            mas_horas_individual=0;
            aux=1;
            contador++;
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese el registro "+ i +" del trabajador "+ contador);
                horas = scanner.nextInt();
                while (horas<0 || horas>240){
                    System.out.println("Valor rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    horas = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_horas+=horas;
                    if (horas>mas_horas_individual){
                        mas_horas_individual=horas;
                    }
                    if (horas<menos_horas_individual){
                        menos_horas_individual=horas;
                    }
                    if (horas>mayor_cantidad_horas){
                        mayor_cantidad_horas=horas;
                    }
                    if (horas<menor_cantidad_horas){
                        menor_cantidad_horas=horas;
                    }
                    if(horas<100){
                        horas_menor_100++;
                    }else if (horas>200){
                        horas_mayor_200++;
                    }else{
                        horas_intermedias++;
                    }
            }
                System.out.println("La mayor cantidad de horas registradas del trabajador " + contador + " es: " + mas_horas_individual);
                System.out.println("La menor cantidad de horas registradas del trabajador " + contador + " es: " + menos_horas_individual);
        }
        num_registros= registros_aceptados+registros_rechazados;
        promedio = (float) total_horas / (float) registros_aceptados;
        while (aux==1) { 
            System.out.println("El numero de registros totales es: " + num_registros);
            System.out.println("El numero de registros aceptados es: " + registros_aceptados);
            System.out.println("El numero de registros rechazados es: " + registros_rechazados);
            System.out.println("El promedio de las horas es: " + promedio);
            System.out.println("La mayor cantidad de horas trabajadas entre todas los trabajadores es: " + mayor_cantidad_horas);
            System.out.println("La menor cantidad de horas trabajadas entre todas los trabajadores es: " + menor_cantidad_horas);
            System.out.println("CLASIFICACION HORAS" );
            System.out.println("El numero de registros con mas de 200 horas es: " + horas_mayor_200);
            System.out.println("El numero de registros entre 100 y 200 horases: " + horas_intermedias);
            System.out.println("El numero de registros menores a 100 horas: " + horas_menor_100);
            System.out.println("Desea volver a imprimir los resultados? presione 1 para SI, si desea salir cualquier otro numero");
            aux = scanner.nextInt();
        }
            System.out.println("Desea ejecutar el programa de nuevo? presione 1 para SI, si desea salir cualquier otro numero");
            aux_1 = scanner.nextInt();
        }
        scanner.close();
    }
}
