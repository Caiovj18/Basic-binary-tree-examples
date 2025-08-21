public class Bntree {
    private Bnnode raiz;

    public Bntree(){
        raiz = null;
    }

    public void add(int valor){
        if(raiz!=null){
            raiz.add(valor);
        }
        else{
            raiz = new Bnnode(valor);
        }
    }

    public void show(){

        if(raiz!=null) raiz.show();
    }
    public void shown(){
        if(raiz!=null) raiz.shown(0);
    }

    public int size(){
        if(raiz!=null){
            return raiz.size();
        }
        else{
            return 0;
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
    public int calcularaltura(){
        return raiz.calcularAltura();

    }
    public float mediano(){

        return raiz.mediano(0);

    }
}
