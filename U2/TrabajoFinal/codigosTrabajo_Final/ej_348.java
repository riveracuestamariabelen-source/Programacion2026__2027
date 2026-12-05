import java.util.Scanner;

public class ej_348 {
    public static void main(String[] args) {
        int cant_productos=0, contador=0, num_registros=0, valor_mas_bajo=500, valor_mas_alto=0, superior_500=0, inferior_500=0,
        registros_rechazados=0, registros_aceptados=0, valor_mayor_individual=0, valor_menor_individual=500,
        stock=0, total_stock=0;
        float promedio=0.0f;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de productos a procesar: ");
        cant_productos = scanner.nextInt();
        while(contador<cant_productos){
            valor_mayor_individual=0;
            valor_menor_individual=500;
            contador++;
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese el registro "+ i +" del producto numero "+ contador);
                stock = scanner.nextInt();
                while (stock<0 || stock>1000){
                    System.out.println("Valor rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    stock = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_stock+=stock;
                    if (stock>valor_mayor_individual){
                        valor_mayor_individual=stock;
                    }
                    if (stock<valor_menor_individual){
                        valor_menor_individual=stock;
                    }
                    if (stock>valor_mas_alto){
                        valor_mas_alto=stock;
                    }
                    if (stock<valor_mas_bajo){
                        valor_mas_bajo=stock;
                    }
                    if(stock<500){
                        inferior_500++;
                    }else{
                        superior_500++;
                    } 
            }
                System.out.println("El registro mayor del producto " + contador + " es: " + valor_mayor_individual);
                System.out.println("El registro menor del producto " + contador + " es: " + valor_menor_individual);
        }
        num_registros= num_registros+registros_aceptados+registros_rechazados;
        promedio = (float) total_stock / (float) registros_aceptados;
        System.out.println("El numero de registros totales es: " + num_registros);
        System.out.println("El numero de registros aceptados es: " + registros_aceptados);
        System.out.println("El numero de registros rechazados es: " + registros_rechazados);
        System.out.println("El promedio de los registros es: " + promedio);
        System.out.println("El valor mayor entre todos los registros es: " + valor_mas_alto);
        System.out.println("El valor menor entre todos los registros es: " + valor_mas_bajo);
        System.out.println("CLASIFICACION" );
        System.out.println("El numero de registros mayores a 500 es: " + superior_500);
        System.out.println("El numero de registros menores a 500 es: " + inferior_500);
        scanner.close();
    }
}
