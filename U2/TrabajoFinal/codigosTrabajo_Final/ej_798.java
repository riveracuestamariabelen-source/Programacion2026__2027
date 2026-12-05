import java.util.Scanner;

public class ej_798 {
    public static void main(String[] args) {
        int num_grupos=0, contador=0, num_registros=0, menor_cantidad_productos=1000, mayor_cantidad_productos=0, mas_de_800=0, menos_de_300=0, productos_intermedios=0,
        registros_rechazados=0, registros_aceptados=0, mas_productos_individual=0, menos_productos_individual=1000,
        productos=0, total_productos=0;
        float promedio=0.0f;
        int aux=1, aux_1=1;
        Scanner scanner = new Scanner(System.in);
        while (aux_1==1) {
            num_grupos=0; contador=0; num_registros=0; menor_cantidad_productos=1000; mayor_cantidad_productos=0; mas_de_800=0; menos_de_300=0; productos_intermedios=0;
            registros_rechazados=0; registros_aceptados=0; mas_productos_individual=0; menos_productos_individual=1000;
            productos=0; total_productos=0; promedio=0.0f;
            System.out.print("Ingrese la cantidad de grupos a procesar: ");
            num_grupos = scanner.nextInt();
        while(contador<num_grupos){
            menos_productos_individual=1000;
            mas_productos_individual=0;
            aux=1;
            contador++;
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese el registro "+ i +" del grupo "+ contador);
                productos = scanner.nextInt();
                while (productos<0 || productos>1000){
                    System.out.println("Valor rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    productos = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_productos+=productos;
                    if (productos>mas_productos_individual){
                        mas_productos_individual=productos;
                    }
                    if (productos<menos_productos_individual){
                        menos_productos_individual=productos;
                    }
                    if (productos>mayor_cantidad_productos){
                        mayor_cantidad_productos=productos;
                    }
                    if (productos<menor_cantidad_productos){
                        menor_cantidad_productos=productos;
                    }
                    if(productos<300){
                        menos_de_300++;
                    }else if (productos>800){
                        mas_de_800++;
                    }else{
                        productos_intermedios++;
                    }
            }
                System.out.println("La mayor cantidad de productos registrados del grupo " + contador + " es: " + mas_productos_individual);
                System.out.println("La menor cantidad de productos registrados del grupo " + contador + " es: " + menos_productos_individual);
        }
        num_registros= registros_aceptados+registros_rechazados;
        promedio = (float) total_productos / (float) registros_aceptados;
        while (aux==1) { 
            System.out.println("El numero de registros totales es: " + num_registros);
            System.out.println("El numero de registros aceptados es: " + registros_aceptados);
            System.out.println("El numero de registros rechazados es: " + registros_rechazados);
            System.out.println("El promedio de los productos es: " + promedio);
            System.out.println("La mayor cantidad de productos entre todos los grupos es: " + mayor_cantidad_productos);
            System.out.println("La menor cantidad de productos entre todos los grupos es: " + menor_cantidad_productos);
            System.out.println("CLASIFICACION STOCK" );
            System.out.println("El numero de registros con mas de 800 productos es: " + mas_de_800);
            System.out.println("El numero de registros entre 300 y 800 productos es: " + productos_intermedios);
            System.out.println("El numero de registros menores a 300 productos es: " + menos_de_300);
            System.out.println("Desea volver a imprimir los resultados? presione 1 para SI, si desea salir cualquier otro numero");
            aux = scanner.nextInt();
        }
            System.out.println("Desea ejecutar el programa de nuevo? presione 1 para SI, si desea salir cualquier otro numero");
            aux_1 = scanner.nextInt();
        }
        scanner.close();
    }
}
