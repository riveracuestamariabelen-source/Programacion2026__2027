import java.util.Scanner;

public class coordenadas {
    public static void main(String[] args) {
        String coordenadas = "", valor_x = "", anguloString, aux="";
        int inicio_y, fin_y;
        boolean salir = false;
        Scanner sc = new Scanner(System.in);
        float x=0.0f, y=0.0f, distancia=0.0f, rumbo=0.0f;
        while (!salir) {
            aux="";
            valor_x="";
            System.out.println("Ingrese las coordenadas rectagulares en el formato (x;y)");
            coordenadas = sc.nextLine();

            int largo = coordenadas.length();
            for (int i=1; i<largo; i++) {
                char digito = coordenadas.charAt(i);
                if(digito == ';'){
                    break;
                }
                if(Character.isLetter(digito)==false){
                    valor_x = valor_x + coordenadas.charAt(i);
                }
            }
            x = Float.parseFloat(valor_x.trim());
            inicio_y = coordenadas.indexOf(";")+1;
            fin_y = coordenadas.length() -1;
            y = Float.parseFloat(coordenadas.substring(inicio_y, fin_y).trim());
            distancia = (float) Math.sqrt(x*x + y*y);
            rumbo = (float) Math.toDegrees(Math.atan(Math.abs(x)/Math.abs(y)));
            if (x>0 && y>0) {
                anguloString = "N "+String.valueOf(rumbo)+ "º E";
            } else if (x>0 && y<0) {
                anguloString = "S "+String.valueOf(rumbo)+ "º E";
            } else if (x<0 && y<0) {
                anguloString = "S "+String.valueOf(rumbo)+ "º O";
            } else {
                anguloString = "N "+String.valueOf(rumbo)+ "º O";    
            }
            System.out.println("Las coordenadas rectangulares son: (" + x + ";" + y + ")");
            System.out.println("Las coordenadas polares son: (" + distancia + ";" + anguloString + ")");
            System.out.println("Desea salir del programa? Escriba salir");
            aux= (sc.nextLine()).toLowerCase();
            aux= aux.trim();
            if (aux.equals("salir")) {
                salir = true;
            }
        }
        sc.close();
    }
}
