package praia;

import java.util.ArrayList;
import java.util.List;

public class TiturecoList implements TiturecoInterface{
    private List<AtrativoTuristico> atrativos;

    public TiturecoList() {
        this.atrativos = new ArrayList<>();
    }

    public boolean cadastrarAtrativo(AtrativoTuristico atrativo) {
        if (atrativo != null) {
            return this.atrativos.add(atrativo);
        }
        return false;
    }

    public boolean apagarAtrativo(String nomeAtrativo, String cidade, String estado) {
        for (AtrativoTuristico a : this.atrativos) {
            if (a.getNome().equalsIgnoreCase(nomeAtrativo) &&
                    a.getCidade().equalsIgnoreCase(cidade) &&
                    a.getEstado().equalsIgnoreCase(estado)) {

                return this.atrativos.remove(a);
            }
        }
        return false;
    }

    public List<AtrativoTuristico> getAtrativos() {
        return this.atrativos;
    }

    public List<AtrativoTuristico> pesquisaAtrativosDaCidade(String cidade, String estado) {
        List<AtrativoTuristico> atrativosDaCidade = new ArrayList<>();

        for (AtrativoTuristico a : this.atrativos) {
            if (a.getCidade().equalsIgnoreCase(cidade) &&
                    a.getEstado().equalsIgnoreCase(estado)) {

                atrativosDaCidade.add(a);
            }
        }
        return atrativosDaCidade;
    }
}

