package br.com.unipe;

public class Main {

    public static void main(String[] args) {

        Grafo grafo = new Grafo(false, true);

        // Pessoas
        grafo.adicionaVertices(
                "Ana",
                "Bruno",
                "Carlos",
                "Daniela",
                "Eduardo",
                "Fernanda",
                "Gabriel",
                "Hugo",
                "Igor",
                "Juliana"
        );

        // Rede principal
        grafo.addAresta("Ana", "Bruno", 1);
        grafo.addAresta("Ana", "Carlos", 2);
        grafo.addAresta("Ana", "Daniela", 8);

        grafo.addAresta("Bruno", "Eduardo", 1);

        grafo.addAresta("Carlos", "Eduardo", 1);

        grafo.addAresta("Daniela", "Fernanda", 5);

        grafo.addAresta("Eduardo", "Fernanda", 1);

        // Grupo isolado 1
        grafo.addAresta("Gabriel", "Hugo", 1);

        // Grupo isolado 2
        grafo.addAresta("Igor", "Juliana", 1);

        LinkedInAnalyzer analyzer = new LinkedInAnalyzer(grafo);

        System.out.println("========== SUGESTÕES ==========");
        System.out.println(analyzer.sugerirConexoes("Ana"));

        System.out.println();

        System.out.println("========== GRAU DE SEPARAÇÃO ==========");
        System.out.println(
                analyzer.grauSeparacao(
                        "Ana",
                        "Fernanda"));

        System.out.println();

        System.out.println("========== ROTA DE MAIOR AFINIDADE ==========");

        ResultadoCaminho resultado =
                analyzer.rotaMaiorAfinidade(
                        "Ana",
                        "Fernanda");

        System.out.println("Caminho: "
                + resultado.getCaminho());

        System.out.println("Custo: "
                + resultado.getCusto());

        System.out.println();

        System.out.println("========== COMPONENTES CONEXOS ==========");

        for (var grupo : analyzer.mapearSubRedes()) {
            System.out.println(grupo);
        }

    }
}