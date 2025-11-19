package br.com.projtec.aplicacao.DTO;

public class DadosDTO {
	private int eletricaJaneiro = 0;
	private int eletricaFevereiro = 0;
	private int eletricaMarco = 0;
	private int eletricaAbril = 0;
	private int eletricaMaio = 0;
	private int eletricaJunho = 0;
	private int eletricaJulho = 0;
	private int eletricaAgosto = 0;
	private int eletricaSetembro = 0;
	private int eletricaOutubro = 0;
	private int eletricaNovembro = 0;
	private int eletricaDezembro = 0;

	private int eletronicaJaneiro = 0;
	private int eletronicaFevereiro = 0;
	private int eletronicaMarco = 0;
	private int eletronicaAbril = 0;
	private int eletronicaMaio = 0;
	private int eletronicaJunho = 0;
	private int eletronicaJulho = 0;
	private int eletronicaAgosto = 0;
	private int eletronicaSetembro = 0;
	private int eletronicaOutubro = 0;
	private int eletronicaNovembro = 0;
	private int eletronicaDezembro = 0;

	private int hidraulicaJaneiro = 0;
	private int hidraulicaFevereiro = 0;
	private int hidraulicaMarco = 0;
	private int hidraulicaAbril = 0;
	private int hidraulicaMaio = 0;
	private int hidraulicaJunho = 0;
	private int hidraulicaJulho = 0;
	private int hidraulicaAgosto = 0;
	private int hidraulicaSetembro = 0;
	private int hidraulicaOutubro = 0;
	private int hidraulicaNovembro = 0;
	private int hidraulicaDezembro = 0;

	private int mecanicaJaneiro = 0;
	private int mecanicaFevereiro = 0;
	private int mecanicaMarco = 0;
	private int mecanicaAbril = 0;
	private int mecanicaMaio = 0;
	private int mecanicaJunho = 0;
	private int mecanicaJulho = 0;
	private int mecanicaAgosto = 0;
	private int mecanicaSetembro = 0;
	private int mecanicaOutubro = 0;
	private int mecanicaNovembro = 0;
	private int mecanicaDezembro = 0;

	private int serralheiroJaneiro = 0;
	private int serralheiroFevereiro = 0;
	private int serralheiroMarco = 0;
	private int serralheiroAbril = 0;
	private int serralheiroMaio = 0;
	private int serralheiroJunho = 0;
	private int serralheiroJulho = 0;
	private int serralheiroAgosto = 0;
	private int serralheiroSetembro = 0;
	private int serralheiroOutubro = 0;
	private int serralheiroNovembro = 0;
	private int serralheiroDezembro = 0;
	
	private Long totalMaquinas;
	private Long maquinasEmManutencao;
	private Long solicitacaoFinalizadasNoMes;
	private Long solicitacaoEmAberta;

	private Long solicitacaoEmAbertaEletrica;
	private Long solicitacaoEmAbertaMecanica;
	private Long solicitacaoEmAbertaHidraulica;
	private Long solicitacaoEmAbertaEletronica;
	private Long solicitacaoEmAbertaSerralheria;

	private Long totalAberturaChamado;
	private Long totalPriorizacaoDistribuicao;
	private Long totalAtribuicao;
	private Long totalAguardandoAtendimento;
	private Long totalEmAtendimento;
	private Long totalTranferenciaOutaArea;
	private Long totalAguardandoTeste;
	private Long totalAtendimentoConcluido;

	public DadosDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DadosDTO(int eletricaJaneiro, int eletricaFevereiro, int eletricaMarco, int eletricaAbril, int eletricaMaio,
			int eletricaJunho, int eletricaJulho, int eletricaAgosto, int eletricaSetembro, int eletricaOutubro,
			int eletricaNovembro, int eletricaDezembro, int eletronicaJaneiro, int eletronicaFevereiro,
			int eletronicaMarco, int eletronicaAbril, int eletronicaMaio, int eletronicaJunho, int eletronicaJulho,
			int eletronicaAgosto, int eletronicaSetembro, int eletronicaOutubro, int eletronicaNovembro,
			int eletronicaDezembro, int hidraulicaJaneiro, int hidraulicaFevereiro, int hidraulicaMarco,
			int hidraulicaAbril, int hidraulicaMaio, int hidraulicaJunho, int hidraulicaJulho, int hidraulicaAgosto,
			int hidraulicaSetembro, int hidraulicaOutubro, int hidraulicaNovembro, int hidraulicaDezembro,
			int mecanicaJaneiro, int mecanicaFevereiro, int mecanicaMarco, int mecanicaAbril, int mecanicaMaio,
			int mecanicaJunho, int mecanicaJulho, int mecanicaAgosto, int mecanicaSetembro, int mecanicaOutubro,
			int mecanicaNovembro, int mecanicaDezembro, int serralheiroJaneiro, int serralheiroFevereiro,
			int serralheiroMarco, int serralheiroAbril, int serralheiroMaio, int serralheiroJunho, int serralheiroJulho,
			int serralheiroAgosto, int serralheiroSetembro, int serralheiroOutubro, int serralheiroNovembro,
			int serralheiroDezembro, Long totalMaquinas, Long maquinasEmManutencao, Long solicitacaoFinalizadasNoMes,
			Long solicitacaoEmAberta, Long solicitacaoEmAbertaEletrica, Long solicitacaoEmAbertaMecanica,
			Long solicitacaoEmAbertaHidraulica, Long solicitacaoEmAbertaEletronica, Long solicitacaoEmAbertaSerralheria,
			Long totalAberturaChamado, Long totalPriorizacaoDistribuicao, Long totalAtribuicao,
			Long totalAguardandoAtendimento, Long totalEmAtendimento, Long totalTranferenciaOutaArea,
			Long totalAguardandoTeste, Long totalAtendimentoConcluido) {
		super();
		this.eletricaJaneiro = eletricaJaneiro;
		this.eletricaFevereiro = eletricaFevereiro;
		this.eletricaMarco = eletricaMarco;
		this.eletricaAbril = eletricaAbril;
		this.eletricaMaio = eletricaMaio;
		this.eletricaJunho = eletricaJunho;
		this.eletricaJulho = eletricaJulho;
		this.eletricaAgosto = eletricaAgosto;
		this.eletricaSetembro = eletricaSetembro;
		this.eletricaOutubro = eletricaOutubro;
		this.eletricaNovembro = eletricaNovembro;
		this.eletricaDezembro = eletricaDezembro;
		this.eletronicaJaneiro = eletronicaJaneiro;
		this.eletronicaFevereiro = eletronicaFevereiro;
		this.eletronicaMarco = eletronicaMarco;
		this.eletronicaAbril = eletronicaAbril;
		this.eletronicaMaio = eletronicaMaio;
		this.eletronicaJunho = eletronicaJunho;
		this.eletronicaJulho = eletronicaJulho;
		this.eletronicaAgosto = eletronicaAgosto;
		this.eletronicaSetembro = eletronicaSetembro;
		this.eletronicaOutubro = eletronicaOutubro;
		this.eletronicaNovembro = eletronicaNovembro;
		this.eletronicaDezembro = eletronicaDezembro;
		this.hidraulicaJaneiro = hidraulicaJaneiro;
		this.hidraulicaFevereiro = hidraulicaFevereiro;
		this.hidraulicaMarco = hidraulicaMarco;
		this.hidraulicaAbril = hidraulicaAbril;
		this.hidraulicaMaio = hidraulicaMaio;
		this.hidraulicaJunho = hidraulicaJunho;
		this.hidraulicaJulho = hidraulicaJulho;
		this.hidraulicaAgosto = hidraulicaAgosto;
		this.hidraulicaSetembro = hidraulicaSetembro;
		this.hidraulicaOutubro = hidraulicaOutubro;
		this.hidraulicaNovembro = hidraulicaNovembro;
		this.hidraulicaDezembro = hidraulicaDezembro;
		this.mecanicaJaneiro = mecanicaJaneiro;
		this.mecanicaFevereiro = mecanicaFevereiro;
		this.mecanicaMarco = mecanicaMarco;
		this.mecanicaAbril = mecanicaAbril;
		this.mecanicaMaio = mecanicaMaio;
		this.mecanicaJunho = mecanicaJunho;
		this.mecanicaJulho = mecanicaJulho;
		this.mecanicaAgosto = mecanicaAgosto;
		this.mecanicaSetembro = mecanicaSetembro;
		this.mecanicaOutubro = mecanicaOutubro;
		this.mecanicaNovembro = mecanicaNovembro;
		this.mecanicaDezembro = mecanicaDezembro;
		this.serralheiroJaneiro = serralheiroJaneiro;
		this.serralheiroFevereiro = serralheiroFevereiro;
		this.serralheiroMarco = serralheiroMarco;
		this.serralheiroAbril = serralheiroAbril;
		this.serralheiroMaio = serralheiroMaio;
		this.serralheiroJunho = serralheiroJunho;
		this.serralheiroJulho = serralheiroJulho;
		this.serralheiroAgosto = serralheiroAgosto;
		this.serralheiroSetembro = serralheiroSetembro;
		this.serralheiroOutubro = serralheiroOutubro;
		this.serralheiroNovembro = serralheiroNovembro;
		this.serralheiroDezembro = serralheiroDezembro;
		this.totalMaquinas = totalMaquinas;
		this.maquinasEmManutencao = maquinasEmManutencao;
		this.solicitacaoFinalizadasNoMes = solicitacaoFinalizadasNoMes;
		this.solicitacaoEmAberta = solicitacaoEmAberta;
		this.solicitacaoEmAbertaEletrica = solicitacaoEmAbertaEletrica;
		this.solicitacaoEmAbertaMecanica = solicitacaoEmAbertaMecanica;
		this.solicitacaoEmAbertaHidraulica = solicitacaoEmAbertaHidraulica;
		this.solicitacaoEmAbertaEletronica = solicitacaoEmAbertaEletronica;
		this.solicitacaoEmAbertaSerralheria = solicitacaoEmAbertaSerralheria;

		this.totalAberturaChamado = totalAberturaChamado;
		this.totalPriorizacaoDistribuicao = totalPriorizacaoDistribuicao;
		this.totalAtribuicao = totalAtribuicao;
		this.totalAguardandoAtendimento = totalAguardandoAtendimento;
		this.totalEmAtendimento = totalEmAtendimento;
		this.totalTranferenciaOutaArea = totalTranferenciaOutaArea;
		this.totalAguardandoTeste = totalAguardandoTeste;
		this.totalAtendimentoConcluido = totalAtendimentoConcluido;

	}

	public int getEletricaJaneiro() {
		return eletricaJaneiro;
	}

	public void setEletricaJaneiro(int eletricaJaneiro) {
		this.eletricaJaneiro = eletricaJaneiro;
	}

	public int getEletricaFevereiro() {
		return eletricaFevereiro;
	}

	public void setEletricaFevereiro(int eletricaFevereiro) {
		this.eletricaFevereiro = eletricaFevereiro;
	}

	public int getEletricaMarco() {
		return eletricaMarco;
	}

	public void setEletricaMarco(int eletricaMarco) {
		this.eletricaMarco = eletricaMarco;
	}

	public int getEletricaAbril() {
		return eletricaAbril;
	}

	public void setEletricaAbril(int eletricaAbril) {
		this.eletricaAbril = eletricaAbril;
	}

	public int getEletricaMaio() {
		return eletricaMaio;
	}

	public void setEletricaMaio(int eletricaMaio) {
		this.eletricaMaio = eletricaMaio;
	}

	public int getEletricaJunho() {
		return eletricaJunho;
	}

	public void setEletricaJunho(int eletricaJunho) {
		this.eletricaJunho = eletricaJunho;
	}

	public int getEletricaJulho() {
		return eletricaJulho;
	}

	public void setEletricaJulho(int eletricaJulho) {
		this.eletricaJulho = eletricaJulho;
	}

	public int getEletricaAgosto() {
		return eletricaAgosto;
	}

	public void setEletricaAgosto(int eletricaAgosto) {
		this.eletricaAgosto = eletricaAgosto;
	}

	public int getEletricaSetembro() {
		return eletricaSetembro;
	}

	public void setEletricaSetembro(int eletricaSetembro) {
		this.eletricaSetembro = eletricaSetembro;
	}

	public int getEletricaOutubro() {
		return eletricaOutubro;
	}

	public void setEletricaOutubro(int eletricaOutubro) {
		this.eletricaOutubro = eletricaOutubro;
	}

	public int getEletricaNovembro() {
		return eletricaNovembro;
	}

	public void setEletricaNovembro(int eletricaNovembro) {
		this.eletricaNovembro = eletricaNovembro;
	}

	public int getEletricaDezembro() {
		return eletricaDezembro;
	}

	public void setEletricaDezembro(int eletricaDezembro) {
		this.eletricaDezembro = eletricaDezembro;
	}

	public int getEletronicaJaneiro() {
		return eletronicaJaneiro;
	}

	public void setEletronicaJaneiro(int eletronicaJaneiro) {
		this.eletronicaJaneiro = eletronicaJaneiro;
	}

	public int getEletronicaFevereiro() {
		return eletronicaFevereiro;
	}

	public void setEletronicaFevereiro(int eletronicaFevereiro) {
		this.eletronicaFevereiro = eletronicaFevereiro;
	}

	public int getEletronicaMarco() {
		return eletronicaMarco;
	}

	public void setEletronicaMarco(int eletronicaMarco) {
		this.eletronicaMarco = eletronicaMarco;
	}

	public int getEletronicaAbril() {
		return eletronicaAbril;
	}

	public void setEletronicaAbril(int eletronicaAbril) {
		this.eletronicaAbril = eletronicaAbril;
	}

	public int getEletronicaMaio() {
		return eletronicaMaio;
	}

	public void setEletronicaMaio(int eletronicaMaio) {
		this.eletronicaMaio = eletronicaMaio;
	}

	public int getEletronicaJunho() {
		return eletronicaJunho;
	}

	public void setEletronicaJunho(int eletronicaJunho) {
		this.eletronicaJunho = eletronicaJunho;
	}

	public int getEletronicaJulho() {
		return eletronicaJulho;
	}

	public void setEletronicaJulho(int eletronicaJulho) {
		this.eletronicaJulho = eletronicaJulho;
	}

	public int getEletronicaAgosto() {
		return eletronicaAgosto;
	}

	public void setEletronicaAgosto(int eletronicaAgosto) {
		this.eletronicaAgosto = eletronicaAgosto;
	}

	public int getEletronicaSetembro() {
		return eletronicaSetembro;
	}

	public void setEletronicaSetembro(int eletronicaSetembro) {
		this.eletronicaSetembro = eletronicaSetembro;
	}

	public int getEletronicaOutubro() {
		return eletronicaOutubro;
	}

	public void setEletronicaOutubro(int eletronicaOutubro) {
		this.eletronicaOutubro = eletronicaOutubro;
	}

	public int getEletronicaNovembro() {
		return eletronicaNovembro;
	}

	public void setEletronicaNovembro(int eletronicaNovembro) {
		this.eletronicaNovembro = eletronicaNovembro;
	}

	public int getEletronicaDezembro() {
		return eletronicaDezembro;
	}

	public void setEletronicaDezembro(int eletronicaDezembro) {
		this.eletronicaDezembro = eletronicaDezembro;
	}

	public int getHidraulicaJaneiro() {
		return hidraulicaJaneiro;
	}

	public void setHidraulicaJaneiro(int hidraulicaJaneiro) {
		this.hidraulicaJaneiro = hidraulicaJaneiro;
	}

	public int getHidraulicaFevereiro() {
		return hidraulicaFevereiro;
	}

	public void setHidraulicaFevereiro(int hidraulicaFevereiro) {
		this.hidraulicaFevereiro = hidraulicaFevereiro;
	}

	public int getHidraulicaMarco() {
		return hidraulicaMarco;
	}

	public void setHidraulicaMarco(int hidraulicaMarco) {
		this.hidraulicaMarco = hidraulicaMarco;
	}

	public int getHidraulicaAbril() {
		return hidraulicaAbril;
	}

	public void setHidraulicaAbril(int hidraulicaAbril) {
		this.hidraulicaAbril = hidraulicaAbril;
	}

	public int getHidraulicaMaio() {
		return hidraulicaMaio;
	}

	public void setHidraulicaMaio(int hidraulicaMaio) {
		this.hidraulicaMaio = hidraulicaMaio;
	}

	public int getHidraulicaJunho() {
		return hidraulicaJunho;
	}

	public void setHidraulicaJunho(int hidraulicaJunho) {
		this.hidraulicaJunho = hidraulicaJunho;
	}

	public int getHidraulicaJulho() {
		return hidraulicaJulho;
	}

	public void setHidraulicaJulho(int hidraulicaJulho) {
		this.hidraulicaJulho = hidraulicaJulho;
	}

	public int getHidraulicaAgosto() {
		return hidraulicaAgosto;
	}

	public void setHidraulicaAgosto(int hidraulicaAgosto) {
		this.hidraulicaAgosto = hidraulicaAgosto;
	}

	public int getHidraulicaSetembro() {
		return hidraulicaSetembro;
	}

	public void setHidraulicaSetembro(int hidraulicaSetembro) {
		this.hidraulicaSetembro = hidraulicaSetembro;
	}

	public int getHidraulicaOutubro() {
		return hidraulicaOutubro;
	}

	public void setHidraulicaOutubro(int hidraulicaOutubro) {
		this.hidraulicaOutubro = hidraulicaOutubro;
	}

	public int getHidraulicaNovembro() {
		return hidraulicaNovembro;
	}

	public void setHidraulicaNovembro(int hidraulicaNovembro) {
		this.hidraulicaNovembro = hidraulicaNovembro;
	}

	public int getHidraulicaDezembro() {
		return hidraulicaDezembro;
	}

	public void setHidraulicaDezembro(int hidraulicaDezembro) {
		this.hidraulicaDezembro = hidraulicaDezembro;
	}

	public int getMecanicaJaneiro() {
		return mecanicaJaneiro;
	}

	public void setMecanicaJaneiro(int mecanicaJaneiro) {
		this.mecanicaJaneiro = mecanicaJaneiro;
	}

	public int getMecanicaFevereiro() {
		return mecanicaFevereiro;
	}

	public void setMecanicaFevereiro(int mecanicaFevereiro) {
		this.mecanicaFevereiro = mecanicaFevereiro;
	}

	public int getMecanicaMarco() {
		return mecanicaMarco;
	}

	public void setMecanicaMarco(int mecanicaMarco) {
		this.mecanicaMarco = mecanicaMarco;
	}

	public int getMecanicaAbril() {
		return mecanicaAbril;
	}

	public void setMecanicaAbril(int mecanicaAbril) {
		this.mecanicaAbril = mecanicaAbril;
	}

	public int getMecanicaMaio() {
		return mecanicaMaio;
	}

	public void setMecanicaMaio(int mecanicaMaio) {
		this.mecanicaMaio = mecanicaMaio;
	}

	public int getMecanicaJunho() {
		return mecanicaJunho;
	}

	public void setMecanicaJunho(int mecanicaJunho) {
		this.mecanicaJunho = mecanicaJunho;
	}

	public int getMecanicaJulho() {
		return mecanicaJulho;
	}

	public void setMecanicaJulho(int mecanicaJulho) {
		this.mecanicaJulho = mecanicaJulho;
	}

	public int getMecanicaAgosto() {
		return mecanicaAgosto;
	}

	public void setMecanicaAgosto(int mecanicaAgosto) {
		this.mecanicaAgosto = mecanicaAgosto;
	}

	public int getMecanicaSetembro() {
		return mecanicaSetembro;
	}

	public void setMecanicaSetembro(int mecanicaSetembro) {
		this.mecanicaSetembro = mecanicaSetembro;
	}

	public int getMecanicaOutubro() {
		return mecanicaOutubro;
	}

	public void setMecanicaOutubro(int mecanicaOutubro) {
		this.mecanicaOutubro = mecanicaOutubro;
	}

	public int getMecanicaNovembro() {
		return mecanicaNovembro;
	}

	public void setMecanicaNovembro(int mecanicaNovembro) {
		this.mecanicaNovembro = mecanicaNovembro;
	}

	public int getMecanicaDezembro() {
		return mecanicaDezembro;
	}

	public void setMecanicaDezembro(int mecanicaDezembro) {
		this.mecanicaDezembro = mecanicaDezembro;
	}

	public int getSerralheiroJaneiro() {
		return serralheiroJaneiro;
	}

	public void setSerralheiroJaneiro(int serralheiroJaneiro) {
		this.serralheiroJaneiro = serralheiroJaneiro;
	}

	public int getSerralheiroFevereiro() {
		return serralheiroFevereiro;
	}

	public void setSerralheiroFevereiro(int serralheiroFevereiro) {
		this.serralheiroFevereiro = serralheiroFevereiro;
	}

	public int getSerralheiroMarco() {
		return serralheiroMarco;
	}

	public void setSerralheiroMarco(int serralheiroMarco) {
		this.serralheiroMarco = serralheiroMarco;
	}

	public int getSerralheiroAbril() {
		return serralheiroAbril;
	}

	public void setSerralheiroAbril(int serralheiroAbril) {
		this.serralheiroAbril = serralheiroAbril;
	}

	public int getSerralheiroMaio() {
		return serralheiroMaio;
	}

	public void setSerralheiroMaio(int serralheiroMaio) {
		this.serralheiroMaio = serralheiroMaio;
	}

	public int getSerralheiroJunho() {
		return serralheiroJunho;
	}

	public void setSerralheiroJunho(int serralheiroJunho) {
		this.serralheiroJunho = serralheiroJunho;
	}

	public int getSerralheiroJulho() {
		return serralheiroJulho;
	}

	public void setSerralheiroJulho(int serralheiroJulho) {
		this.serralheiroJulho = serralheiroJulho;
	}

	public int getSerralheiroAgosto() {
		return serralheiroAgosto;
	}

	public void setSerralheiroAgosto(int serralheiroAgosto) {
		this.serralheiroAgosto = serralheiroAgosto;
	}

	public int getSerralheiroSetembro() {
		return serralheiroSetembro;
	}

	public void setSerralheiroSetembro(int serralheiroSetembro) {
		this.serralheiroSetembro = serralheiroSetembro;
	}

	public int getSerralheiroOutubro() {
		return serralheiroOutubro;
	}

	public void setSerralheiroOutubro(int serralheiroOutubro) {
		this.serralheiroOutubro = serralheiroOutubro;
	}

	public int getSerralheiroNovembro() {
		return serralheiroNovembro;
	}

	public void setSerralheiroNovembro(int serralheiroNovembro) {
		this.serralheiroNovembro = serralheiroNovembro;
	}

	public int getSerralheiroDezembro() {
		return serralheiroDezembro;
	}

	public void setSerralheiroDezembro(int serralheiroDezembro) {
		this.serralheiroDezembro = serralheiroDezembro;
	}

	public Long getTotalMaquinas() {
		return totalMaquinas;
	}

	public void setTotalMaquinas(Long totalMaquinas) {
		this.totalMaquinas = totalMaquinas;
	}

	public Long getMaquinasEmManutencao() {
		return maquinasEmManutencao;
	}

	public void setMaquinasEmManutencao(Long maquinasEmManutencao) {
		this.maquinasEmManutencao = maquinasEmManutencao;
	}

	public Long getSolicitacaoFinalizadasNoMes() {
		return solicitacaoFinalizadasNoMes;
	}

	public void setSolicitacaoFinalizadasNoMes(Long solicitacaoFinalizadasNoMes) {
		this.solicitacaoFinalizadasNoMes = solicitacaoFinalizadasNoMes;
	}

	public Long getSolicitacaoEmAberta() {
		return solicitacaoEmAberta;
	}

	public void setSolicitacaoEmAberta(Long solicitacaoEmAbertaNoMes) {
		this.solicitacaoEmAberta = solicitacaoEmAbertaNoMes;
	}

	public Long getSolicitacaoEmAbertaEletrica() {
		return solicitacaoEmAbertaEletrica;
	}

	public void setSolicitacaoEmAbertaEletrica(Long solicitacaoEmAbertaEletrica) {
		this.solicitacaoEmAbertaEletrica = solicitacaoEmAbertaEletrica;
	}

	public Long getSolicitacaoEmAbertaMecanica() {
		return solicitacaoEmAbertaMecanica;
	}

	public void setSolicitacaoEmAbertaMecanica(Long solicitacaoEmAbertaMecanica) {
		this.solicitacaoEmAbertaMecanica = solicitacaoEmAbertaMecanica;
	}

	public Long getSolicitacaoEmAbertaHidraulica() {
		return solicitacaoEmAbertaHidraulica;
	}

	public void setSolicitacaoEmAbertaHidraulica(Long solicitacaoEmAbertaHidraulica) {
		this.solicitacaoEmAbertaHidraulica = solicitacaoEmAbertaHidraulica;
	}

	public Long getSolicitacaoEmAbertaEletronica() {
		return solicitacaoEmAbertaEletronica;
	}

	public void setSolicitacaoEmAbertaEletronica(Long solicitacaoEmAbertaEletronica) {
		this.solicitacaoEmAbertaEletronica = solicitacaoEmAbertaEletronica;
	}

	public Long getSolicitacaoEmAbertaSerralheria() {
		return solicitacaoEmAbertaSerralheria;
	}

	public void setSolicitacaoEmAbertaSerralheria(Long solicitacaoEmAbertaSerralheria) {
		this.solicitacaoEmAbertaSerralheria = solicitacaoEmAbertaSerralheria;
	}

	public Long getTotalAberturaChamado() {
		return totalAberturaChamado;
	}

	public void setTotalAberturaChamado(Long totalAberturaChamado) {
		this.totalAberturaChamado = totalAberturaChamado;
	}

	public Long getTotalPriorizacaoDistribuicao() {
		return totalPriorizacaoDistribuicao;
	}

	public void setTotalPriorizacaoDistribuicao(Long totalPriorizacaoDistribuicao) {
		this.totalPriorizacaoDistribuicao = totalPriorizacaoDistribuicao;
	}

	public Long getTotalAtribuicao() {
		return totalAtribuicao;
	}

	public void setTotalAtribuicao(Long totalAtribuicao) {
		this.totalAtribuicao = totalAtribuicao;
	}

	public Long getTotalAguardandoAtendimento() {
		return totalAguardandoAtendimento;
	}

	public void setTotalAguardandoAtendimento(Long totalAguardandoAtendimento) {
		this.totalAguardandoAtendimento = totalAguardandoAtendimento;
	}

	public Long getTotalEmAtendimento() {
		return totalEmAtendimento;
	}

	public void setTotalEmAtendimento(Long totalEmAtendimento) {
		this.totalEmAtendimento = totalEmAtendimento;
	}

	public Long getTotalTranferenciaOutaArea() {
		return totalTranferenciaOutaArea;
	}

	public void setTotalTranferenciaOutaArea(Long totalTranferenciaOutaArea) {
		this.totalTranferenciaOutaArea = totalTranferenciaOutaArea;
	}

	public Long getTotalAguardandoTeste() {
		return totalAguardandoTeste;
	}

	public void setTotalAguardandoTeste(Long totalAguardandoTeste) {
		this.totalAguardandoTeste = totalAguardandoTeste;
	}

	public Long getTotalAtendimentoConcluido() {
		return totalAtendimentoConcluido;
	}

	public void setTotalAtendimentoConcluido(Long totalAtendimentoConcluido) {
		this.totalAtendimentoConcluido = totalAtendimentoConcluido;
	}

}