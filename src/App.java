import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Qual a escala da temperatura informada? (C = Celsius, F = Fahrenheit, K = Kelvin)");
        String escala = leitor.nextLine().toLowerCase();

        switch (escala) {
            case "c":
                System.out.print("Informe quantos graus está fazendo nesse momento: ");
                double temperatura = leitor.nextDouble();
                System.out.print("Digite F para converter para Fahrenheit ou digite K para converter para Kelvin: ");
                String escolha = leitor.nextLine().toLowerCase();
                if(escolha == "f"){
                    double novaTemperatura = fahrenheitConversor(temperatura, escolha);
                } else if (escolha == "k") {
                    double novaTemperatura = kelvinConversor(temperatura, escolha);
                } else {
                    System.out.println("Escolha não disponível, encerrando o programa...");
                    System.exit(0);
                }
                break;
            case "f":
                
                break;
            case "k":
                
                break;
        
            default:
                break;
        }


        leitor.close();

    }

    public static double fahrenheitConversor (double g, String e){
        double resultadofinal = 0;
        
        if(e == "c"){
            g = g * 9;
            g = g / 5;
            resultadofinal = g + 32;
        } else if(e == "k") {
            g = g - 273.15;
            g = g * 9;
            g = g / 5;
            resultadofinal = g + 32;
        }
        
        return resultadofinal;
        
    }

    public static double kelvinConversor (double g, String e){
        return g + 273.15;
    }

    public static double celsiusConversor(double g, String e){
        g = g - 32;
        g = g * 5;
        return g / 9;
    }

}
