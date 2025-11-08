package AtividadeAvaliativa;

import java.util.Random;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);

        String[] nomesPublicas = {
            "UFRGS", "USP",  "UFRJ", "UFSC", "UFMG",  "UFPR"   
        };

        String[] estados = {
            "RS", "SP", "RJ", "SC", "MG", "PR"
        };

        String[] nomesParticulares = {
            "PUCRS", "Mackenzie", "Estácio", "Unisul","UNI-BH", "Positivo"     
        };

        double[] mensalidades = {
            1500.00, 1350.00, 1100.00, 1000.00, 1250.00, 1200.00
        };

        int tamanho = rand.nextInt(20) + 1;
        Universidade[] universidades = new Universidade[tamanho];

        for (int i = 0; i < tamanho; i++) {
            if (rand.nextBoolean()) {
                int idx = rand.nextInt(nomesPublicas.length);
                universidades[i] = new Publica(nomesPublicas[idx], 20, estados[idx]);
            } else {
                int idx = rand.nextInt(nomesParticulares.length);
                universidades[i] = new Particular(nomesParticulares[idx], 20, mensalidades[idx]);
            }
        }

      
        for (Universidade uni : universidades) {
            for (int i = 0; i < 20; i++) {
                boolean sucesso = uni.insereSala(new SalaDeAula("Sala" + (i + 1), rand.nextInt(81) + 20, false));
                System.out.println("Inserção da Sala" + (i + 1) + " na " + uni.getNome() + ": " + (sucesso ? "Sucesso" : "Falha"));
            }
        }

   
        System.out.print("\nDigite o nome da universidade para reserva de sala (ex: UFRGS): ");
        String nomeBusca = scanner.nextLine();
        boolean encontrou = false;

        for (Universidade uni : universidades) {
            if (uni.getNome().equalsIgnoreCase(nomeBusca)) {
                encontrou = true;
                SalaDeAula salaReservada = uni.reservaSala(50);
                if (salaReservada != null) {
                    System.out.println("Sala reservada com sucesso: " + salaReservada);
                } else {
                    System.out.println("Não há salas disponíveis para 50 alunos.");
                }
                break;
            }
        }
        
        if (!encontrou) {
            System.out.println("Universidade não encontrada.");
        }

       
        System.out.println("\nUniversidades públicas:");
        for (Universidade uni : universidades) {
            if (uni instanceof Publica) {
                Publica pub = (Publica) uni;
                System.out.println(pub.getNome() + ": ESTADO " + pub.getEstado());
            }
        }

      
        System.out.println("\nMensalidades das universidades privadas:");
        for (Universidade uni : universidades) {
            if (uni instanceof Particular) {
                Particular priv = (Particular) uni;
                System.out.printf("%s: R$%.2f\n", priv.getNome(), priv.getMensalidade());
            }
        }

        scanner.close();
    }
}
