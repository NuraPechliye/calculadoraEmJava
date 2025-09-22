package calculadora;
import java.util.Scanner;

public class Main {
	
		
		public static void main(String[] args) {
			
			Double valor1;
			Double valor2;
			String operacao;
			
			Scanner ler = new Scanner(System.in);
			
			System.out.println("Digite o primeiro valor: ");
			valor1 = ler.nextDouble();
			
			System.out.println("Digite a operação: \n(Divisão: 1) \n(Mutiplição: 2) \n(Soma: 3) \n(Subtração: 4)");
			operacao = ler.next();
			
			System.out.println("Digite o segundo valor: ");
			valor2 = ler.nextDouble();
			
			System.out.println("Resultado: " + realizarCalculo(valor1, valor2, operacao) );
			
			
		}
			
		
			
			public static Double realizarCalculo(Double valor1, Double valor2, String operacao) {
				
				Double resposta = 0.0;
				
				switch (operacao) {
				case "3":
				resposta = valor1 + valor2;
				break;
				case "4":
				resposta = valor1 - valor2;
				break;
				case "2":
				resposta = valor1 * valor2;
				break;
				case "1":
				resposta = valor1 / valor2;
				break;
				
				default: System.out.println("OPERAÇÃO FALHA! :(");
				}
				
				return resposta;
				
			
			
			
		}
		
}


