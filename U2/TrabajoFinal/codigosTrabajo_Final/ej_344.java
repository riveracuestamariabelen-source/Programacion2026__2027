import java.util.Scanner;

public class ej_344 {
    public static void main(String[] args) {
        int num_participantes=0, contador=0, num_registros=0, puntaje_bajo=0, puntaje_regular=0, puntaje_alto=0, 
        registros_rechazados=0, registros_aceptados=0, puntuacion_mayor=0, puntuacion_menor=100, puntaje_mayor_individual=0, puntaje_menor_individual=100,
        puntuacion=0, total_procesado=0;
        float promedio=0.0f;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de participantes a registrar: ");
        num_participantes = scanner.nextInt();
        while(contador<num_participantes){
            puntaje_mayor_individual=0;
            puntaje_menor_individual=100;
            contador++;
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese puntaje "+ i +" del participante numero "+ contador);
                puntuacion = scanner.nextInt();
                while (puntuacion<0 || puntuacion>100){
                    System.out.println("Puntaje rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    puntuacion = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_procesado+=puntuacion;
                    if (puntuacion>puntaje_mayor_individual){
                        puntaje_mayor_individual=puntuacion;
                    }
                    if (puntuacion<puntaje_menor_individual){
                        puntaje_menor_individual=puntuacion;
                    }
                    if (puntuacion>puntuacion_mayor){
                        puntuacion_mayor=puntuacion;
                    }
                    if (puntuacion<puntuacion_menor){
                        puntuacion_menor=puntuacion;
                    }
                    if(puntuacion<20){
                        puntaje_bajo++;
                        System.out.println("El puntaje " + i + " del participante " + contador + " es bajo.");
                    }else if(puntuacion>=20 && puntuacion<=80){
                        puntaje_regular++;
                        System.out.println("El puntaje " + i + " del participante " + contador + " es regular.");
                    }else{
                        puntaje_alto++;
                        System.out.println("El puntaje " + i + " del participante " + contador + " es alto.");
                    } 
            }
                System.out.println("El puntaje mayor del participante " + contador + " es: " + puntaje_mayor_individual);
                System.out.println("El puntaje menor del participante " + contador + " es: " + puntaje_menor_individual);
        }
        num_registros= num_registros+registros_aceptados+registros_rechazados;
        promedio = (float) total_procesado / (float) registros_aceptados;
        System.out.println("El numero de registros totales es: " + num_registros);
        System.out.println("El numero de registros aceptados es: " + registros_aceptados);
        System.out.println("El numero de registros rechazados es: " + registros_rechazados);
        System.out.println("El promedio de los puntajes es: " + promedio);
        System.out.println("La puntuacion mayor es: " + puntuacion_mayor);
        System.out.println("La puntuacion menor es: " + puntuacion_menor);
        System.out.println("CLASIFICACION DE REGISTROS POR PUNTAJE:" );
        System.out.println("El numero de registros de puntajes bajos es: " + puntaje_bajo);
        System.out.println("El numero de registros de puntajes regulares es: " + puntaje_regular);
        System.out.println("El numero de registros de puntajes destacados es: " + puntaje_alto);
        scanner.close();
    }
}
