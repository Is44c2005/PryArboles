public class Arbol {
    private Nodo raiz;


    public Arbol(){
        raiz=null;
    }

    public void predifinir(){
        agregar(new Jugador(500, "Ana Sofía", 50f));
        agregar(new Jugador(700, "Isaac", 40f));
        agregar(new Jugador(100, "Matías", 30f));
        agregar(new Jugador(550, "Daniela", 40f));
        agregar(new Jugador(200, "Elian", 150f));
        agregar(new Jugador(50, "Flavin", 10f));
    }
    private void agregar(Nodo actual, Jugador j){
        if (j.getId()<actual.getJugador().getId()){
            if(actual.getIzquierda()==null){
                actual.setIzquierda(new Nodo(j));
            }else{
                agregar(actual.getIzquierda(),j);
            }
        }else{
            if (actual.getDerecha()==null){
                actual.setDerecha(new Nodo(j));
            }else{
                agregar(actual.getDerecha(),j);
            }
        }
    }
    public void agregar(Jugador j){
        if (raiz==null){
            raiz=new Nodo(j);
        }else{
            agregar(raiz,j);
        }
    }

    private String inOrden(Nodo actual){
        if (actual!=null){
            return inOrden(actual.getIzquierda())
                    + actual.getJugador().toString()
                    + inOrden(actual.getDerecha());
        }
        return "";
    }

    public String inOrden(){
        if(raiz==null)
            return  "Arbol vacio";
        else
            return inOrden(raiz);
    }
}
