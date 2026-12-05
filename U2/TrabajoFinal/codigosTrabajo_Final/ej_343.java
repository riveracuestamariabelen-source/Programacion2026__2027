import java.util.Scanner;

public class ej_343 {
    public static void main(String[] args) {
        float IVA=0.15f;
        int  num_facturas=0, contador=0, num_importes=0, importes_bajos=0, importes_altos=0, 
        registros_rechazados=0, registros_aceptados=0;
        float promedio=0.0f, importe_mayor=0, importe_menor=10000,importe_bruto=0, importe_neto=0, 
        suma_valores_importes=0, importe_mayor_individual=0, importe_menor_individual=10000;
        Scanner scanner = new Scanner(System.in);
        System.out.println("BIENVENIDO AL SISTEMA DE REGISTROS DE FACTURAS");
        System.out.print("Ingrese la cantidad de facturas a registrar: ");
        num_facturas = scanner.nextInt();
        while(contador<num_facturas){
            contador++;
            
            for (int i = 1; i < 9; i++) {
                System.out.println("Ingrese el registro "+ i +" de la factura "+ contador);
                importe_bruto = scanner.nextFloat();
                while (importe_bruto<0 || importe_bruto>10000){
                    System.out.println("Registro rechazado, el valor ingresado no es valido, ingrese otra vez el valor:");
                    importe_bruto = scanner.nextFloat();
                    registros_rechazados++;
                }
                    registros_aceptados++;
                    suma_valores_importes+=importe_bruto;
                    importe_neto = (importe_bruto + (importe_bruto * IVA));
                    System.out.println("El importe bruto es: " + importe_bruto);
                    System.out.println("El importe neto es: " + importe_neto);
                    
                    if (importe_bruto>importe_mayor_individual){
                        importe_mayor_individual=importe_bruto;
                    }
                    if (importe_bruto<importe_menor_individual){
                        importe_menor_individual=importe_bruto;
                    }
                    if (importe_bruto>importe_mayor){
                        importe_mayor=importe_bruto;
                    }
                    if (importe_bruto<importe_menor){
                        importe_menor=importe_bruto;
                    }
                    if(importe_bruto<5000){
                        importes_bajos++;
                    }else{
                        importes_altos++;
                    }
                 
            }
                System.out.println("El importe mayor de la factura " + contador + " es: " + importe_mayor_individual);
                System.out.println("El importe menor de la factura " + contador + " es: " + importe_menor_individual);
        }
        num_importes= num_importes+registros_aceptados+registros_rechazados;
        promedio = (float) suma_valores_importes / (float) registros_aceptados;
        System.out.println("El numero de registros totales es: " + num_importes);
        System.out.println("El numero de registros aceptados es: " + registros_aceptados);
        System.out.println("El numero de registros rechazados es: " + registros_rechazados);
        System.out.println("El promedio de todos los registros es: " + promedio);
        System.out.println("El importe mayor es: " + importe_mayor);
        System.out.println("El importe menor es: " + importe_menor);
        System.out.println("CLASIFICACION DE REGISTROS:" );
        System.out.println("El numero de registros inferiores a 5000 es: " + importes_bajos);
        System.out.println("El numero de registros superiores a 5000 es: " + importes_altos);
        scanner.close();
    }
}
