package util;

public class ValidacaoUtil {

	// Valida CPF formatado (000.000.000-00)
	public static boolean validarCpf(String cpf) {
		if (cpf == null)
			return false;
		if (cpf.length() != 14)
			return false;
		if (cpf.charAt(3) != '.' || cpf.charAt(7) != '.' || cpf.charAt(11) != '-')
			return false;
		return true;
	}

	// Extrai apenas números do telefone
	public static String extrairNumerosTelefone(String telefone) {
		if (telefone == null)
			return "";

		StringBuilder numeros = new StringBuilder();
		for (int i = 0; i < telefone.length(); i++) {
			char c = telefone.charAt(i);
			if (c >= '0' && c <= '9') {
				numeros.append(c);
			}
		}
		return numeros.toString();
	}

	// Valida os números do telefone (11 dígitos)
	public static boolean validarNumerosTelefone(String numeros) {
		if (numeros == null)
			return false;
		if (numeros.length() != 11)
			return false;
		if (numeros.substring(0, 2).equals("00"))
			return false;
		if (numeros.charAt(2) != '9')
			return false;
		return true;
	}

	// Valida telefone COMPLETO (formato + números)
	public static boolean validarTelefone(String telefone) {
		if (telefone == null)
			return false;

		// Extrai os números
		String numeros = extrairNumerosTelefone(telefone);

		// Valida os números
		return validarNumerosTelefone(numeros);
	}

	// Valida email
	public static boolean validarEmail(String email) {
		if (email == null)
			return false;
		if (!email.contains("@"))
			return false;
		if (!email.contains("."))
			return false;
		if (email.length() < 5)
			return false;
		return true;
	}

	// Valida senha
	public static boolean validarSenha(String senha) {
		if (senha == null)
			return false;
		if (senha.length() < 8)
			return false;

		boolean temMaiuscula = false;
		boolean temNumero = false;

		for (int i = 0; i < senha.length(); i++) {
			char c = senha.charAt(i);
			if (c >= 'A' && c <= 'Z')
				temMaiuscula = true;
			if (c >= '0' && c <= '9')
				temNumero = true;
		}

		return temMaiuscula && temNumero;
	}
}