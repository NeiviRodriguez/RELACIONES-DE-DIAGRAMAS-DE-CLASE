public class implementacion {
//Interfas
    interface volador {
        void volar();
    }
//el metodo de la clase implementada debe ser publico

public class ave implements volador {
    // atributos privados para que solo esta misma clase pueda modificar l info de la variable

    private String especie;

    public void volar() {
        System.out.println("El ave vuela");
    }
}
}

