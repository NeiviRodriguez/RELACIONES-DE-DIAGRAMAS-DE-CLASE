public class herencia {
    private String vehiculo;
    private String moto;


//herencia

    public class vehiculo{
        void marca(){
            System.out.println("Honda");
        }
    }
    public class moto  extends vehiculo{
        void cilinadraje(){
            System.out.println("El cilandraje es 200");

        }
    }

}
