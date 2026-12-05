import java.util.Scanner;
public class ej_341 {
    public static void main(String[] args) {
        int num_huespedes=0, contador=0, num_registros=0, num_pocas_noches=0, num_algunas_noches=0, num_muchas_noches=0, 
        registros_rechazados=0, registros_aceptados=0, registro_mayor=0, registro_menor=30, 
        registro=0, suma_valores_registros=0;
        float promedio=0.0f;
        Scanner scanner = new Scanner(System.in);
        System.out.println("BIENVENIDO AL SISTEMA DE REGISTROS DE HUESPEDES");
        System.out.print("Ingrese la cantidad de huespedes a registrar: ");
        num_huespedes = scanner.nextInt();
        while(contador<num_huespedes){
            contador++;
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese registro "+ i +" del huesped numero "+ contador);
                registro = scanner.nextInt();
                while (registro<0 || registro>30){
                    System.out.println("Registro rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    registro = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    suma_valores_registros+=registro;
                    if (registro>registro_mayor){
                        registro_mayor=registro;
                    }
                    if (registro<registro_menor){
                        registro_menor=registro;
                    }
                    if(registro<=5){
                        num_pocas_noches++;
                    }else if(registro>=6 && registro<=10){
                        num_algunas_noches++;
                    }else{
                        num_muchas_noches++;
                    }
                 
            }
        }
        num_registros= num_registros+registros_aceptados+registros_rechazados;
        promedio = (float) suma_valores_registros / (float) registros_aceptados;
        System.out.println("El numero de registros totales es: " + num_registros);
        System.out.println("El numero de registros aceptados es: " + registros_aceptados);
        System.out.println("El numero de registros rechazados es: " + registros_rechazados);
        System.out.println("El promedio de los registros es: " + promedio);
        System.out.println("El registro de mas noches es: " + registro_mayor);
        System.out.println("El registro de menos noches es: " + registro_menor);
        System.out.println("CLASIFICACION DE REGISTROS POR NOCHES:" );
        System.out.println("El numero de registros de 1 a 5 noches es: " + num_pocas_noches);
        System.out.println("El numero de registros de 6 a 10 noches es: " + num_algunas_noches);
        System.out.println("El numero de registros de 11 o más noches es: " + num_muchas_noches);
        scanner.close();
    }

}