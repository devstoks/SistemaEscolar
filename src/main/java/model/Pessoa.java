package model;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@MappedSuperclass
public abstract class Pessoa {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected long id;

	@Column(length = 100, nullable = false)
	protected String nome;

	@Column(length = 10)
	protected String dataNascimento;

	@Column(unique = true, length = 14)
	protected String cpf;

	@Column(length = 15)
	protected String telefone;

	@Column(length = 100)
	protected String email;

	@Column(length = 50)
	protected String cidade;

	@Column(length = 2)
	protected String estado;

	@Column(length = 9)
	protected String cep;

	@Column(length = 200)
	protected String endereco;

	@Column(length = 100)
	protected String senha;

	@Column
	protected int status;

	@Transient
	protected String msg;

	public Pessoa() {
		this.status = 1; // Por padrão, ativo
	}

	public Pessoa(String nome, String cpf, String email, String telefone) {
		this.nome = nome;
		this.cpf = cpf;
		this.email = email;
		this.telefone = telefone;
		this.status = 1;
	}

	// ================= GETTERS E SETTERS ================= //

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome != null ? nome.trim() : null;
	}

	public String getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email != null ? email.toLowerCase().trim() : null;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado != null ? estado.toUpperCase().trim() : null;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	// ================= MÉTODOS DE VALIDAÇÃO ================= //

	/**
	 * Valida se o nome é válido (mínimo 2 caracteres, apenas letras e espaços)
	 */
	public boolean validarNome() {
		if (nome == null || nome.trim().length() < 2) {
			msg = "Nome deve ter pelo menos 2 caracteres";
			return false;
		}

		// Permite letras, espaços, acentos, ç e hífen
		if (!nome.matches("^[A-Za-zÀ-ÖØ-öø-ÿ'\\- ]+$")) {
			msg = "Nome contém caracteres inválidos";
			return false;
		}

		return true;
	}

	/**
	 * Valida CPF (formato 000.000.000-00)
	 */
	public boolean validarCpf() {
		if (cpf == null || cpf.isEmpty()) {
			msg = "CPF é obrigatório";
			return false;
		}

		// Remove caracteres não numéricos
		String cpfLimpo = cpf.replaceAll("\\D", "");

		if (cpfLimpo.length() != 11) {
			msg = "CPF deve conter 11 dígitos";
			return false;
		}

		// Verifica se todos os dígitos são iguais (CPF inválido)
		if (cpfLimpo.matches("(\\d)\\1{10}")) {
			msg = "CPF inválido";
			return false;
		}

		// Validação do CPF (algoritmo)
		try {
			int[] digitos = new int[11];
			for (int i = 0; i < 11; i++) {
				digitos[i] = Integer.parseInt(cpfLimpo.substring(i, i + 1));
			}

			// Primeiro dígito verificador
			int soma = 0;
			for (int i = 0; i < 9; i++) {
				soma += digitos[i] * (10 - i);
			}
			int primeiroDigito = 11 - (soma % 11);
			if (primeiroDigito >= 10)
				primeiroDigito = 0;

			if (digitos[9] != primeiroDigito) {
				msg = "CPF inválido";
				return false;
			}

			// Segundo dígito verificador
			soma = 0;
			for (int i = 0; i < 10; i++) {
				soma += digitos[i] * (11 - i);
			}
			int segundoDigito = 11 - (soma % 11);
			if (segundoDigito >= 10)
				segundoDigito = 0;

			if (digitos[10] != segundoDigito) {
				msg = "CPF inválido";
				return false;
			}

			return true;

		} catch (NumberFormatException e) {
			msg = "CPF inválido";
			return false;
		}
	}

	/**
	 * Valida email
	 */
	public boolean validarEmail() {
		if (email == null || email.isEmpty()) {
			msg = "E-mail é obrigatório";
			return false;
		}

		// Regex para validação de email
		String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
		if (!email.matches(emailRegex)) {
			msg = "E-mail inválido";
			return false;
		}

		return true;
	}

	/**
	 * Valida telefone (formato (XX) XXXXX-XXXX)
	 */
	public boolean validarTelefone() {
		if (telefone == null || telefone.isEmpty()) {
			msg = "Telefone é obrigatório";
			return false;
		}

		// Remove caracteres não numéricos
		String telefoneLimpo = telefone.replaceAll("\\D", "");

		if (telefoneLimpo.length() != 11) {
			msg = "Telefone deve conter 11 dígitos (DDD + 9 + número)";
			return false;
		}

		if (telefoneLimpo.charAt(2) != '9') {
			msg = "Telefone deve começar com 9 (celular)";
			return false;
		}

		return true;
	}

	/**
	 * Valida data de nascimento (idade mínima)
	 */
	public boolean validarDataNascimento(int idadeMinima) {
		if (dataNascimento == null || dataNascimento.isEmpty()) {
			msg = "Data de nascimento é obrigatória";
			return false;
		}

		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			LocalDate dataNasc = LocalDate.parse(dataNascimento, formatter);
			LocalDate hoje = LocalDate.now();

			if (dataNasc.isAfter(hoje)) {
				msg = "Data de nascimento não pode ser futura";
				return false;
			}

			int idade = Period.between(dataNasc, hoje).getYears();

			if (idade < idadeMinima) {
				msg = "Idade mínima é " + idadeMinima + " anos";
				return false;
			}

			return true;

		} catch (DateTimeParseException e) {
			msg = "Data de nascimento inválida (formato esperado: YYYY-MM-DD)";
			return false;
		}
	}

	/**
	 * Valida CEP (formato 00000-000)
	 */
	public boolean validarCep() {
		if (cep == null || cep.isEmpty()) {
			msg = "CEP é obrigatório";
			return false;
		}

		String cepLimpo = cep.replaceAll("\\D", "");

		if (cepLimpo.length() != 8) {
			msg = "CEP deve conter 8 dígitos";
			return false;
		}

		return true;
	}

	/**
	 * Valida senha (mínimo 8 caracteres, com letra maiúscula e número)
	 */
	public boolean validarSenha() {
		if (senha == null || senha.isEmpty()) {
			msg = "Senha é obrigatória";
			return false;
		}

		if (senha.length() < 8) {
			msg = "Senha deve ter pelo menos 8 caracteres";
			return false;
		}

		boolean temMaiuscula = false;
		boolean temNumero = false;

		for (char c : senha.toCharArray()) {
			if (Character.isUpperCase(c))
				temMaiuscula = true;
			if (Character.isDigit(c))
				temNumero = true;
		}

		if (!temMaiuscula) {
			msg = "Senha deve conter pelo menos uma letra maiúscula";
			return false;
		}

		if (!temNumero) {
			msg = "Senha deve conter pelo menos um número";
			return false;
		}

		return true;
	}

	/**
	 * Valida endereço
	 */
	public boolean validarEndereco() {
		if (endereco == null || endereco.trim().isEmpty()) {
			msg = "Endereço é obrigatório";
			return false;
		}

		if (endereco.trim().length() < 3) {
			msg = "Endereço deve ter pelo menos 3 caracteres";
			return false;
		}

		// Verifica se tem pelo menos uma letra
		if (!endereco.matches(".*[A-Za-z].*")) {
			msg = "Endereço deve conter pelo menos uma letra";
			return false;
		}

		return true;
	}

	/**
	 * Valida cidade
	 */
	public boolean validarCidade() {
		if (cidade == null || cidade.trim().isEmpty()) {
			msg = "Cidade é obrigatória";
			return false;
		}

		if (cidade.trim().length() < 3) {
			msg = "Cidade deve ter pelo menos 3 caracteres";
			return false;
		}

		return true;
	}

	/**
	 * Valida estado (UF)
	 */
	public boolean validarEstado() {
		if (estado == null || estado.isEmpty()) {
			msg = "Estado é obrigatório";
			return false;
		}

		if (estado.length() != 2) {
			msg = "Estado deve ter 2 caracteres (UF)";
			return false;
		}

		// Lista de UFs válidas
		String[] ufs = { "AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS", "MG", "PA", "PB", "PR",
				"PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO" };

		for (String uf : ufs) {
			if (uf.equals(estado.toUpperCase())) {
				return true;
			}
		}

		msg = "UF inválida";
		return false;
	}

	/**
	 * Valida todos os campos obrigatórios
	 */
	public boolean validarCamposObrigatorios() {
		return validarNome() && validarCpf() && validarEmail() && validarTelefone() && validarEndereco()
				&& validarCidade() && validarEstado() && validarCep() && validarSenha();
	}

	// ================= MÉTODOS UTILITÁRIOS ================= //

	/**
	 * Formata CPF automaticamente
	 */
	public void formatarCpf() {
		if (cpf != null) {
			String cpfLimpo = cpf.replaceAll("\\D", "");
			if (cpfLimpo.length() == 11) {
				this.cpf = cpfLimpo.substring(0, 3) + "." + cpfLimpo.substring(3, 6) + "." + cpfLimpo.substring(6, 9)
						+ "-" + cpfLimpo.substring(9, 11);
			}
		}
	}

	/**
	 * Formata telefone automaticamente
	 */
	public void formatarTelefone() {
		if (telefone != null) {
			String telLimpo = telefone.replaceAll("\\D", "");
			if (telLimpo.length() == 11) {
				this.telefone = "(" + telLimpo.substring(0, 2) + ") " + telLimpo.substring(2, 7) + "-"
						+ telLimpo.substring(7, 11);
			}
		}
	}

	/**
	 * Formata CEP automaticamente
	 */
	public void formatarCep() {
		if (cep != null) {
			String cepLimpo = cep.replaceAll("\\D", "");
			if (cepLimpo.length() == 8) {
				this.cep = cepLimpo.substring(0, 5) + "-" + cepLimpo.substring(5, 8);
			}
		}
	}

	/**
	 * Formata todos os campos
	 */
	public void formatarCampos() {
		formatarCpf();
		formatarTelefone();
		formatarCep();
		if (nome != null)
			nome = nome.trim();
		if (email != null)
			email = email.toLowerCase().trim();
		if (estado != null)
			estado = estado.toUpperCase().trim();
	}

	/**
	 * Calcula a idade baseado na data de nascimento
	 */
	public int calcularIdade() {
		if (dataNascimento == null || dataNascimento.isEmpty()) {
			return 0;
		}

		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			LocalDate dataNasc = LocalDate.parse(dataNascimento, formatter);
			LocalDate hoje = LocalDate.now();
			return Period.between(dataNasc, hoje).getYears();
		} catch (DateTimeParseException e) {
			return 0;
		}
	}

	/**
	 * Verifica se a pessoa está ativa
	 */
	public boolean isAtivo() {
		return status == 1;
	}

	/**
	 * Ativa a pessoa
	 */
	public void ativar() {
		this.status = 1;
	}

	/**
	 * Desativa a pessoa
	 */
	public void desativar() {
		this.status = 0;
	}

	@Override
	public String toString() {
		return "Pessoa{" + "id=" + id + ", nome='" + nome + '\'' + ", cpf='" + cpf + '\'' + ", email='" + email + '\''
				+ ", status=" + (status == 1 ? "Ativo" : "Inativo") + '}';
	}
}