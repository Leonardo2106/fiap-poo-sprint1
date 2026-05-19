package br.com.ecotrack.model;

public class TrechoRodovia {
    private String nomeRodovia;
    private double quilometroInicial;
    private double quilometroFinal;
    private double nivelVegetacao;

    public TrechoRodovia(String nomeRodovia, double quilometroInicial, double quilometroFinal, double nivelVegetacao) {
        setNomeRodovia(nomeRodovia);
        setQuilometroInicial(quilometroInicial);
        setQuilometroFinal(quilometroFinal);
        setNivelVegetacao(nivelVegetacao);
    }

    public String getNomeRodovia() {
        return nomeRodovia;
    }

    private void setNomeRodovia(String nomeRodovia) {
        if (nomeRodovia == null || nomeRodovia.isBlank()) {
            throw new IllegalArgumentException("O nome da rodovia não pode ser vazio.");
        }

        this.nomeRodovia = nomeRodovia;
    }

    public double getQuilometroInicial() {
        return quilometroInicial;
    }

    private void setQuilometroInicial(double quilometroInicial) {
        if (quilometroInicial < 0) {
            throw new IllegalArgumentException("O quilômetro inicial não pode ser negativo.");
        }

        this.quilometroInicial = quilometroInicial;
    }

    public double getQuilometroFinal() {
        return quilometroFinal;
    }

    private void setQuilometroFinal(double quilometroFinal) {
        if (quilometroFinal < 0) {
            throw new IllegalArgumentException("O quilômetro final não pode ser negativo.");
        }

        if (quilometroFinal <= quilometroInicial) {
            throw new IllegalArgumentException("O quilômetro final deve ser maior que o quilômetro inicial.");
        }

        this.quilometroFinal = quilometroFinal;
    }

    public double getNivelVegetacao() {
        return nivelVegetacao;
    }

    private void setNivelVegetacao(double nivelVegetacao) {
        if (nivelVegetacao < 0) {
            throw new IllegalArgumentException("O nível da vegetação não pode ser negativo.");
        }

        this.nivelVegetacao = nivelVegetacao;
    }

    public void registrarCrescimento(double taxa) {
        if (taxa < 0) {
            throw new IllegalArgumentException("A taxa de crescimento não pode ser negativa.");
        }

        setNivelVegetacao(this.nivelVegetacao + taxa);
    }

    public boolean estaCritico() {
        return nivelVegetacao >= 30;
    }

    public String exibirResumo() {
        return "Rodovia: " + nomeRodovia +
                " | KM " + quilometroInicial + " ao " + quilometroFinal +
                " | Vegetação: " + nivelVegetacao + " cm";
    }
}