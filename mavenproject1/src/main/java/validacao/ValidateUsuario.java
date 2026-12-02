package validacao;

import entidades.Usuario;

public class ValidateUsuario {

    public Usuario validacao(String nome, String cpf, String idade, String login,
            String senha, String email, String contato, String dataNasc) throws Exception {

        if (nome == null || nome.trim().isEmpty()) {
            throw new Exception("Erro - Campo vazio: 'Nome'.");
        }
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new Exception("Erro - Campo vazio: 'CPF'.");
        }

        ValidatePessoaFisica validCPF = new ValidatePessoaFisica();
        if (!validCPF.validaCPF(cpf.trim())) {
            throw new Exception("Erro - CPF inválido!");
        }

        if (login == null || login.trim().isEmpty()) {
            throw new Exception("Erro - Campo vazio: 'Login'.");
        }
        if (senha == null || senha.trim().isEmpty()) {
            throw new Exception("Erro - Campo vazio: 'Senha'.");
        }
        if (!validaEmail(email)) {
            throw new Exception("Erro - E-mail inválido! Use o formato exemplo@dominio.com");
        }

        Usuario u = new Usuario();
        u.setNome(nome.trim());
        u.setCpf(cpf.trim());
        u.setIdade(idade);
        u.setLogin(login.trim());
        u.setSenha(senha);
        u.setEmail(email);
        u.setContato(contato);
        u.setDataNasc(dataNasc);

        return u;
    }

    public boolean validaEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        // Exige texto + @ + domínio + ponto + extensão joao@gmail.com
        String regex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        return email.trim().matches(regex);
    }
}
