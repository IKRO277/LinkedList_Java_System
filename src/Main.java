import structures.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        Scanner sc = new Scanner(System.in);


        String menu =
            "\n=== MENU LISTA ===\n" +
            "1 - add (inserir)\n" +
            "2 - get (pegar por índice)\n" +
            "3 - remove (remover por índice)\n" +
            "4 - print (mostrar lista)\n" +
            "5 - size (tamanho)\n" +
            "0 - sair\n" +
            "Escolha: ";

        while (true) {
            System.out.print(menu);
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            int op;
            try {
                op = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida — digite um número.");
                continue;
            }

            switch (op) {
                case 1:
                    System.out.print("Valor a inserir: ");
                    String valor = sc.nextLine();
                    list.add(valor);
                    System.out.println("Inserido: " + valor);
                    break;

                case 2:
                    System.out.print("Índice: ");
                    try {
                        int idxGet = Integer.parseInt(sc.nextLine());
                        System.out.println("list.get(" + idxGet + ") = " + list.get(idxGet));
                    } catch (NumberFormatException ex) {
                        System.out.println("Índice inválido (não é número).");
                    } catch (IndexOutOfBoundsException ex) {
                        System.out.println("Índice fora dos limites: " + ex.getMessage());
                    } catch (Exception ex) {
                        System.out.println("Erro ao obter elemento: " + ex.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Índice a remover: ");
                    try {
                        int idxRem = Integer.parseInt(sc.nextLine());
                        list.remove(idxRem);
                        System.out.println("Remoção tentada no índice " + idxRem);
                    } catch (NumberFormatException ex) {
                        System.out.println("Índice inválido (não é número).");
                    } catch (IndexOutOfBoundsException ex) {
                        System.out.println("Índice fora dos limites: " + ex.getMessage());
                    } catch (Exception ex) {
                        System.out.println("Erro ao remover elemento: " + ex.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Lista: " + list);
                    break;

                case 5:
                    System.out.println("Tamanho: " + list.size());
                    break;

                case 0:
                    System.out.println("Saindo...");
                    sc.close();
                    return;

                default:
                    System.out.println("Opção desconhecida.");
            }
        }
    }
}
