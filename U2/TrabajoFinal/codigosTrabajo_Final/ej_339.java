import java.util.Scanner;
public class ej_339 {
    public static void main(String[] args) {
        int num_pacientes=0, contador=0, num_registros=0, num_prioridad_baja=0, num_prioridad_media=0, num_prioridad_alta=0, 
        registros_rechazados=0, registros_aceptados=0, registro_mayor=0, registro_menor=100, 
        registro=0, suma_valores_registros=0;
        float promedio=0.0f;
        Scanner scanner = new Scanner(System.in);
        System.out.println("BIENVENIDO AL SISTEMA DE REGISTROS MEDICOS");
        System.out.print("Ingrese la cantidad de pacientes a registrar: ");
        num_pacientes = scanner.nextInt();
        while(contador<num_pacientes){
            contador++;
            
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese registro "+ i +" del paciente numero "+ contador);
                registro = scanner.nextInt();
                while (registro<0 || registro>100){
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
                    if(registro<30){
                        num_prioridad_baja++;
                        System.out.println("El registro " + i + " del paciente " + contador + " es de prioridad baja.");
                    }else if(registro>=30 && registro<=70){
                        num_prioridad_media++;
                        System.out.println("El registro " + i + " del paciente " + contador + " es de prioridad media.");
                    }else{
                        num_prioridad_alta++;
                        System.out.println("El registro " + i + " del paciente " + contador + " es de prioridad alta.");
                    }
                 
            }
        }
        num_registros= num_registros+registros_aceptados+registros_rechazados;
        promedio = (float) suma_valores_registros / (float) registros_aceptados;
        System.out.println("El numero de registros totales es: " + num_registros);
        System.out.println("El numero de registros aceptados es: " + registros_aceptados);
        System.out.println("El numero de registros rechazados es: " + registros_rechazados);
        System.out.println("El promedio de los registros es: " + promedio);
        System.out.println("El registro mayor es: " + registro_mayor);
        System.out.println("El registro menor es: " + registro_menor);
        System.out.println("CLASIFICACION DE REGISTROS POR PRIORIDAD:" );
        System.out.println("El numero de registros de prioridad baja es: " + num_prioridad_baja);
        System.out.println("El numero de registros de prioridad media es: " + num_prioridad_media);
        System.out.println("El numero de registros de prioridad alta es: " + num_prioridad_alta);
        scanner.close();
    }

}