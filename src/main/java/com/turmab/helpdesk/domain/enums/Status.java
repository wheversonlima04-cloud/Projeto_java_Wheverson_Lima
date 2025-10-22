package com.turmab.helpdesk.domain.enums;

/**
 * Define os estágios de um chamado (ABERTO, ANDAMENTO, ENCERRADO),
 * cada um com seu código e descrição.
 */
public enum Status {

    ABERTO(0, "ABERTO"),
    ANDAMENTO(1, "ANDAMENTO"),
    ENCERRADO(2, "ENCERRADO");

    private Integer codigo;
    private String descricao;

    private Status(Integer codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    /**
     * Esse método converte um número (0, 1 ou 2) para o Status correspondente.
     * Por exemplo, se você passar o número 1, ele retorna Status.ANDAMENTO.
     * Se o número não for um dos válidos, ele avisa que deu erro.
     */
    public static Status toEnum(Integer cod) {
        if (cod == null) {
            return null;
        }
        for (Status x : Status.values()) {
            if (cod.equals(x.getCodigo())) {
                return x;
            }
        }
        throw new IllegalArgumentException("Status Inválido: " + cod);
    }
}