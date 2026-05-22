// Arquivo: Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Inicia obrigatoriamente com a assinatura base
        Assinatura minhaAssinatura = new AssinaturaBase();
        
        // Variáveis de controle para garantir que pacotes não sejam repetidos
        boolean temPacote1 = false;
        boolean temPacote2 = false;
        boolean temPacote3 = false;
        boolean temPacote4 = false;
        boolean temPacote5 = false;

        int opcao = -1;

        System.out.println("Bem-vindo! Assinatura Base adquirida por R$ 9,99.");

        do {
            System.out.println("\n--- Monte sua Assinatura ---");
            System.out.println("1 - Adicionar Pacote 1: Vários dispositivos (R$ 19,99)");
            System.out.println("2 - Adicionar Pacote 2: Frete Grátis (R$ 9,99)");
            System.out.println("3 - Adicionar Pacote 3: Caixa surpresa (R$ 29,99)");
            System.out.println("4 - Adicionar Pacote 4: Cartão Platinum (R$ 49,99)");
            System.out.println("5 - Adicionar Pacote 5: Cash Back (R$ 19,99)");
            System.out.println("0 - Finalizar Assinatura");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    if (!temPacote1) {
                        minhaAssinatura = new Pacote1MultiDispositivos(minhaAssinatura);
                        temPacote1 = true;
                        System.out.println("Pacote 1 adicionado!");
                    } else {
                        System.out.println("Você já possui o Pacote 1!");
                    }
                    break;
                case 2:
                    if (!temPacote2) {
                        minhaAssinatura = new Pacote2FreteGratis(minhaAssinatura);
                        temPacote2 = true;
                        System.out.println("Pacote 2 adicionado!");
                    } else {
                        System.out.println("Você já possui o Pacote 2!");
                    }
                    break;
                case 3:
                    if (!temPacote3) {
                        minhaAssinatura = new Pacote3CaixaSurpresa(minhaAssinatura);
                        temPacote3 = true;
                        System.out.println("Pacote 3 adicionado!");
                    } else {
                        System.out.println("Você já possui o Pacote 3!");
                    }
                    break;
                case 4:
                    if (!temPacote4) {
                        minhaAssinatura = new Pacote4CartaoPlatinum(minhaAssinatura);
                        temPacote4 = true;
                        System.out.println("Pacote 4 adicionado!");
                    } else {
                        System.out.println("Você já possui o Pacote 4!");
                    }
                    break;
                case 5:
                    if (!temPacote5) {
                        minhaAssinatura = new Pacote5CashBack(minhaAssinatura);
                        temPacote5 = true;
                        System.out.println("Pacote 5 adicionado!");
                    } else {
                        System.out.println("Você já possui o Pacote 5!");
                    }
                    break;
                case 0:
                    System.out.println("Finalizando compra...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        System.out.println("\n===========================================");
        System.out.println("RESUMO DA ASSINATURA:");
        System.out.println(minhaAssinatura.getDescricao());
        System.out.printf("Valor Total: R$ %.2f\n", minhaAssinatura.getPreco());
        System.out.println("===========================================");

        scanner.close();
    }
}