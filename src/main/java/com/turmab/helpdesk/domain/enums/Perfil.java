package com.turmab.helpdesk.domain.enums;

/**
 * Define os tipos de usuário que a gente tem no sistema (ADMIN, CLIENTE, TECNICO).
 * Cada um tem um código (0, 1, 2) e uma descrição que o Spring Security usa
 * pra saber quem pode fazer o quê no sistema.
 */
public enum Perfil {
	
	ADMIN(0, "ROLE_ADMIN"),
	CLIENTE(1, "ROLE_CLIENTE"),
	TECNICO(2, "ROLE_TECNICO");
	
	private Integer codigo;
	private String descricao;
	
	private Perfil(Integer codigo, String descricao) {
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
	 * Define os tipos de usuário que a gente tem no sistema (ADMIN, CLIENTE, TECNICO).
	 * Cada um tem um código (0, 1, 2) e uma descrição que o Spring Security usa
	 * pra saber quem pode fazer o quê no sistema.
	 */
	public static Perfil toEnum(Integer codigo) {
		if(codigo == null) {
			return null;
		}
		
		for(Perfil x : Perfil.values()) {
			if(codigo.equals(x.getCodigo())) {
				return x;
			}
		}
		
		throw new IllegalArgumentException("Perfil Inválido: " + codigo);
	}
}