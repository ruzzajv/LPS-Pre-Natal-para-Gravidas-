package controller;

import dao.UsuarioDAO;
import entidades.Usuario;
import entidades.Gerente;
import entidades.Atendente;
import entidades.Medico;
import entidades.Gestante;
import validacao.ValidatePessoaFisica;

public class UsuarioController {

    private UsuarioDAO dao;
    private ValidatePessoaFisica validCPF;
    validacao.ValidateUsuario validUsuario = new validacao.ValidateUsuario();

    public UsuarioController() {
        this.dao = new UsuarioDAO();
        this.validCPF = new ValidatePessoaFisica();
    }

    public void salvarUsuario(String nome, String cpf, String login, String senha, String email, String tipoPerfil) throws Exception {

        if (nome == null || nome.trim().isEmpty()) {
            throw new Exception("Erro - Campo vazio: 'Nome'.");
        }
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new Exception("Erro - Campo vazio: 'CPF'.");
        }
        if (!validCPF.validaCPF(cpf.trim())) {
            throw new Exception("Erro - CPF inválido!");
        }
        if (dao.buscarObjetoPorCpf(cpf.trim()) != null) {
            throw new Exception("Erro - Já existe um usuário cadastrado com este CPF.");
        }
         
        if (!validUsuario.validaEmail(email)) {
            throw new Exception("Erro - E-mail inválido! Use o formato exemplo@dominio.com");
        }


        Usuario novoUsuario = null;

        switch (tipoPerfil.toUpperCase()) {
            case "GERENTE":
                novoUsuario = new Gerente();
                break;
            case "ATENDENTE":
                novoUsuario = new Atendente();
                break;
            case "MEDICO":
                novoUsuario = new Medico();
                break;
            case "GESTANTE":
                novoUsuario = new Gestante();
                break;
            default:
                throw new Exception("Tipo de perfil inválido ou não selecionado.");
        }

        novoUsuario.setNome(nome.trim());
        novoUsuario.setCpf(cpf.trim());
        novoUsuario.setLogin(login.trim());
        novoUsuario.setSenha(senha);
        novoUsuario.setEmail(email);

        dao.salvar(novoUsuario);
    }

    public Usuario buscarPorCpf(String cpf) throws Exception {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new Exception("Informe um CPF para a busca.");
        }
        if (!validCPF.validaCPF(cpf.trim())) {
            throw new Exception("Erro - CPF inválido!");
        }

        Usuario usuario = dao.buscarObjetoPorCpf(cpf.trim());
        if (usuario == null) {
            throw new Exception("Nenhum usuário encontrado com este CPF.");
        }
        return usuario;
    }

    public void atualizar(Long id, String nome, String cpf, String idade, String login, String senha, String email, String contato, String dataNasc) throws Exception {
        if (id == null) {
            throw new Exception("ID do usuário inválido para atualização.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new Exception("Erro - Campo vazio: 'Nome'.");
        }   
        if (!validUsuario.validaEmail(email)) {
            throw new Exception("Erro - E-mail inválido! Use o formato exemplo@dominio.com");
        }

        Usuario usuario = dao.buscarObjetoPorCpf(cpf);
        if (usuario != null) {
            usuario.setNome(nome.trim());
            usuario.setIdade(idade);
            usuario.setLogin(login.trim());
            usuario.setSenha(senha);
            usuario.setEmail(email);
            usuario.setContato(contato);
            usuario.setDataNasc(dataNasc);

            dao.editar(usuario);
        } else {
            throw new Exception("Usuário não encontrado para atualizar.");
        }
    }

    public void excluirPorCpf(String cpf) throws Exception {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new Exception("O CPF não pode estar vazio para a exclusão.");
        }
        if (!validCPF.validaCPF(cpf.trim())) {
            throw new Exception("Erro - CPF inválido!");
        }
        dao.excluirPorCpf(cpf.trim());
    }
}
