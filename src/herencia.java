public class herencia {
    //clase vehiculo
    public class vehiculo {
        private void marca() {
            System.out.println("Vehiculos marca Honda");
        }
    }

    //herencia
    public class moto extends vehiculo {
        private void cilinadraje() {
            System.out.println("El cilandraje de la Honda es 200");

        }

    }
}
