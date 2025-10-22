package com.turmab.helpdesk.domain.enums;

/**
 * Define os níveis de prioridade de um chamado (BAIXA, MEDIA, ALTA),
 * cada um com seu código e descrição.
 */
public enum Prioridade {

    BAIXA(0, "BAIXA"),
    MEDIA(1, "MEDIA"),
    ALTA(2, "ALTA");

    private Integer codigo;
    private String descricao;

    private Prioridade(Integer codigo, String descricao) {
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
     * Esse método converte um número (0, 1 ou 2) para a Prioridade correspondente.
     * Por exemplo, se você passar o número 2, ele retorna Prioridade.ALTA.
     * Se o número não for um dos válidos, ele avisa que deu erro.
     */
    public static Prioridade toEnum(Integer cod) {
        if (cod == null) {
            return null;
        }
        for (Prioridade x : Prioridade.values()) {
            if (cod.equals(x.getCodigo())) {
                return x;
            }
        }
        throw new IllegalArgumentException("Prioridade Inválida: " + cod);
    }
}