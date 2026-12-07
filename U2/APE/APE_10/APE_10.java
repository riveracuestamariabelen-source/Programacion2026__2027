
import java.util.Scanner;

public class APE_10 {
    public void main() {
        int cantidad_clientes, tipoProducto, cant_prod, aux=1;
        float valor_a_pagar=0.0f, total_individual = 0.0f, total_general = 0.0f;
        String[] clientes = new String[100];
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la cantidad de clientes: ");
        cantidad_clientes = sc.nextInt();
        for(int i = 1; i <= cantidad_clientes; i++) {
            System.out.println("Ingrese el nombre del cliente: "+i);
            clientes[i] = sc.next();
            aux = 1;
            total_individual = 0.0f;
            while(aux==1){
            System.out.println("Ingrese el tipo de producto \n 1=cafe \n 2=sandwich \n 3=jugo natural: ");
            tipoProducto = sc.nextInt();
            System.out.println("Ingrese la cantidad del producto: ");
            cant_prod = sc.nextInt();
            while(tipoProducto < 1 || tipoProducto > 3) {
                    System.out.println("Tipo de producto no valido, ingrese otra vez el tipo de producto \n 1=cafe \n 2=sandwich \n 3=jugo natural: ");
                    tipoProducto = sc.nextInt();
                }
            switch(tipoProducto) {
                case 1:
                    valor_a_pagar = cant_prod * 1.50f;
                    break;
                case 2:
                    valor_a_pagar = cant_prod * 2.50f;
                    break;
                case 3:
                    valor_a_pagar = cant_prod * 2.00f;
                    break;

            }
            total_individual += valor_a_pagar;
            System.out.println("Desea ingresar otro producto para el cliente " + clientes[i] + "? (1=si, 0=no): ");
            aux = sc.nextInt();
            }
            System.out.println("Cliente: " + clientes[i] + ", Valor a pagar: " + total_individual);            
            total_general += total_individual;
        }
        System.out.println("El total general recaudado de todos los clientes es: " + total_general);
    }
}
