import java.util.*;

public class GrafoListaAdjacencia extends Grafo {
    
    // Para cada vértice, mantêm um conjunto de seus vizinhos
    // O uso de TreeMap e TreeSet garante a ordenação alfabética automaticamente
    protected Map<String, Set<String>> adjacencias;
    public GrafoListaAdjacencia() {
        this.adjacencias = new TreeMap<>();
    }

    @Override
    public void adicionarVertice(String vertice) {
        adjacencias.putIfAbsent(vertice, new TreeSet<>());
    }

    @Override
    public void removerVertice(String vertice) {
        if (existeVertice(vertice)) {
            // Remove o vértice das listas de vizinhos de todos os outros vértices
            for (String vizinho : adjacencias.get(vertice)) {
                adjacencias.get(vizinho).remove(vertice);
            }
            // Remove o vértice em si
            adjacencias.remove(vertice);
        }
    }

    @Override
    public void adicionarAresta(String origem, String destino) {
        // Se os vértices não existirem, devem ser criados 
        adicionarVertice(origem);
        adicionarVertice(destino);
        
        // Registra a ligação tanto de A para B quanto de B para A
        adjacencias.get(origem).add(destino);
        adjacencias.get(destino).add(origem);
    }

    @Override
    public void removerAresta(String origem, String destino) {
        if (existeVertice(origem) && existeVertice(destino)) {
            adjacencias.get(origem).remove(destino);
            adjacencias.get(destino).remove(origem);
        }
    }

    @Override
    public boolean existeVertice(String vertice) {
        return adjacencias.containsKey(vertice);
    }

    @Override
    public boolean existeAresta(String origem, String destino) {
        return existeVertice(origem) && adjacencias.get(origem).contains(destino);
    }

    @Override
    public int grau(String vertice) {
        if (existeVertice(vertice)) {
            return adjacencias.get(vertice).size();
        }
        return 0;
    }

    @Override
    public int ordem() {
        return adjacencias.size();
    }

    @Override
    public int tamanho() {
        int totalArestas = 0;
        for (Set<String> vizinhos : adjacencias.values()) {
            totalArestas += vizinhos.size();
        }
        // Como o grafo é não direcionado, cada aresta foi contada duas vezes
        return totalArestas / 2;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        // A saída deve usar a palavra-chave graph
        sb.append("graph {\n");
        
        // Usamos um TreeSet temporário para garantir que as linhas de arestas sejam 
        // geradas de forma que fiquem ordenadas no texto final 
        Set<String> arestasImpressas = new TreeSet<>();
        
        for (Map.Entry<String, Set<String>> entry : adjacencias.entrySet()) {
            String origem = entry.getKey();
            for (String destino : entry.getValue()) {
                // Aresta deve aparecer apenas uma vez
                // Comparamos as strings para adicionar apenas no sentido A-B e evitar B-A
                if (origem.compareTo(destino) < 0) {
                    arestasImpressas.add("  \"" + origem + "\" -- \"" + destino + "\";\n");
                }
            }
        }
        
        for (String aresta : arestasImpressas) {
            sb.append(aresta);
        }
        
        sb.append("}");
        return sb.toString();
    }
}