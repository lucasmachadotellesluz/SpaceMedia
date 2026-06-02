public class videoespacial{
    String titulo;
    String formato;
    
    public videoespacial(String titulo, String formato){
        this.titulo = titulo;
        this.formato = formato;
    }

    public void processar(){
        System.out.println("Processando vídeo " + titulo + ", " + formato);
        
    }
}