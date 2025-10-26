// Classe usuario, e seus atributos, encapsulados em private para protecao dos dados
class Usuario {
     private String email;
     private String senha;
     private String nome;

     // Construtor da classe, inicializando os atributos da classe
     public Usuario (String email, String senha, String nome) {

          this.email = email;
          this.senha = senha;
          this.nome = nome;

     }

      // metodo usado para listar os dados do usuario 
     public void exibirInfo(){

          System.out.println("Nome :" + nome);
          System.out.println("Email :" + email);



     }


     // metodos usados para atualizar os dados do usuario
     public void setEmail(String email){

         this.email = email;

     }

     public void setSenha(String senha){

          this.senha = senha;
 
      }

      public void setNome(String nome){

          this.nome = nome;
      }


      // metodo que eu usei para deletar 
      public void deletar(){


          this.email = null;
          this.senha = null;
          this.nome = null;
          System.out.println("Usuario deletado");
      }

      // Teste do crud, fazendo a criacao de um novo usuario, e iniciando o metodo de listar dados do usuario
      public class Crudtest{
      public static void main(String[] args){

       Usuario usuario = new Usuario("dvteste@gmail.com", "senhateste123", "Teste");

       usuario.exibirInfo();

       

      }
      }
  
}   