import java.util.Scanner;
import java.util.Locale;


public class Main {
  public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in).useLocale(Locale.US);
    System.out.println("Programa para calcular a Area e perimetro de um circulo");
    System.out.println("Digite o valor do raio: ");
    double Raio = leitor.nextDouble();
    System.out.println("Um circulo com raio de " + Raio + "tem uma area de" + (3.14*(Raio*Raio)) + "e um perimetro de" + (2*3.14*Raio));






    leitor.close();
    
  }

  
}