package br.edu.insper.desagil.pf.ipass;

import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private int matricula;
    private String nome;
    private boolean pos;
    private List<Nota> notas;

    public Aluno(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
        this.pos = false;
        this.notas = new ArrayList<>();
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isPos() {
        return pos;
    }

    public void eleva() {
        pos = true;
    }

    public void avalia(Nota nota) {
        notas.add(nota);
    }

    public boolean reprova() {
        double m = 0;
        if (!notas.isEmpty()) {
            for (Nota nota : notas) {
                if (nota.isConceitual()) {
                    m += nota.valorConceitual();
                } else {
                    m += nota.valor();
                }
            }
            m /= notas.size();
        }
        if (pos) {
            return m < 7;
        }
        return m < 5;
    }
}
