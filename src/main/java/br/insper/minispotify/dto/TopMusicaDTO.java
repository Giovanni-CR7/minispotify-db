package br.insper.minispotify.dto;

public class TopMusicaDTO {
    private String titulo;
    private String nomeArtista;
    private Long totalReproducoes;

    public TopMusicaDTO(String titulo, String nomeArtista, Long totalReproducoes) {
        this.titulo = titulo;
        this.nomeArtista = nomeArtista;
        this.totalReproducoes = totalReproducoes;
    }

    public String getTitulo() { return titulo; }
    public String getNomeArtista() { return nomeArtista; }
    public Long getTotalReproducoes() { return totalReproducoes; }
}
