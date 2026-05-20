public class Segunda {
    package app;

    class usuario{
      private String nombres;

      public usuario(String nombres) {
          nombres = nombres;
      }

      public usuario getnombres() {
          return nombres;
      }

      class Estudiante extends usuario{
          private int carnet;

          public Estudiante(String nombres, int carnet){
              super();

              this.carnet = carnet;
          }

          public void mostrainfo(){
              System.out.println("Esrudiante: "+ getnombres() + "carnet:" + carnet);
          }

          public class main{
              public static void main(String[] args){
                  Estudiante e = new Estudiante("juanita","567");
                  e.mostrainfo();


              }
          }

      }







    }







}
