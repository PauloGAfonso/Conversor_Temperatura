import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leitor = new Scanner(System.in);

        double novaTemperatura = 0;
        double temperatura = 0;
        String escolha;

        System.out.print("Qual a escala da temperatura informada? (C = Celsius, F = Fahrenheit, K = Kelvin)");
        String escala = leitor.nextLine().toLowerCase();

        switch (escala) {

            //convertendo celsiu para fahrenheit ou para kelvin
            case "c":
                System.out.print("Informe quantos graus está fazendo nesse momento: ");
                temperatura = leitor.nextDouble();
                leitor.nextLine();
                System.out.print("Digite F para converter para Fahrenheit ou digite K para converter para Kelvin: ");
                escolha = leitor.nextLine().toLowerCase();
                if(escolha.equals("f")){
                    novaTemperatura = fahrenheitConversor(temperatura, escala);
                    break;
                } else if (escolha.equals("k")) {
                    novaTemperatura = kelvinConversor(temperatura, escala);
                    break;
                } else {
                    System.out.println("Escolha não disponível, encerrando o programa...");
                    System.exit(0);
                }
                break;
            
            //convertendo fahrenheit para celsius ou para kelvin
            case "f":
                System.out.print("Informe quantos graus fahrenheit está fazendo nesse momento: ");
                temperatura = leitor.nextDouble();
                System.out.print("Digite C para converter para Celsius ou digite K para converter para Kelvin: ");
                escolha = leitor.nextLine().toLowerCase();
                if(escolha.equals("c")){
                    novaTemperatura = celsiusConversor(temperatura, escala);
                } else if (escolha.equals("k")) {
                    novaTemperatura = kelvinConversor(temperatura, escala);
                } else {
                    System.out.println("Escolha não disponível, encerrando o programa...");
                    System.exit(0);
                }
                break;
            
            //convertendo kelvin para fahrenheit ou para kelvin
            case "k":
                System.out.println("Informe quanto kelvin está fazendo nesse momento: ");
                temperatura = leitor.nextDouble();
                System.out.print("Digite C para converter para Celsius ou digite F para converter para fahrenheit: ");
                escolha = leitor.nextLine().toLowerCase();
                if(escolha.equals("c")){
                    novaTemperatura = celsiusConversor(temperatura, escala);
                } else if (escolha.equals("f")){
                    novaTemperatura = fahrenheitConversor(temperatura, escala);
                } else {
                    System.out.println("Escolha não disponível, encerrando o programa...");
                    System.exit(0);
                }
                break;
        
            default:
                System.out.println("Escolha indisponível...");
                System.out.println("Encerrando...");
                break;
        }

        System.out.println("Escala escolhida: " + escala);
        System.out.println("Temperatura antes da conversão: " + temperatura);
        System.out.println("Temperatura após a conversão: " + novaTemperatura);

        leitor.close();

    }

    //Convertendo celsius ou kelvin para fahrenheit
    public static double fahrenheitConversor (double g, String e){
        double resultadofinal = 0;
        
        //Convertendo Celsius para fahrenheit
        if(e.equals("c")){
            g = g * 9;
            g = g / 5;
            resultadofinal = g + 32;
        
        //Convertendo Kelvin para fahrenheit
        } else if(e.equals("k")) {
            g = g - 273.15;
            g = g * 9;
            g = g / 5;
            resultadofinal = g + 32;
        }
        
        return resultadofinal;
        
    }

    //Convertendo fahrenheit ou celsius para kelvin
    public static double kelvinConversor (double g, String e){
        double resultadofinal = 0;

        //convertendo celsius para Kelvin
        if(e.equals("c")){
            resultadofinal = g + 273.15;

        //convertendo fahrenheit para kelvin
        } else if(e.equals("k")) {
            g = g - 32;
            g = g *5;
            g = g / 9;
            resultadofinal = g + 273.15;
        }
        
        return resultadofinal;
        
    }

    //Convertendo fahrenheit e kelvin para Celsius
    public static double celsiusConversor(double g, String e){
        double resultadofinal = 0;
        
        if(e.equals("f")){
            g = g - 32;
            g = g * 5;
            resultadofinal = g / 9;
        }else if(e.equals("k")){
            resultadofinal = g - 273.15;
        }

        return resultadofinal;
    }
}