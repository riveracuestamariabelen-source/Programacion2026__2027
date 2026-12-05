import java.util.Scanner;

public class ej_790 {
    public static void main(String[] args) {
        int num_participantes=0, contador=0, num_puntajes=0, puntaje_mas_bajo=500, puntaje_mas_alto=0, puntaje_mayor_400=0, puntaje_menor_100=0, puntaje_medio=0,
        registros_rechazados=0, registros_aceptados=0, puntaje_mayor_individual=0, puntaje_menor_individual=500,
        valor=0, total_valores=0;
        float promedio=0.0f;
        int aux=1, aux_1=1;
        Scanner scanner = new Scanner(System.in);
        while (aux_1==1) {
            num_participantes=0; contador=0; num_puntajes=0; puntaje_mas_bajo=500; puntaje_mas_alto=0; puntaje_mayor_400=0; puntaje_menor_100=0; puntaje_medio=0;
            registros_rechazados=0; registros_aceptados=0; puntaje_mayor_individual=0; puntaje_menor_individual=500;
            valor=0; total_valores=0; promedio=0.0f;
            System.out.print("Ingrese la cantidad de participantes: ");
            num_participantes = scanner.nextInt();
        while(contador<num_participantes){
            puntaje_mayor_individual=0;
            puntaje_menor_individual=500;
            aux=1;
            contador++;
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese el puntaje "+ i +" del participante"+ contador);
                valor = scanner.nextInt();
                while (valor<0 || valor>500){
                    System.out.println("Valor rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    valor = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_valores+=valor;
                    if (valor>puntaje_mayor_individual){
                        puntaje_mayor_individual=valor;
                    }
                    if (valor<puntaje_menor_individual){
                        puntaje_menor_individual=valor;
                    }
                    if (valor>puntaje_mas_alto){
                        puntaje_mas_alto=valor;
                    }
                    if (valor<puntaje_mas_bajo){
                        puntaje_mas_bajo=valor;
                    }
                    if(valor<100){
                        puntaje_menor_100++;
                    }else if (valor>400){
                        puntaje_mayor_400++;
                    }else{
                        puntaje_medio++;
                    }
            }
                System.out.println("El puntaje mayor del participante " + contador + " es: " + puntaje_mayor_individual);
                System.out.println("El puntaje menor del participante " + contador + " es: " + puntaje_menor_individual);
        }
        num_puntajes= num_puntajes+registros_aceptados+registros_rechazados;
        promedio = (float) total_valores / (float) registros_aceptados;
        while (aux==1) { 
            System.out.println("El numero de puntajes totales es: " + num_puntajes);
            System.out.println("El numero de puntajes aceptados es: " + registros_aceptados);
            System.out.println("El numero de puntajes rechazados es: " + registros_rechazados);
            System.out.println("El promedio de los puntajes es: " + promedio);
            System.out.println("El valor mayor entre todos los puntajes es: " + puntaje_mas_alto);
            System.out.println("El valor menor entre todos los puntajes es: " + puntaje_mas_bajo);
            System.out.println("CLASIFICACION" );
            System.out.println("El numero de puntajes mayores a 400: " + puntaje_mayor_400);
            System.out.println("El numero de puntajes entre 100 y 400 es: " + puntaje_medio);
            System.out.println("El numero de puntajes menores 100: " + puntaje_menor_100);
            System.out.println("Desea volver a imprimir los resultados? presione 1 para SI, si desea salir cualquier otro numero");
            aux = scanner.nextInt();
        }
            System.out.println("Desea ejecutar el programa de nuevo? presione 1 para SI, si desea salir cualquier otro numero");
            aux_1 = scanner.nextInt();
        }
        scanner.close();
    }
}
