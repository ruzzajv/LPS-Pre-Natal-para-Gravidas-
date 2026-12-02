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

        // Chama a validação matemática do CPF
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
}