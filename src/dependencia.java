public class dependencia {

 //clase documento
 public class documento{
    private String titulo;
 }

 //clase impresora
   public  class Impresora {
        private void imprimir(documento doc){
            System.out.println("Imprimiendo documento: " + doc.titulo);
        }

    }
}
