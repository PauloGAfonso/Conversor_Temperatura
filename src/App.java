import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Qual a escala da temperatura informada? (C = Celsius, F = Fahrenheit, K = Kelvin)");
        String escala = leitor.nextLine().toLowerCase();

        switch (leitor) {
            case "C":
                
                break;
            case "F":
                
                break;
            case "K":
                
                break;
        
            default:
                break;
        }


        leitor.close();

    }

    public static double fahrenheitConversor (double celsius){
        celsius = celsius * 9;
        celsius = celsius / 5;
        return celsius + 32;
        
    }

    public static double kelvinConversor (double celsius){
        return celsius + 273.15;
    }

    public static double celsiusConversor(){
        
    }

}
