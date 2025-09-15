public class PilhaDePratos {
    private String[] pratos;
    private int topo;
    private int capacidade;

    public PilhaDePratos(int capacidade){
        this.capacidade = capacidade;
        this.pratos = new String[capacidade];
        this.topo = -1;
    }

    public boolean estaVazia(){
        return topo == -1;
    }

    public boolean estaCheia(){
        return topo == capacidade - 1;
    }

    public void push(String prato){
        if (estaCheia()) {
            System.out.println("Erro: A pilha de pratos está cheia! Não é possivel adicionar mais pratos.");
        } else {
            topo++;
            pratos[topo] = prato;
            System.out.println("Prato '" + prato + "'adicionado ao topo da pilha.");
        }
    }

    public String pop(){
        if (estaVazia()) {
            System.out.println("Erro: A pilha de pratos está! Não é possível remover pratos.");
            return null;
        } else {
            String pratoRemovido = pratos[topo];
            pratos[topo] = null;
            topo--;
            return pratoRemovido;
        }
    }

    public String peek(){
        if (estaVazia()) {
            System.out.println("A pilha de pratos está vazia. Não há prato no topo.");
            return null;
        } else {
            return pratos[topo];
        }
    }
}
