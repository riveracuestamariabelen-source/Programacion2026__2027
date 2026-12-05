import java.util.Scanner;

public class eje_347 {
    public static void main(String[] args) {
        int num_vendedores=0, contador=0, num_registros=0, valor_mas_bajo=0, valor_mas_alto=0, superior_3000=0, inferior_3000=5000,
        registros_rechazados=0, registros_aceptados=0, valor_mayor_individual=0, valor_menor_individual=5000,
        registro=0, total_procesado=0;
        float promedio=0.0f;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de vendedores a procesar: ");
        num_vendedores = scanner.nextInt();
        while(contador<num_vendedores){
            valor_mayor_individual=0;
            valor_menor_individual=5000;
            contador++;
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese el registro "+ i +" del vendedor numero "+ contador);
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
        num_registros= num_registros+registros_aceptados+registros_rechazados;
        promedio = (float) total_procesado / (float) registros_aceptados;
        System.out.println("El numero de registros totales es: " + num_registros);
        System.out.println("El numero de registros aceptados es: " + registros_aceptados);
        System.out.println("El numero de registros rechazados es: " + registros_rechazados);
        System.out.println("El promedio de los registros es: " + promedio);
        System.out.println("El valor mayor es: " + valor_mas_alto);
        System.out.println("El valor menor es: " + valor_mas_bajo);
        System.out.println("CLASIFICACION DE REGISTROS:" );
        System.out.println("El numero de registros mayores a 3000 es: " + superior_3000);
        System.out.println("El numero de registros menores a 3000 es: " + inferior_3000);
        scanner.close();
    }
}
