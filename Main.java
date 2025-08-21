public class Main {
    public static void main(String[] args) throws Exception {     
        int[] v4 = {8,5,17,18,15,25};
        System.out.println("Exercicio extra AVL:");
        System.out.println("d)\nArvore Avl Adicionada: ");
        BtreeAVL e = new BtreeAVL();
        Bntree f = new Bntree();
        for(int i =0; i< v4.length;i++){
            /*System.out.println("Arvore com valor inserido: "+v3[i]);*/
            e.add(v4[i],1);
        }
        e.show(2);
        System.out.println("Arvore de Busca Adicionada: ");
        for(int i =0; i< v4.length;i++){
            /*System.out.println("Arvore com valor inserido: "+v3[i]);*/
            f.add(v4[i]);
        }
        f.show();
        System.out.println("e)\n Niveis da AVL: ");
        e.show(3);
        System.out.println("\n Niveis da de Busca: ");
        f.shown();

        System.out.println("f)\n altura da AVL: " +e.calcularaltura());
        System.out.println("media dos valores dos nós da AVL: " +e.mediano()/e.size());

        System.out.println("\n altura da Arvore de Busca: " +f.calcularaltura());
        System.out.println("media dos valores dos nós da Arvore de busca: " +f.mediano()/f.size());
    
        System.out.println("-----------------------------------------------");
        System.out.println("-----------------------------------------------");
        System.out.println("Exercicio extra: ");
        System.out.println("e) Arvore RedBlack adicionada");
        BtreeRB palmeiras = new BtreeRB();
        Bntree santos = new Bntree();
        int[] v5={8,5,17,18,15,25};
        for(int i=0; i<v4.length;i++){
            //System.out.println("Arvore com valor inserido: "+v3[i]);
            palmeiras.inserir(v5[i],2);

        }
        System.out.println("Arvore Busca adicionada");
        for(int i=0; i<v5.length;i++){
            //System.out.println("Arvore com valor inserido: "+v3[i]);
            santos.add(v5[i]);

        }
           //corinthians.show();
           System.out.println("f) Arvore RedBlack");
           palmeiras.show(3);
           System.out.println("Arvore Busca");
           santos.shown();
           
        System.out.println("g)\n altura da RedBlack: " +palmeiras.calcularaltura());
        System.out.println("media dos valores dos nós da Red Balck: " +palmeiras.mediano()/palmeiras.size());

        System.out.println("\n altura da de Busca: " +santos.calcularaltura());
        System.out.println("media dos valores dos nós da de Busca: " +santos.mediano()/santos.size());
   
    }

}
