import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Livro {
    private String titulo;
    private String autor;
    private int qtdPaginas;
    private String genero;
    LocalDateTime criacao;

    public Livro(String titulo, String autor, int qtdPaginas, String genero) {
        this.criacao = LocalDateTime.now();

        if (titulo.isBlank()) {
            throw new IllegalArgumentException("titulo não pode ser vazio");
        }

        if (titulo.length() < 3) {
            throw new IllegalArgumentException("titulo deve conter ao menos 3 caracteres");
        }

        if (qtdPaginas <= 0) {
            throw new IllegalArgumentException("qtdPaginas deve ser maior que 0");
        }

        if (!autor.contains(" ")) {
            throw new IllegalArgumentException("autor deve ter nome e sobrenome");
        }

        this.titulo = titulo;
        this.autor = autor;
        this.qtdPaginas = qtdPaginas;
        this.genero = genero;
    }

    public void setTitulo(String titulo) {
        if (titulo.isBlank()) {
            throw new IllegalArgumentException("titulo não pode ser vazio");
        }

        if (titulo.length() < 3) {
            throw new IllegalArgumentException("titulo deve conter ao menos 3 caracteres");
        }

        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        if (!autor.contains(" ")) {
            throw new IllegalArgumentException("autor deve ter nome e sobrenome");
        }
        this.autor = autor;
    }

    public void setQtdPaginas(int qtdPaginas) {
        if (qtdPaginas <= 0) {
            throw new IllegalArgumentException("qtdPaginas deve ser maior que 0");
        }

        this.qtdPaginas = qtdPaginas;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getTitulo() {
        return titulo.toUpperCase();
    }

    public String getAutor() {
        return autor;
    }

    public int getQtdPaginas() {
        return qtdPaginas;
    }

    public String getGenero() {
        return genero;
    }

    public String getCriacao() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return criacao.format(formatter);
    }

    @Override
    public String toString() {
        return "Livro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", qtdPaginas=" + qtdPaginas +
                ", genero='" + genero + '\'' +
                ", criacao=" + criacao +
                '}';
    }
}
