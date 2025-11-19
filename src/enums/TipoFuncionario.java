package enums;

public enum TipoFuncionario {
    GERENTE("Gerente", false, 0),
    COORDENADOR("Coordenador", true, 5),
    ANALISTA("Analista", true, 3),
    ASSISTENTE("Assistente", true, 3),
    ESTAGIARIO("Estagiário", false, 0);

    private final String descricao;
    private final boolean batePonto;
    private final int limiteHorasExtras;

    TipoFuncionario(String descricao, boolean batePonto, int limiteHorasExtras) {
        this.descricao = descricao;
        this.batePonto = batePonto;
        this.limiteHorasExtras = limiteHorasExtras;
    }

    public String getDescricao() { return descricao; }
    public boolean batePonto() { return batePonto; }
    public int getLimiteHorasExtras() { return limiteHorasExtras; }

    public static void exibirOpcoes() {
        System.out.println("\n=== TIPOS DE FUNCIONÁRIO ===");
        for (int i = 0; i < values().length; i++) {
            System.out.println((i + 1) + ". " + values()[i].getDescricao());
        }
    }

    public static TipoFuncionario obterPorIndice(int indice) {
        if (indice >= 1 && indice <= values().length) {
            return values()[indice - 1];
        }
        return null;
    }
}
