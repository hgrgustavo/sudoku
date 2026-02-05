package br.com.dio.model;

public enum GameStatus {
    NOT_STARTED("NÃO INICIADO"),
    INCOMPLETE("INCOMPLETO"),
    COMPLETE("COMPLETO");

    private String label;

    GameStatus(final String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
