public class CantinaMain {
    public static void main(String[] args) {
        System.out.println("Controle de pratos na cantina.");
        System.out.println("------------------------------");

        PilhaDePratos pilha = new PilhaDePratos(5);

        System.out.println("\nAdicionando 5 pratos à pilha:");
        pilha.push("(Vermelho)");
        pilha.push("(Azul)");
        pilha.push("(Verde)");
        pilha.push("(Amarelo)");
        pilha.push("(Branco)");

        System.out.println("\n-------------------------------------------");

        System.out.println("\nRemovendo 2 pratos para uso:");
        String pratoRetirado1 = pilha.pop();
        if (pratoRetirado1 != null) {
            System.out.println("-> Aluno retirou: '" + pratoRetirado1 + "'");
        }

        String pratoRetirado2 = pilha.pop();
        if (pratoRetirado2 != null) {
            System.out.println("-> Aluno retirou: '" + pratoRetirado2 + "'");
        }

        System.out.println("\n---------------------------------------------");

        System.out.println("\nVerificando o próximo prato disponível:");
        String proximoPrato = pilha.peek();
        if (proximoPrato != null) {
            System.out.println("-> O próximo prato no topo é: '" + proximoPrato + "'");
        }

        System.out.println("\n---------------------------------------------");

        System.out.println("\nEstado final da pilha:");
        while (!pilha.estaVazia()) {
            System.out.println("-> Removendo prato restante: '" + pilha.pop() + "'");
        }

        System.out.println("\n--- Desafio Extra ---");
        System.out.println("\nTentando remover um prato de uma pilha vazia:");
        pilha.pop();

        System.out.println("\nVoltando e encher a pilha para testar a capacidade máxima:");
        pilha.push("Prato A");
        pilha.push("Prato B");
        pilha.push("Prato C");
        pilha.push("Prato D");
        pilha.push("Prato E");

        System.out.println("\nTentando adicionar um 6° prato em uma piha de 5:");
        pilha.push("Prato F (extra)");

        System.out.println("\n---------------------------------------------");
    }
}
