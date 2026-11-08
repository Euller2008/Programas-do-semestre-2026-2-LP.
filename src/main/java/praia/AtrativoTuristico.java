package praia;

import java.util.Objects;

public class AtrativoTuristico {
    private String nome;
    private double latitude;
    private double longitude;
    private String comoChegar;
    private String cidade;
    private String estado;
    public AtrativoTuristico(){}
    public AtrativoTuristico(String nome,double latitude,double longitude,String comoChegar,String cidade,String estado ){
        this.nome=nome;
        this.latitude=latitude;
        this.longitude=longitude;
        this.comoChegar=comoChegar;
        this.cidade=cidade;
        this.estado=estado;
    }
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome= nome;
    }
    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getComoChegar() {
        return comoChegar;
    }

    public void setComoChegar(String comoChegar) {
        this.comoChegar = comoChegar;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        AtrativoTuristico outro = (AtrativoTuristico) obj;
        return Objects.equals(this.nome, outro.nome);
    }

    public int hashCode() {
        return this.nome.hashCode();
    }

}
