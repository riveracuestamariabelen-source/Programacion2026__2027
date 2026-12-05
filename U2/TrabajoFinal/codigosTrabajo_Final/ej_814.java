import java.util.Scanner;

public class ej_814 {
    public static void main(String[] args) {
        int num_grupos=0, contador=0, num_transacciones=0, valor_mas_bajo=0, valor_mas_alto=0, superior_3000=0, inferior_3000=0,
        registros_rechazados=0, registros_aceptados=0, valor_mayor_individual=0, valor_menor_individual=5000,
        registro=0, total_procesado=0;
        float promedio=0.0f;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de grupos a procesar: ");
        num_grupos = scanner.nextInt();
        while(contador<num_grupos){
            valor_mayor_individual=0;
            valor_menor_individual=5000;
            contador++;
            for (int i = 1; i < 11; i++) {
                System.out.println("Ingrese el registro "+ i +" del grupo numero "+ contador);
                registro = scanner.nextInt();
                while (registro<0 || registro>5000){
                    System.out.println("Valor rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    registro = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_procesado+=registro;
                    if (registro>valor_mayor_individual){
                        valor_mayor_individual=registro;
                    }
                    if (registro<valor_menor_individual){
                        valor_menor_individual=registro;
                    }
                    if (registro>valor_mas_alto){
                        valor_mas_alto=registro;
                    }
                    if (registro<valor_mas_bajo){
                        valor_mas_bajo=registro;
                    }
                    if(registro<3000){
                        inferior_3000++;
                    }else{
                        superior_3000++;
                    } 
            }
                System.out.println("El registro mayor del vendedor " + contador + " es: " + valor_mayor_individual);
                System.out.println("El registro menor del vendedor " + contador + " es: " + valor_menor_individual);
        }
        num_transacciones= num_transacciones+registros_aceptados+registros_rechazados;
        promedio = (float) total_procesado / (float) registros_aceptados;
        System.out.println("El numero de transacciones totales es: " + num_transacciones);
        System.out.println("El numero de transacciones aceptadas es: " + registros_aceptados);
        System.out.println("El numero de transacciones rechazadas es: " + registros_rechazados);
        System.out.println("El promedio de las transacciones es: " + promedio);
        System.out.println("El valor mayor es: " + valor_mas_alto);
        System.out.println("El valor menor es: " + valor_mas_bajo);
        System.out.println("CLASIFICACION DE TRANSACCIONES:" );
        System.out.println("El numero de transacciones mayores a 3000 es: " + superior_3000);
        System.out.println("El numero de transacciones menores a 3000 es: " + inferior_3000);
        scanner.close();
    }
}
