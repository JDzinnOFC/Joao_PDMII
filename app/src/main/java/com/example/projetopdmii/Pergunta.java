package com.example.projetopdmii;

public class Pergunta {
    private String pergunta;
    private String opcaoA;
    private String opcaoB;
    private String opcaoC;
    private String opcaoD;
    private String gabarito;

    public Pergunta() {
    }

    public Pergunta(String pergunta, String opcaoA, String opcaoB, String opcaoC, String opcaoD, String gabarito) {
        this.pergunta = pergunta;
        this.opcaoA = opcaoA;
        this.opcaoB = opcaoB;
        this.opcaoC = opcaoC;
        this.opcaoD = opcaoD;
        this.gabarito = gabarito;
    }

    public String getPergunta() {
        return pergunta;
    }

    public void setPergunta(String pergunta) {
        this.pergunta = pergunta;
    }

    public String getOpcaoA() {
        return opcaoA;
    }

    public void setOpcaoA(String opcaoA) {
        this.opcaoA = opcaoA;
    }

    public String getOpcaoB() {
        return opcaoB;
    }

    public void setOpcaoB(String opcaoB) {
        this.opcaoB = opcaoB;
    }

    public String getOpcaoC() {
        return opcaoC;
    }

    public void setOpcaoC(String opcaoC) {
        this.opcaoC = opcaoC;
    }

    public String getOpcaoD() {
        return opcaoD;
    }

    public void setOpcaoD(String opcaoD) {
        this.opcaoD = opcaoD;
    }

    public String getGabarito() {
        return gabarito;
    }

    public void setGabarito(String gabarito) {
        this.gabarito = gabarito;
    }

    public void embaralharOpcoes() {
        String respostaCerta;
        if ("A".equalsIgnoreCase(gabarito) || "0".equalsIgnoreCase(gabarito)) {
            respostaCerta = opcaoA;
        } else if ("B".equalsIgnoreCase(gabarito) || "1".equalsIgnoreCase(gabarito)) {
            respostaCerta = opcaoB;
        } else if ("C".equalsIgnoreCase(gabarito) || "2".equalsIgnoreCase(gabarito)) {
            respostaCerta = opcaoC;
        } else {
            respostaCerta = opcaoD;
        }

        java.util.List<String> opcoes = new java.util.ArrayList<>();
        opcoes.add(opcaoA);
        opcoes.add(opcaoB);
        opcoes.add(opcaoC);
        opcoes.add(opcaoD);

        java.util.Collections.shuffle(opcoes);

        this.opcaoA = opcoes.get(0);
        this.opcaoB = opcoes.get(1);
        this.opcaoC = opcoes.get(2);
        this.opcaoD = opcoes.get(3);

        if (opcaoA.equals(respostaCerta)) {
            this.gabarito = "A";
        } else if (opcaoB.equals(respostaCerta)) {
            this.gabarito = "B";
        } else if (opcaoC.equals(respostaCerta)) {
            this.gabarito = "C";
        } else {
            this.gabarito = "D";
        }
    }
}