public class BtreeAVL {
    private BnodeAVL raiz;

    public BtreeAVL(){
        raiz = null;
    }

    public void add(int valor, int modo){
        if(raiz!=null){

            raiz.add(valor);
            raiz=raiz.balancear(raiz, modo);
        }
        else{
            raiz = new BnodeAVL(valor);
        }
    }

    public void show(int modo){
        if(raiz!=null) {
            if(modo == 3) {
                raiz.shown(0);
            }
            else{raiz.show(raiz, modo);}
        }
    }

    public int size(){
        if(raiz!=null){
            return raiz.size();
        }
        else{
            return 0;
        }
    }

    public int calcularaltura(){
        return raiz.calcularAltura();

    }

    public float mediano(){

        return raiz.mediano(0);

    }
    public void remover(int i){
        if(raiz != null) {
            raiz.remover(raiz, i);
            raiz = raiz.balancear(raiz,1);


        }
        else{
            System.out.println("Arvore Vazia");
        }
    }

    public int soma(){
        if(raiz!=null){
            return raiz.soma();
        }
        else{
            return 0;
        }
    }

    public int fbalanceamento() {
        return raiz.fbalanceamento(raiz);
    }
}
