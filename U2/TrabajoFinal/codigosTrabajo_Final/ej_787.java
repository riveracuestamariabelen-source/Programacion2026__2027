import java.util.Scanner;

public class ej_787 {
    public static void main(String[] args) {
        int num_prestamos=0, contador=0, num_registros=0, registro_mas_bajo=30, registro_mas_alto=0, registro_mayor_15=0, registro_menor_15=0,
        registros_rechazados=0, registros_aceptados=0, registro_mayor_individual=0, registro_menor_individual=30,
        libros_prestados=0, total_libros_prestados=0;
        float promedio=0.0f;
        int aux=1, aux_1=1;
        Scanner scanner = new Scanner(System.in);
        while (aux_1==1) {
            num_prestamos=0; contador=0; num_registros=0; registro_mas_bajo=30; registro_mas_alto=0; registro_mayor_15=0; registro_menor_15=0;
            registros_rechazados=0; registros_aceptados=0; registro_mayor_individual=0; registro_menor_individual=30;
            libros_prestados=0; total_libros_prestados=0; promedio=0.0f;
            System.out.print("Ingrese la cantidad de prestamos bibliotecarios a procesar: ");
            num_prestamos = scanner.nextInt();
        while(contador<num_prestamos){
            registro_mayor_individual=0;
            registro_menor_individual=30;
            aux=1;
            contador++;
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese el registro "+ i +" del prestamo "+ contador);
                libros_prestados = scanner.nextInt();
                while (libros_prestados<0 || libros_prestados>30){
                    System.out.println("Valor rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    libros_prestados = scanner.nextInt();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    total_libros_prestados+=libros_prestados;
                    if (libros_prestados>registro_mayor_individual){
                        registro_mayor_individual=libros_prestados;
                    }
                    if (libros_prestados<registro_menor_individual){
                        registro_menor_individual=libros_prestados;
                    }
                    if (libros_prestados>registro_mas_alto){
                        registro_mas_alto=libros_prestados;
                    }
                    if (libros_prestados<registro_mas_bajo){
                        registro_mas_bajo=libros_prestados;
                    }
                    if(libros_prestados<15){
                        registro_menor_15++;
                    }else{
                        registro_mayor_15++;
                    } 
            }
                System.out.println("El registro mayor del prestamo " + contador + " es: " + registro_mayor_individual);
                System.out.println("El registro menor del prestamo " + contador + " es: " + registro_menor_individual);
        }
        num_registros= num_registros+registros_aceptados+registros_rechazados;
        promedio = (float) total_libros_prestados / (float) registros_aceptados;
        while (aux==1) { 
            System.out.println("El numero de registros totales es: " + num_registros);
            System.out.println("El numero de registros aceptados es: " + registros_aceptados);
            System.out.println("El numero de registros rechazados es: " + registros_rechazados);
            System.out.println("El promedio de los registros es: " + promedio);
            System.out.println("La mayor cantidad de libros prestados entre todos los registros es: " + registro_mas_alto);
            System.out.println("La menor cantidad de libros prestados entre todos los registros es: " + registro_mas_bajo);
            System.out.println("CLASIFICACION" );
            System.out.println("El numero de registros que tienen mas de 15 libros es: " + registro_mayor_15);
            System.out.println("El numero de registros que tienen menos de 15 libros es: " + registro_menor_15);
            System.out.println("Desea volver a imprimir los resultados? presione 1 para SI, si desea salir cualquier otro numero");
            aux = scanner.nextInt();
        }
            System.out.println("Desea ejecutar el programa de nuevo? presione 1 para SI, si desea salir cualquier otro numero");
            aux_1 = scanner.nextInt();
        }
        scanner.close();
    }
}
