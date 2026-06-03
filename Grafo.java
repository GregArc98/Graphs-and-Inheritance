public abstract class Grafo {
    
    // Adiciona um novo vértice ao grafo
    public abstract void adicionarVertice(String vertice);
    
    // Remove um vértice e todas as suas arestas incidentes
    public abstract void removerVertice(String vertice);
    
    // Adiciona uma aresta entre dois vértices nos dois sentidos
    public abstract void adicionarAresta(String origem, String destino);
    
    // Remove a aresta entre dois vértices
    public abstract void removerAresta(String origem, String destino);
    
    // Verifica se o vértice pertence ao grafo 
    public abstract boolean existeVertice(String vertice);
    
    // Verifica se existe aresta entre os vértices 
    public abstract boolean existeAresta(String origem, String destino);
    
    // Retorna o grau do vértice (número de adjacentes)
    public abstract int grau(String vertice);
    
    // Retorna a ordem do grafo (número de vértices) 
    public abstract int ordem();
    
    // Retorna o tamanho do grafo (número de arestas)
    public abstract int tamanho();
    
    // Retorna a representação textual do grafo
    @Override
    public abstract String toString();
}