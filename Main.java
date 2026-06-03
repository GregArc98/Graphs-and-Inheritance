import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Criação dos três objetos
        GrafoListaAdjacencia grafoLista = new GrafoListaAdjacencia();
        // GrafoMatrizAdjacencia grafoMatriz = new GrafoMatrizAdjacencia();
        // GrafoPonderadoMatrizAdjacencia grafoPonderado = new GrafoPonderadoMatrizAdjacencia();

        Scanner scanner = new Scanner(System.in);

        // Leitura dos comandos da entrada padrão até o fim
        while (scanner.hasNextLine()) {
            String linha = scanner.nextLine().trim();
            
            // Ignora linhas em branco
            if (linha.isEmpty()) {
                continue;
            }

            String[] partes = linha.split("\\s+");
            String comando = partes[0];

            switch (comando) {
                case "i": // Comando de inserção: i v1 v2 p
                    if (partes.length >= 3) {
                        String v1 = partes[1];
                        String v2 = partes[2];
                        
                        // Nos grafos não ponderados, o valor p é ignorado
                        grafoLista.adicionarAresta(v1, v2);
                        // grafoMatriz.adicionarAresta(v1, v2);
                        
                        // No grafo ponderado, p deve ser usado
                        int peso = 0;
                        if (partes.length == 4) {
                            peso = Integer.parseInt(partes[3]);
                        }
                        // O método na classe ponderada deve aceitar o peso
                        // grafoPonderado.adicionarAresta(v1, v2, peso); 
                    }
                    break;

                case "d": // Comando de remoção: d v1 v2 OU d v1
                    if (partes.length == 3) {
                        // Remove a aresta entre v1 e v2
                        String v1 = partes[1];
                        String v2 = partes[2];
                        
                        grafoLista.removerAresta(v1, v2);
                        // grafoMatriz.removerAresta(v1, v2);
                        // grafoPonderado.removerAresta(v1, v2);
                    } else if (partes.length == 2) {
                        // Remove o vértice informado e suas arestas
                        String v1 = partes[1];
                        
                        grafoLista.removerVertice(v1);
                        // grafoMatriz.removerVertice(v1);
                        // grafoPonderado.removerVertice(v1);
                    }
                    break;

                case "p": // Comando de impressão: p
                    // Formatação de saída
                    
                    System.out.println("Lista de Adjacencia");
                    System.out.println(grafoLista.toString());
                    
                    System.out.println("Matriz de Adjacencia");
                    // System.out.println(grafoMatriz.toString());
                    
                    System.out.println("Ponderado");
                    System.out.println("Matriz de Adjacencia");
                    // System.out.println(grafoPonderado.toString());
                    break;

                default:
                    break;
            }
        }

        scanner.close();
    }
}