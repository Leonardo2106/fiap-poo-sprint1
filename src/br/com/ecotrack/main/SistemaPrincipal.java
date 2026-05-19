package br.com.ecotrack.main;

import br.com.ecotrack.model.TrechoRodovia;

public class SistemaPrincipal {
    public static void main(String[] args) {
        TrechoRodovia trecho1 = new TrechoRodovia("BR-101", 10, 15, 12);
        TrechoRodovia trecho2 = new TrechoRodovia("SP-215", 20, 25, 28);

        trecho1.registrarCrescimento(5);
        trecho2.registrarCrescimento(4);

        System.out.println(trecho1.exibirResumo());
        System.out.println(trecho2.exibirResumo());

        if (trecho2.estaCritico()) {
            System.out.println("O trecho da " + trecho2.getNomeRodovia() + " está crítico e precisa de manutenção.");
        }

        System.out.println("\n===== TESTES DE SEGURANÇA =====");

        try {
            TrechoRodovia trechoInvalido = new TrechoRodovia("", 10, 15, 12);
            System.out.println("[FALHA] O sistema aceitou uma rodovia sem nome.");
        } catch (IllegalArgumentException erro) {
            System.out.println("[OK] Nome vazio bloqueado: " + erro.getMessage());
        }

        try {
            TrechoRodovia trechoInvalido = new TrechoRodovia("BR-999", -10, 15, 12);
            System.out.println("[FALHA] O sistema aceitou quilômetro inicial negativo.");
        } catch (IllegalArgumentException erro) {
            System.out.println("[OK] Quilômetro inicial negativo bloqueado: " + erro.getMessage());
        }

        try {
            TrechoRodovia trechoInvalido = new TrechoRodovia("BR-999", 20, 15, 12);
            System.out.println("[FALHA] O sistema aceitou quilômetro final menor que o inicial.");
        } catch (IllegalArgumentException erro) {
            System.out.println("[OK] Quilômetro final inválido bloqueado: " + erro.getMessage());
        }

        try {
            TrechoRodovia trechoInvalido = new TrechoRodovia("BR-999", 10, 15, -5);
            System.out.println("[FALHA] O sistema aceitou vegetação negativa.");
        } catch (IllegalArgumentException erro) {
            System.out.println("[OK] Vegetação negativa bloqueada: " + erro.getMessage());
        }

        try {
            trecho1.registrarCrescimento(-3);
            System.out.println("[FALHA] O sistema aceitou crescimento negativo.");
        } catch (IllegalArgumentException erro) {
            System.out.println("[OK] Crescimento negativo bloqueado: " + erro.getMessage());
        }

        System.out.println("\n===== ESTADO FINAL DOS TRECHOS =====");
        System.out.println(trecho1.exibirResumo());
        System.out.println(trecho2.exibirResumo());
    }
}