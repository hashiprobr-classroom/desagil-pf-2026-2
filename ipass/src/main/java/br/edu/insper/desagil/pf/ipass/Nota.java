package br.edu.insper.desagil.pf.ipass;

public class Nota {
    private boolean conceitual;
    private double valor;
    private char letra;

    public Nota(double valor) {
        this.conceitual = false;
        this.valor = valor;
        this.letra = '?';
    }

    public Nota(char letra) {
        this.conceitual = true;
        this.valor = -1;
        this.letra = letra;
    }

    public boolean isConceitual() {
        return conceitual;
    }

    public double valor() {
        return valor;
    }

    public double valorConceitual() {
        if (letra == 'A') {
            return 9;
        }
        if (letra == 'B') {
            return 7;
        }
        if (letra == 'C') {
            return 5;
        }
        if (letra == 'D') {
            return 2.5;
        }
        return 0;
    }
}
