import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CadastroVeiculos {
    static Scanner scan = new Scanner(System.in);
    static List<Veiculo> veiculos = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("==== Bem-vindo ao Cadastro de Veículos ====");
        String menu = """
                Escolha uma das opções abaixo:
                1 - Cadastro de Veículo
                2 - Listar Veículos
                3 - Excluir Veículo
                4 - Pesquisar Veículo
                0 - Sair
                """;

        int opcao;
        do {
            System.out.println(menu);
            opcao = Input.scanInt("Escolha uma opção: ", scan);

            switch (opcao) {
                case 1 -> cadastraVeiculo();
                case 2 -> listaVeiculos();
                case 3 -> removeVeiculo();
                case 4 -> pesquisarVeiculo();
                case 0 -> System.out.println("Volte Sempre!!!");
                default -> System.out.println("Opção Inválida!!!");
            }
            pausa();
        } while (opcao != 0);
    }

    static void cadastraVeiculo() {
        System.out.println("==== Cadastrando novo veículo ====");
        String marca = Input.scanString("Marca: ", scan);
        String modelo = Input.scanString("Modelo: ", scan);
        int ano = Input.scanInt("Ano: ", scan);
        String placa = Input.scanString("Placa: ", scan);

        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                System.out.println("⚠ Já existe um veículo com essa placa!");
                return;
            }
        }

        Veiculo v = new Veiculo(marca, modelo, ano, placa);
        veiculos.add(v);
        System.out.println("✅ Veículo cadastrado com sucesso!");
    }

    static void listaVeiculos() {
        System.out.println("==== Veículos cadastrados ====");
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
            return;
        }
        int i = 1;
        for (Veiculo v : veiculos) {
            System.out.println("[" + i++ + "] " + v);
        }
    }

    static void removeVeiculo() {
        String placa = Input.scanString("Digite a placa do veículo a remover: ", scan);

        Veiculo encontrado = null;
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                encontrado = v;
                break;
            }
        }

        if (encontrado != null) {
            veiculos.remove(encontrado);
            System.out.println("❌ Veículo removido: " + encontrado);
        } else {
            System.out.println("⚠ Veículo com placa " + placa + " não encontrado.");
        }
    }

    
    static void pesquisarVeiculo() {
        System.out.println("""
                Como deseja pesquisar?
                1 - Por Placa (exata)
                2 - Por Modelo (contém)
                """);

        int tipo = Input.scanInt("Escolha uma opção: ", scan);

        if (tipo == 1) {
            String placa = Input.scanString("Digite a placa: ", scan);
            boolean encontrado = false;
            for (Veiculo v : veiculos) {
                if (v.getPlaca().equalsIgnoreCase(placa)) {
                    System.out.println("✅ Veículo encontrado: " + v);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                System.out.println("⚠ Nenhum veículo encontrado com a placa " + placa);
            }

        } else if (tipo == 2) {
            String modelo = Input.scanString("Digite o modelo: ", scan);
            boolean encontrado = false;
            for (Veiculo v : veiculos) {
                if (v.getModelo().toLowerCase().contains(modelo.toLowerCase())) {
                    System.out.println("✅ " + v);
                    encontrado = true;
                }
            }
            if (!encontrado) {
                System.out.println("⚠ Nenhum veículo encontrado com modelo contendo \"" + modelo + "\"");
            }

        } else {
            System.out.println("⚠ Opção inválida!");
        }
    }

    
    static void pausa() {
        System.out.println("Pressione Enter para continuar...");
        scan.nextLine();
    }
}