package com.example.demo;

public class Song {
    private Integer id;
    private String anoLancamento;
    private String artista;
    private String nome;

    private String album;


    public Song() {
    }

    // Construtor com todos os parâmetros
    public Song(Integer id, String nome, String artista, String album, String anoLancamento) {
        this.id = id;
        this.anoLancamento = anoLancamento;
        this.artista = artista;
        this.nome = nome;

        this.album = album;

    }

 public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

       public String getArtista() {
        return artista;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }



    public void setArtista(String artista) {
        this.artista = artista;
    }
  public void setAlbum(String album) {
        this.album = album;
    }

    public String getAlbum() {
        return album;
    }

  

    public String getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(String anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

   @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Song song = (Song) o;
        return id != null ? id.equals(song.id) : song.id == null;
    }

    @Override
    public String toString() {
        return "Song{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", artista='" + artista + '\'' +
                ", album='" + album + '\'' +
                ", anoLancamento='" + anoLancamento + '\'' +
                '}';
    }
    
 

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
