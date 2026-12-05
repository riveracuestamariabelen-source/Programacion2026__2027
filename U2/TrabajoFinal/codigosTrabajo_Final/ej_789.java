import java.util.Scanner;

public class ej_789 {
    public static void main(String[] args) {
        int grupos=0, contador=0, num_registros=0, frecuencia_resp=0, frecuencia_cardiaca=0, temp_corporal=0, saturacion_oxigeno=0, peso=0,
        registros_rechazados=0, registros_aceptados=0, registro_mayor_individual=0, registro_menor_individual=100,
        registro=0, total_valores=0, tipo_registro=0;
        float promedio=0.0f;
        int aux=1, aux_1=1, aux_2=1;
        Scanner scanner = new Scanner(System.in);
        while (aux_1==1) {
            grupos=0; contador=0; num_registros=0; frecuencia_resp=0; frecuencia_cardiaca=0; temp_corporal=0; saturacion_oxigeno=0; peso=0;
            registros_rechazados=0; registros_aceptados=0; registro_mayor_individual=0; registro_menor_individual=100;
            registro=0; total_valores=0; promedio=0.0f;
            System.out.print("Ingrese la cantidad de grupos de registros a procesar: ");
            grupos = scanner.nextInt();
        while(contador<grupos){
            registro_mayor_individual=0;
            registro_menor_individual=100;
            aux=1;
            contador++;
            for (int i = 1; i < 9; i++) {
                aux_2=1;
                System.out.println("Ingrese el registro "+ i +" del grupo "+ contador);
                registro = scanner.nextInt();
                while (registro<0 || registro>100){
                    System.out.println("Valor rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    registro = scanner.nextInt();
                    registros_rechazados++;
                }
                while(aux_2==1){ 
                    System.out.println("Ingrese el tipo de registro ");
                    System.out.println("1= Frecuencia Respiratoria");
                    System.out.println("2= Frecuencia Cardiaca");
                    System.out.println("3= Temperatura Corporal");
                    System.out.println("4= Saturacion de oxigeno");
                    System.out.println("5= Peso");
                    tipo_registro = scanner.nextInt();
                    switch (tipo_registro) {
                        case 1:
                            frecuencia_resp++;
                            aux_2=3;
                            break;
                        case 2:
                            frecuencia_cardiaca++;
                            aux_2=3;
                            break;  
                        case 3:
                            temp_corporal++;
                            aux_2=3;
                            break;
                        case 4:
                            saturacion_oxigeno++;
                            aux_2=3;
                            break;
                        case 5:
                            peso++;
                            aux_2=3;
                            break;  
                        default:
                            System.out.println("Tipo no valido. Ingrese nuevamente");
                            aux_2=1;
                    }
                }
                    registros_aceptados++;
                    total_valores+=registro;
                    if (registro>registro_mayor_individual){
                        registro_mayor_individual=registro;
                    }
                    if (registro<registro_menor_individual){
                        registro_menor_individual=registro;
                    }
            }
                System.out.println("El registro mayor del grupo " + contador + " es: " + registro_mayor_individual);
                System.out.println("El registro menor del grupo " + contador + " es: " + registro_menor_individual);
        }
        num_registros= num_registros+registros_aceptados+registros_rechazados;
        promedio = (float) total_valores / (float) registros_aceptados;
        while (aux==1) { 
            System.out.println("El numero de registros totales es: " + num_registros);
            System.out.println("El numero de registros aceptados es: " + registros_aceptados);
            System.out.println("El numero de registros rechazados es: " + registros_rechazados);
            System.out.println("El promedio de los registros es: " + promedio);
            System.out.println("CLASIFICACION" );
            System.out.println("N° Registros de tipo Frecuencia Cardiaca: " + frecuencia_cardiaca);
            System.out.println("N° Registros de tipo Frecuencia Respiratoria:" + frecuencia_resp);
            System.out.println("N° Registros de tipo Temperatura Corporal:" + temp_corporal);
            System.out.println("N° Registros de tipo Saturacion oxigeno:" + saturacion_oxigeno);
            System.out.println("N° Registros de tipo Peso:" + peso);
            System.out.println("Desea volver a imprimir los resultados? presione 1 para SI, si desea salir cualquier otro numero");
            aux = scanner.nextInt();
        }
            System.out.println("Desea ejecutar el programa de nuevo? presione 1 para SI, si desea salir cualquier otro numero");
            aux_1 = scanner.nextInt();
        }
        scanner.close();
    }
}
