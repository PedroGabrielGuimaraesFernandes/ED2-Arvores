class No {
public int chave = 0;
public No esq = null, dir = null;
public No(){
chave = 0; esq = null; dir = null;
}
public No(int v){
chave = v; esq = null; dir = null;
}
}

public class Arvore{
    public static int altura(No alvo){
        if(alvo == null){
            return -1;
        }
        int aesq = altura(alvo.esq);
        int adir = altura(alvo.dir);

        if(alvo.esq == null && alvo.dir == null){
            return 0;
        }else{
            if(aesq >= adir){
                return aesq++;
            }else{
                return adir++;
            }
        }
    }

    public static void MostrarNiveis(No alvo, int nivel){
        if (alvo != null){
            System.out.println(alvo.chave + " " + nivel);
            MostrarNiveis(alvo.esq, nivel + 1);
            MostrarNiveis(alvo.dir, nivel + 1);
        }
    }

    public static void imprimir(No alvo, String espaco){
         if (alvo != null){
            imprimir(alvo.esq, espaco + "   ");
            System.out.println(espaco + alvo.chave);
            imprimir(alvo.dir, espaco + "   ");
        }
    }

    public static void main(String[] args){
    System.out.println(altura(null));
    No raiz = new No(100);
    raiz.esq = new No(25);
    raiz.esq.esq = new No(18);
    raiz.dir = new No(45);
    raiz.dir.esq = new No(75);
    MostrarNiveis(raiz, 0);
    imprimir(raiz, " ");
 }
}
