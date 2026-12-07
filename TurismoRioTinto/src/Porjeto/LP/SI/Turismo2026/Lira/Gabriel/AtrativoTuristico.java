package Porjeto.LP.SI.Turismo2026.Lira.Gabriel;

import java.util.Objects;

public class AtrativoTuristico {
    private String nome;
    private String categoria;
    private String descricao;

    public AtrativoTuristico(String nome, String categoria, String descricao) {
        this.nome = nome;
        this.categoria = categoria;
        this.descricao = descricao;
    }

    public String getNome()
    { return nome; }
    public String getCategoria()
    { return categoria; }
    public String getDescricao()
    { return descricao; }

    @Override
    public int hashCode() {
        return Objects.hash(nome.toLowerCase());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        AtrativoTuristico outro = (AtrativoTuristico) obj;
        return nome.equalsIgnoreCase(outro.nome);
    }

    @Override
    public String toString() {
        return nome + " [" + categoria + "] - " + descricao;
    }
}
