public class BnodeAVL {
    private int x;
    private BnodeAVL esq, dir;

    public BnodeAVL(int valor){
        x = valor;
        esq = dir = null;
    }

    public void add(int valor){

        if(valor >= x){
            if(dir!=null) dir.add(valor);
            else dir = new BnodeAVL(valor);
        }
        else{
            if(esq!=null) esq.add(valor);
            else esq = new BnodeAVL(valor);
        }
    }

    public BnodeAVL balancear(BnodeAVL raiz, int modo){

        BnodeAVL novaraiz = null;
        BnodeAVL atual = raiz;


        if (atual.fbalanceamento(atual) > 1 && atual.dir.fbalanceamento(atual.dir) == 1) {
            if(modo==2)
            System.out.println("Nó critico: "+atual.x+ "rotação simples a esquerda");

            atual = atual.rotacaosesq(atual);


        } else if (atual.fbalanceamento(atual) < -1 && atual.esq.fbalanceamento(atual.esq) == -1) {
            if(modo==2)
            System.out.println("Nó critico: "+atual.x+ "rotação simples a direita");
            atual = atual.rotacaosdir(atual);

        } else if (atual.fbalanceamento(atual) > 1 && atual.dir.fbalanceamento(atual.dir) == -1) {
            if(modo==2)
            System.out.println("Nó critico: "+atual.x+ "rotação dupla a esquerda");
            atual = atual.rotacaodesq(atual);

        } else if (atual.fbalanceamento(atual) < -1 && atual.esq.fbalanceamento(atual.esq) == 1) {
            if(modo==2)
            System.out.println("Nó critico: "+atual.x+ "rotação dupla a direita");
            atual = atual.rotacaoddir(atual);

        }

        if (atual.esq != null) {
            atual.esq = atual.esq.balancear(atual.esq,modo);
        }
        if (atual.dir != null) {
            atual.dir = atual.dir.balancear(atual.dir,modo);
        }

        novaraiz = atual;
        return novaraiz;


    }

    public BnodeAVL rotacaosesq(BnodeAVL no){
        BnodeAVL nraiz = no.dir;
        BnodeAVL aux = nraiz.esq;
        nraiz.esq=no;
        no.dir=aux;

        return nraiz;
    }
    public BnodeAVL rotacaosdir(BnodeAVL no){
        BnodeAVL nraiz = no.esq;
        BnodeAVL aux = nraiz.dir;
        nraiz.dir=no;
        no.esq=aux;
        return nraiz;
    }

    public BnodeAVL rotacaodesq(BnodeAVL no){
        no.dir = no.dir.rotacaosdir(no.dir);
        return no.rotacaosesq(no);
    }

    public BnodeAVL rotacaoddir(BnodeAVL no){
        no.esq = no.esq.rotacaosesq(no.esq);
        return no.rotacaosdir(no);
    }

    public void show(BnodeAVL no, int modo){
        if(modo == 1) {
            System.out.println("nó: " + x + " fator de balanceamento: " + no.fbalanceamento(no));       // RAIZ
            if (esq != null) esq.show(esq,modo);    // ESQ
            if (dir != null) dir.show(dir,modo);    // DIR
        }
        else{
            System.out.println(x);       // RAIZ
            if (esq != null) esq.show(esq,modo);    // ESQ
            if (dir != null) dir.show(dir,modo);    // DIR
        }


    }
    public void shown(int count){
            System.out.println(" nó: "+x+" nivel: "+count);       // RAIZ
            if (esq != null) esq.shown(count+1);    // ESQ
            if (dir != null) dir.shown(count+1);    // DIR



    }

    public float mediano(int count){
        int media = count;
        if (esq != null)  media+= esq.mediano(count+1);
        if (dir != null)  media += dir.mediano(count+1);

        return media;


    }

    public int fbalanceamento(BnodeAVL no){

        if(no==null){
            return 0;
        }

        else{
            int aesq =0, adir =0;
            if(esq!=null){
                aesq=esq.calcularAltura();
            }
            if(dir!=null){
                adir=dir.calcularAltura();
            }
            return adir - aesq;
        }
    }

    public int calcularAltura(){
        int e = 0, d = 0;
        if(dir==null&esq==null){
            return 1;
        }
        else{
            if(esq!=null){
                e = 1 + esq.calcularAltura();
            }
            if(dir!=null){
                d = 1 + dir.calcularAltura();
            }

            if(e>d){
                return e;
            }
            else{
                return d;
            }
        }
    }

    public BnodeAVL remover(BnodeAVL raiz,int i){

        if (raiz == null) {
            System.out.println("Elemento não encontrado");
            return null;
        }

        if (i < raiz.x) {

            raiz.esq = remover(raiz.esq, i);
        } else if (i > raiz.x) {

            raiz.dir = remover(raiz.dir, i);
        } else {


            // Caso 1: Nó folha (sem filhos)
            if (raiz.esq == null && raiz.dir == null) {
                return null; // O nó será removido
            }

            // Caso 2: Nó com apenas um filho
            else if (raiz.esq == null) {
                return raiz.dir; // Substitui o nó pelo filho à direita
            } else if (raiz.dir == null) {
                return raiz.esq; // Substitui o nó pelo filho à esquerda
            }

            // Caso 3: Nó com dois filhos
            else {
                BnodeAVL sucessor = emin(raiz.dir);
                raiz.x = sucessor.x; // Substitui o valor
                raiz.dir = remover(raiz.dir, sucessor.x); // Remove o sucessor
            }
        }
        return raiz;


    }

    public BnodeAVL emin(BnodeAVL no){
        BnodeAVL atual = no;
        while(atual.esq!=null){
            atual = atual.esq;
        }
        return atual;
    }

    public int size(){
        int e = 0, d = 0;
        if(esq!=null) e = esq.size();
        if(dir!=null) d = dir.size();
        return 1 + e + d;
    }



    public int soma(){
        int e = 0, d = 0;
        if(esq!=null) e = esq.soma();
        if(dir!=null) d = dir.soma();
        return x + e + d;
    }
}
