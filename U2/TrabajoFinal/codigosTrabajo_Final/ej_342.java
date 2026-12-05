import java.util.Scanner;

public class ej_342 {
    public static void main(String[] args) {
        int num_trabajadores=0, contador=0, num_registros=0, horas_incompletas=0, horas_completas=0, 
        registros_rechazados=0, registros_aceptados=0, horas=0, total_horas=0;
        float promedio=0.0f;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de trabajadores a registrar: ");
        num_trabajadores = scanner.nextInt();
        while(contador<num_trabajadores){
            contador++;
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese el registro "+ i +" del trabajador numero "+ contador);
                horas = scanner.nextInt();
                while (horas<0 || horas>240){
                    System.out.println("Horas rechazadas, el valor ingresado no es valido, ingrese otra vez el valor:");
                    horas = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_horas+=horas;
                    if(horas<240){
                        horas_incompletas++;
                        System.out.println("En el registro " + i + " el trabajador registra horas incompletas.");
                    }else {
                        horas_completas++;
                        System.out.println("En el registro " + i + " el trabajador registra horas completas.");
                    } 
            }
        }
        num_registros= num_registros+registros_aceptados+registros_rechazados;
        promedio = (float) total_horas / (float) registros_aceptados;
        System.out.println("El numero de registros totales es: " + num_registros);
        System.out.println("El numero de registros aceptados es: " + registros_aceptados);
        System.out.println("El numero de registros rechazados es: " + registros_rechazados);
        System.out.println("El promedio de las horas es: " + promedio);
        System.out.println("CLASIFICACION DE REGISTROS POR HORAS:" );
        System.out.println("El numero de registros de horas incompletas es: " + horas_incompletas);
        System.out.println("El numero de registros de horas completas es: " + horas_completas);
        scanner.close();
    }
}
