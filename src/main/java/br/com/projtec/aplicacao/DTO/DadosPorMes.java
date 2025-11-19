package br.com.projtec.aplicacao.DTO;

class DadosPorMes {
    private int mes;
    private long contagem;

    public DadosPorMes(int mes, long contagem) {
        this.mes = mes;
        this.contagem = contagem;
    }

	public int getMes() {
		return mes;
	}

	public void setMes(int mes) {
		this.mes = mes;
	}

	public long getContagem() {
		return contagem;
	}

	public void setContagem(long contagem) {
		this.contagem = contagem;
	}

    
}
