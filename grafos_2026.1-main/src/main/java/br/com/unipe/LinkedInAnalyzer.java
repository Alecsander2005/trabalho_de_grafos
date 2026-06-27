package br.com.unipe;

import java.util.*;

public class LinkedInAnalyzer {

    private Grafo grafo;

    public LinkedInAnalyzer(Grafo grafo) {
        this.grafo = grafo;
    }

    public Map<String,Integer>
    sugerirConexoes(String usuario) {

        Set<String> amigosDiretos =
                new HashSet<>();

        for(Aresta a : grafo.getArestas()) {

            if(a.getVerticeOrigem()
                    .getNome()
                    .equals(usuario)) {

                amigosDiretos.add(
                        a.getVerticeDestino()
                                .getNome());
            }
        }

        Map<String,Integer> sugestoes =
                new HashMap<>();

        for(String amigo : amigosDiretos) {

            for(Aresta a : grafo.getArestas()) {

                if(a.getVerticeOrigem()
                        .getNome()
                        .equals(amigo)) {

                    String candidato =
                            a.getVerticeDestino()
                                    .getNome();

                    if(!candidato.equals(usuario)
                            && !amigosDiretos.contains(candidato)) {

                        sugestoes.put(
                                candidato,
                                sugestoes.getOrDefault(
                                        candidato,0)+1);
                    }
                }
            }
        }

        return sugestoes;
    }

    public int grauSeparacao(
            String origem,
            String destino) {

        Queue<String> fila =
                new LinkedList<>();

        Map<String,Integer> distancia =
                new HashMap<>();

        fila.add(origem);

        distancia.put(origem,0);

        while(!fila.isEmpty()) {

            String atual = fila.poll();

            if(atual.equals(destino))
                return distancia.get(atual);

            for(Aresta a : grafo.getArestas()) {

                if(a.getVerticeOrigem()
                        .getNome()
                        .equals(atual)) {

                    String vizinho =
                            a.getVerticeDestino()
                                    .getNome();

                    if(!distancia.containsKey(vizinho)) {

                        distancia.put(
                                vizinho,
                                distancia.get(atual)+1);

                        fila.add(vizinho);
                    }
                }
            }
        }

        return -1;
    }

    public ResultadoCaminho
    rotaMaiorAfinidade(
            String origem,
            String destino) {

        return grafo.dijkstra(
                origem,
                destino);
    }
    public List<List<String>>
    mapearSubRedes() {

        List<List<String>> grupos =
                new ArrayList<>();

        Set<String> visitados =
                new HashSet<>();

        for(Vertice v :
                grafo.getVertices()) {

            if(!visitados.contains(v.getNome())) {

                List<String> grupo =
                        new ArrayList<>();

                Queue<String> fila =
                        new LinkedList<>();

                fila.add(v.getNome());

                visitados.add(v.getNome());

                while(!fila.isEmpty()) {

                    String atual =
                            fila.poll();

                    grupo.add(atual);

                    for(Aresta a :
                            grafo.getArestas()) {

                        if(a.getVerticeOrigem()
                                .getNome()
                                .equals(atual)) {

                            String vizinho =
                                    a.getVerticeDestino()
                                            .getNome();

                            if(!visitados.contains(vizinho)) {

                                visitados.add(vizinho);

                                fila.add(vizinho);
                            }
                        }
                    }
                }

                grupos.add(grupo);
            }
        }

        return grupos;
    }

}