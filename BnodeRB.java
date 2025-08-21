public class BnodeRB {
    int x;
    BnodeRB esq, dir,pai;
    boolean cor;

    public BnodeRB(int valor){
        x = valor;

    }
    public void show(BnodeRB raiz, int modo){
        if(modo == 1){
            if (cor == true) System.out.println("Nó: " + x + " Cor = RED");//RAIZ
            if (cor == false) System.out.println("Nó: " + x + " Cor = Black");// RAIZ
            System.out.println("Altura Negra do nó :"+raiz.alturanegran(raiz,x));
            if (esq != null) esq.show(raiz,modo);    // ESQ
            if (dir != null) dir.show(raiz,modo);    // DIR
        }
        else {
            if (cor == true) System.out.println("Nó: " + x + " Cor = RED");//RAIZ
            if (cor == false) System.out.println("Nó: " + x + " Cor = Black");// RAIZ
            if (esq != null) esq.show(raiz,modo);    // ESQ
            if (dir != null) dir.show(raiz,modo);    // DIR
        }

    }

    public void shown(int count){
        System.out.println("nó: "+x+" nivel: "+count);
        if(esq!=null) esq.shown(count+1);
        if(dir!=null) dir.shown(count+1);
    }

    public int alturanegran(BnodeRB no, int valor){
        int ann = 0;
        while(no!=null){
            if(no.x == valor){
                if(no.cor ==false)
                    ann++;
                break;
            }
            if(valor < no.x){
                if(no.cor ==false)
                    ann++;
                no = no.esq;
            }
            if(valor > no.x){
                if(no.cor ==false)
                    ann++;
                no = no.dir;
            }

        }
        return ann;
    }

    public int altun(BnodeRB no){
        if(no == null){
            return 1;
        }
        int an = no.cor == false ? 1 : 0;
        return an + Math.max(altun(no.esq), altun(no.dir));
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
    public int size(){
        int e = 0, d = 0;
        if(esq!=null) e = esq.size();
        if(dir!=null) d = dir.size();
        return 1 + e + d;
    }
    public float mediano(int count){
        int media = count;
        if (esq != null)  media+= esq.mediano(count+1);
        if (dir != null)  media += dir.mediano(count+1);

        return media;


    }


/*
    public void add(int valor){

        if(valor >= x){
            if(dir!=null) dir.add(valor);
            else dir = new Bnode(valor);
        }
        else{
            if(esq!=null) esq.add(valor);
            else esq = new Bnode(valor);
        }
    }*/
/*
    public Bnode balancear(Bnode raiz){

        Bnode novaraiz = null;
        Bnode atual = raiz;


        if (atual.fbalanceamento(atual) > 1 && atual.dir.fbalanceamento(atual.dir) == 1) {

            atual = atual.rotacaosesq(atual);


        } else if (atual.fbalanceamento(atual) < -1 && atual.esq.fbalanceamento(atual.esq) == -1) {

            atual = atual.rotacaosdir(atual);

        } else if (atual.fbalanceamento(atual) > 1 && atual.dir.fbalanceamento(atual.dir) == -1) {

            atual = atual.rotacaodesq(atual);

        } else if (atual.fbalanceamento(atual) < -1 && atual.esq.fbalanceamento(atual.esq) == 1) {

            atual = atual.rotacaoddir(atual);

        }

        if (atual.esq != null) {
            atual.esq = atual.esq.balancear(atual.esq);
        }
        if (atual.dir != null) {
            atual.dir = atual.dir.balancear(atual.dir);
        }

        novaraiz = atual;
        return novaraiz;


    }*/
/*
    public Bnode rotacaosesq(Bnode no){
        Bnode nraiz = no.dir;
        Bnode aux = nraiz.esq;
        nraiz.esq=no;
        no.dir=aux;

        return nraiz;
    }*//*


    public Bnode rotacaodesq(Bnode no){
        no.dir = no.dir.rotacaosdir(no.dir);
        return no.rotacaosesq(no);
    }

    public Bnode rotacaoddir(Bnode no){
        no.esq = no.esq.rotacaosesq(no.esq);
        return no.rotacaosdir(no);
    }



    public int fbalanceamento(Bnode no){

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

    public Bnode remover(Bnode raiz,int i){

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
                Bnode sucessor = emin(raiz.dir);
                raiz.x = sucessor.x; // Substitui o valor
                raiz.dir = remover(raiz.dir, sucessor.x); // Remove o sucessor
            }
        }
        return raiz;


    }

    public Bnode emin(Bnode no){
        Bnode atual = no;
        while(atual.esq!=null){
            atual = atual.esq;
        }
        return atual;
    }





    public int soma(){
        int e = 0, d = 0;
        if(esq!=null) e = esq.soma();
        if(dir!=null) d = dir.soma();
        return x + e + d;
    }*/
}