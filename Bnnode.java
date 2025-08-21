public class Bnnode {
        private int x;
        private Bnnode esq, dir;

        public Bnnode(int valor){
            x = valor;
            esq = dir = null;
        }

        public void add(int valor){
            if(valor > x){
                if(dir!=null) dir.add(valor);
                else dir = new Bnnode(valor);
            }
            else{
                if(esq!=null) esq.add(valor);
                else esq = new Bnnode(valor);
            }
        }

        public void show(){
            System.out.println(x);       // RAIZ
            if(esq!=null) esq.show();    // ESQ
            if(dir!=null) dir.show();    // DIR

        }
    public void shown(int count){
        System.out.println(" nó: "+x+" nivel: "+count);       // RAIZ
        if (esq != null) esq.shown(count+1);    // ESQ
        if (dir != null) dir.shown(count+1);    // DIR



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
    public float mediano(int count){
        int media = count;
        if (esq != null)  media+= esq.mediano(count+1);
        if (dir != null)  media += dir.mediano(count+1);

        return media;


    }


}
