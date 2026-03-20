package Att_06;

public class Musica {
    

    String titulo;
    String artista;
    int duracao; 

    public Musica(String titulo, String artista, int duracao) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
    }

    public String getDuracaoFormatada() {

        int minutos = duracao / 60;
        int segundos = duracao % 60;

        String minFormatado = String.format("%02d", minutos);
        String segFormatado = String.format("%02d", segundos);

        return minFormatado + ":" + segFormatado;
    }
}