public class BtreeRB {
    private BnodeRB raiz;

    public BtreeRB(){
        raiz = null;
    }

    private void rotacaosdir(BnodeRB no){
        BnodeRB pai = no.pai;
        BnodeRB fiesq = no.esq;
        no.esq = fiesq.dir;
        if(fiesq.dir!= null){
            fiesq.dir.pai = no;
        }
        fiesq.dir = no;
        no.pai = fiesq;
        mudapaifi(pai,no,fiesq);
    }

    private void rotacaoesq(BnodeRB no) {
        BnodeRB pai = no.pai;
        BnodeRB fidir = no.dir;

        no.dir = fidir.esq;
        if (fidir.esq != null) {
            fidir.esq.pai = no;
        }

        fidir.esq = no;
        no.pai = fidir;

        mudapaifi(pai, no, fidir);
    }

    private void mudapaifi(BnodeRB pai, BnodeRB antirmao, BnodeRB nvirmao){
        if(pai == null){
            raiz = nvirmao;
        }
        else if( pai.esq ==antirmao ){
            pai.esq = nvirmao;
        }
        else if(pai.dir == antirmao){
            pai.dir = nvirmao;
        }
        else {
            System.out.println("esse node n tem pai");
        }
        if(nvirmao != null){
            nvirmao.pai = pai;
        }
    }

    public BnodeRB buscarno(int x) {
        BnodeRB aux = raiz;
        while (aux != null) {
            if (x == aux.x) {
                return aux;
            } else if (x < aux.x) {
                aux = aux.esq;
            } else {
                aux = aux.dir;
            }
        }

        return null;
    }

    public void inserir(int valor,int modo) {
        BnodeRB aux = raiz;
        BnodeRB pai = null;

        // Traverse the tree to the left or right depending on the key
        while (aux != null) {
            pai = aux;
            if (valor < aux.x) {
                aux = aux.esq;
            } else if (valor > aux.x) {
                aux = aux.dir;
            } else {
                System.out.println("ja tem um nó com o valor: " + valor);
            }
        }

        // Insert new node
        BnodeRB nvno = new BnodeRB(valor);
        nvno.cor = true;
        if (pai == null) {
            raiz = nvno;
        } else if (valor < pai.x) {
            pai.esq = nvno;
        } else {
            pai.dir = nvno;
        }
        nvno.pai = pai;

        recolorir(nvno,modo);
    }

    private void recolorir(BnodeRB no, int modo) {
        BnodeRB pai = no.pai;

        // Case 1: Parent is null, we've reached the root, the end of the recursion
        if (pai == null) {
            // Uncomment the following line if you want to enforce black roots (rule 2):
            no.cor = false;
            return;
        }

        // Parent is black --> nothing to do
        if (pai.cor == false) {
            return;
        }

        // From here on, parent is red
        BnodeRB vo = pai.pai;

        // Case 2:
        // Not having a grandparent means that parent is the root. If we enforce black roots
        // (rule 2), grandparent will never be null, and the following if-then block can be
        // removed.
        if (vo == null) {
            // As this method is only called on red nodes (either on newly inserted ones - or -
            // recursively on red grandparents), all we have to do is to recolor the root black.
            pai.cor = false;
            return;
        }

        // Get the uncle (may be null/nil, in which case its color is BLACK)
        BnodeRB tio = getTio(pai);

        // Case 3: Uncle is red -> recolor parent, grandparent and uncle
        if (tio != null && tio.cor == true) {
            pai.cor = false;
            vo.cor = true;
            tio.cor = false;

            // Call recursively for grandparent, which is now red.
            // It might be root or have a red parent, in which case we need to fix more...
            recolorir(vo,modo);
        }

        // Parent is left child of grandparent
        else if (pai == vo.esq) {
            // Case 4a: Uncle is black and node is left->right "inner child" of its grandparent
            if (no == pai.dir) {
                if(modo ==1) {
                    System.out.println("Nó critico: "+ pai.x);
                    System.out.println("Rotação a esquerda");
                }
                rotacaoesq(pai);

                // Let "parent" point to the new root node of the rotated sub-tree.
                // It will be recolored in the next step, which we're going to fall-through to.
                pai = no;
            }

            // Case 5a: Uncle is black and node is left->left "outer child" of its grandparent
            if(modo ==1) {
                System.out.println("Nó critico: " + vo.x);
                System.out.println("Rotação a direita");
            }
            rotacaosdir(vo);

            // Recolor original parent and grandparent
            pai.cor = false;
            vo.cor = true;
        }

        // Parent is right child of grandparent
        else {
            // Case 4b: Uncle is black and node is right->left "inner child" of its grandparent
            if (no == pai.esq) {
                if(modo ==1) {
                    System.out.println("Nó critico: " + pai.x);
                    System.out.println("Rotação a esquerda");
                }
                rotacaosdir(pai);

                // Let "parent" point to the new root node of the rotated sub-tree.
                // It will be recolored in the next step, which we're going to fall-through to.
                pai = no;
            }
            if(modo ==1) {
                System.out.println("Rotação a esquerda");
                System.out.println("Nó critico: " + vo.x);
            }
            // Case 5b: Uncle is black and node is right->right "outer child" of its grandparent
            rotacaoesq(vo);

            // Recolor original parent and grandparent
            pai.cor = false;
            vo.cor = true;
        }
    }

    private BnodeRB getTio(BnodeRB pai) {
        BnodeRB vo = pai.pai;
        if (vo.esq == pai) {
            return vo.dir;
        } else{
            return vo.esq;
        }
    }

/* caio fez: */
    public void deletar(int valor) {
        BnodeRB no = raiz;

        // Find the node to be deleted
        while (no != null && no.x != valor) {
            // Traverse the tree to the left or right depending on the key
            if (valor < no.x) {
                no = no.esq;
            } else {
                no = no.dir;
            }
        }

        // Node not found?
        if (no == null) {
            return;
        }

        // At this point, "node" is the node to be deleted

        // In this variable, we'll store the node at which we're going to start to fix the R-B
        // properties after deleting a node.
        BnodeRB nomovidocima;
        boolean cornodelet;

        // Node has zero or one child
        if (no.esq == null || no.dir == null) {
            nomovidocima = deletsemfilhos(no);
            cornodelet = no.cor;
        }

        // Node has two children
        else {
            // Find minimum node of right subtree ("inorder successor" of current node)
            BnodeRB sucessor = acharmin(no.dir);

            // Copy inorder successor's data to current node (keep its color!)
            no.x = sucessor.x;

            // Delete inorder successor just as we would delete a node with 0 or 1 child
            nomovidocima = deletsemfilhos(sucessor);
            cornodelet = sucessor.cor;
        }

        if (cornodelet == false ) {
            recolorirdelete(nomovidocima);

            // Remove the temporary NIL node
            if (nomovidocima.getClass() == nonulo.class) {
                mudapaifi(nomovidocima.pai, nomovidocima, null);
            }
        }

    }


    private BnodeRB deletsemfilhos(BnodeRB no) {

        // Node has ONLY a left child --> replace by its left child
        if (no.esq != null) {
            mudapaifi(no.pai, no, no.esq);
            return no.esq; // moved-up node
        }

        // Node has ONLY a right child --> replace by its right child
        else if (no.dir != null) {
            mudapaifi(no.pai, no, no.dir);
            return no.dir; // moved-up node
        }

        // Node has no children -->
        // * node is red --> just remove it
        // * node is black --> replace it by a temporary NIL node (needed to fix the R-B rules)
        else {
            BnodeRB novofilho = no.cor == false ? new nonulo() : null;
            mudapaifi(no.pai, no, novofilho);
            return novofilho;
        }
    }

    private static class nonulo extends BnodeRB {
        private nonulo() {
            super(0);
            this.cor = false;
        }
    }
    private BnodeRB acharmin(BnodeRB no) {
        while (no.esq != null) {
            no = no.esq;
        }
        return no;
    }

    private void recolorirdelete(BnodeRB no) {
        // Case 1: Examined node is root, end of recursion
        if (no == raiz) {
            // Uncomment the following line if you want to enforce black roots (rule 2):
            // node.color = BLACK;
            return;
        }

        BnodeRB irmao = getirmao(no);

        // Case 2: Red irmao
        if (irmao.cor == true) {
            mexerirmaovermelho(no, irmao);
            irmao = getirmao(no); // Get new irmao for fall-through to cases 3-6
        }

        // Cases 3+4: Black irmao with two black children
        if (epreto(irmao.esq) && epreto(irmao.dir)) {
            irmao.cor = true;

            // Case 3: Black irmao with two black children + red parent
            if (no.pai.cor == true) {
                no.pai.cor = false;
            }

            // Case 4: Black irmao with two black children + black parent
            else {
                recolorirdelete(no.pai);
            }
        }

        // Case 5+6: Black irmao with at least one red child
        else {
            lidarirmaopretosetiverfilhovermelho(no, irmao);
        }
    }

    private BnodeRB getirmao(BnodeRB no) {
        BnodeRB pai = no.pai;
        if (no == pai.esq) {
            return pai.dir;
        } else if (no == pai.dir) {
            return pai.esq;
        } else {
            throw new IllegalStateException("Parent is not a child of its grandparent");
        }
    }

    private boolean epreto(BnodeRB no) {
        return no == null || no.cor == false;
    }

    private void mexerirmaovermelho(BnodeRB no, BnodeRB irmao) {
        // Recolor...
        irmao.cor = false;
        no.pai.cor = true;

        // ... and rotate
        if (no == no.pai.esq) {
            rotacaoesq(no.pai);
        } else {
            rotacaosdir(no.pai);
        }
    }

    private void lidarirmaopretosetiverfilhovermelho(BnodeRB no, BnodeRB irmao) {
        boolean nofilhoesq = no == no.pai.esq;

        // Case 5: Black irmao with at least one red child + "outer nephew" is black
        // --> Recolor irmao and its child, and rotate around irmao
        if (nofilhoesq && epreto(irmao.dir)) {
            irmao.esq.cor = false;
            irmao.cor = true;
            rotacaosdir(irmao);
            irmao = no.pai.dir;
        } else if (!nofilhoesq && epreto(irmao.esq)) {
            irmao.dir.cor = false;
            irmao.cor = true;
            rotacaosdir(irmao);
            irmao = no.pai.esq;
        }

        // Fall-through to case 6...

        // Case 6: Black irmao with at least one red child + "outer nephew" is red
        // --> Recolor irmao + parent + irmao's child, and rotate around parent
        irmao.cor = no.pai.cor;
        no.pai.cor = false;
        if (nofilhoesq) {
            irmao.dir.cor = false;
            rotacaoesq(no.pai);
        } else {
            irmao.esq.cor = false;
            rotacaosdir(no.pai);
        }
    }

    public void show(int modo){

        if(raiz!=null) {
            if (modo == 3) {
                raiz.shown(0);
            } else {
                raiz.show(raiz, modo);
            }
        }
    }

    public int altun() {
        return raiz.altun(raiz);
    }

    public int calcularaltura(){
        return raiz.calcularAltura();

    }
    
    public int size(){
        if(raiz!=null){
            return raiz.size();
        }
        else{
            return 0;
        }
    }
    public float mediano(){

        return raiz.mediano(0);

    }



/*

        public void remover(int i){
            if(raiz != null) {
                raiz.remover(raiz, i);
                raiz = raiz.balancear(raiz);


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

*/
}