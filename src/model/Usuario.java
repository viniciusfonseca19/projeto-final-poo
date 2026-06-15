package model;

public class Usuario {

    //cria os atributos(variáveis) encapsulados, com os modificadores de acesso private ou seja protegidos
    private String usuario;
    private String senha;

    //Conrtutor que guarda os valores dentro do objeto USUARIO
    public Usuario(String usuario, String senha) {
        this.usuario = usuario;
        this.senha = senha;
    }


    //GET -> PARA ACESSAR O ATRIBUTO USUARIO (JÁ QUE ELE ESTÁ PRIVADO)
    public String getUsuario() {
        return usuario;
    }

    //GET -> PARA ACESSAR O ATRIBUTO SENHA (JÁ QUE ELE ESTÁ PRIVADO)
    public String getSenha() {
        return senha;

        //NÃO TEM SET POIS OS VALORES JÁ ESTÃO DEFINIDOS NO CONTROLLER!!
    }
}