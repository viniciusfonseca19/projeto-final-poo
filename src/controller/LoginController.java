package controller;

import model.Usuario;

public class LoginController {

    //CRIE UM MÉTODO QUE RECEBE USUÁRIO, SENHA E RETORNA TRUE OU FALSE
    // (ou seja true se o suuário entrar com a senha verdadeira
    public boolean autenticar(String usuario, String senha) {

        //Cria um objeto do usuário, ou seja se o usuário digitar essa senha e esse user ele entra
        Usuario admin = new Usuario("admin", "123");

        //EQUALS -> VERIFICA SE USUÁRIO E SENHA QUE FOI DIGITADO É IGUAL O DO OBJETO CRIADO ANTERIORMENTE
        return usuario.equals(admin.getUsuario())
                && senha.equals(admin.getSenha());
    }
}