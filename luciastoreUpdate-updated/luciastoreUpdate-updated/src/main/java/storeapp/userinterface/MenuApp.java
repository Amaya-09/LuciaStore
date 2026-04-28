package storeapp.userinterface;

import storeapp.utils.CustomerFormValidation;
import storeapp.view.AdminView;
import storeapp.view.CustomerView;
import storeapp.view.ProductView;

import java.util.Scanner;

public class MenuApp {

    Scanner sc = new Scanner(System.in);
    private final CustomerView customerView;
    private final AdminView adminView;
    private final ProductView productView;

    public MenuApp(CustomerView customerView, AdminView adminView, ProductView productView) {
        this.customerView = customerView;
        this.adminView = adminView;
        this.productView = productView;
    }

    public void showMainMenu(){

        System.out.println("Bienvenido a la tienda online");
        System.out.println("Presione 1 para iniciar la aplicacion");

        int init = sc.nextInt();
        sc.nextLine();

        while(init != 0){

            System.out.println("Selecione 1. Registrar Usuario 2. Iniciar Sesion 3. Salir");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option){
                case 1:
                    System.out.println("Registrar Usuario");
                    System.out.println("1. Cliente 2. Administrador");
                    int userType = sc.nextInt();
                    sc.nextLine();
                    if (userType == 1){
                        customerView.createCustomer();
                    }else if(userType == 2){
                        adminView.createAdmin();
                    }else{
                        System.out.println("Opcion no valida, por favor seleccione una opcion valida");
                    }
                    break;
                case 2:
                    System.out.println("Iniciar Sesion");
                    profileSelector("admin");
                    break;
                case 3:
                    System.out.println("Saliendo de la aplicacion");
                    init = 0;
                    break;
                default:
                    System.out.println("Opcion no valida, por favor seleccione una opcion valida");
            }
        }
    }

    public void profileSelector(String profile){
        if(profile.equals("admin")){
            showMenuAdmin();
        }else if(profile.equals("customer")){
            showMenuCustomer();
        }
    }

    public void showMenuAdmin(){
        while (true){
            System.out.println("Menu Administrador");
            System.out.println("1. Gestionar Productos 2. Gestionar Categorias 3. Gestionar Clientes 4. Salir");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option){
                case 1:
                    System.out.println("Gestionar Productos");
                    productMenuAdmin();
                    break;
                case 2:
                    System.out.println("Gestionar Categorias");
                    break;
                case 3:
                    System.out.println("Gestionar Clientes");
                    customerMenuAdmin();
                    break;
                case 4:
                    System.out.println("Saliendo del menu de administrador");
                    return;
                default:
                    System.out.println("Opcion no valida, por favor seleccione una opcion valida");
            }
        }
    }

    public void showMenuCustomer(){
        System.out.println("Menu Cliente");
        while (true) {
            System.out.println("1. Crear mi perfil 2. Ver mi perfil por id 3. Modifica mi perfil");
            int option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    customerView.createCustomer();
                    break;
                case 2:
                    System.out.println("Ingrese su id para ver su perfil");
                    int id = sc.nextInt();
                    customerView.getCustumerById(id);
                    break;
                case 3:
                    customerView.updateCustumer();
                    break;
                default:
                    System.out.println("Opcion no valida, por favor seleccione una opcion valida");
            }
        }
    }

    public void customerMenuAdmin(){
        System.out.println("Menu Cliente");
        while (true) {
            System.out.println("1. Crear Perfil Cliente 2. Ver perfil por id 3. Modifica perfil 4. Ver perfiles 5. eliminar Perfil 6. Volver");
            int option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    customerView.createCustomer();
                    break;
                case 2:
                    System.out.println("Ingrese el id del perfil a buscar");
                    int id = sc.nextInt();
                    customerView.getCustumerById(id);
                    break;
                case 3:
                    customerView.updateCustumer();
                    break;
                case 4:
                    adminView.getAllCustomers();
                    break;
                case 5:
                    customerView.deleteCustomer();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Opcion no valida, por favor seleccione una opcion valida");
            }
        }
    }

    public void productMenuAdmin(){
        System.out.println("Menu Productos");
        while (true) {
            System.out.println("1. Crear Producto  2. Ver producto por id  3. Actualizar producto  4. Ver todos los productos  5. Eliminar producto  6. Volver");
            int option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    productView.createProduct();
                    break;
                case 2:
                    int id = CustomerFormValidation.validateInt("Ingrese el id del producto");
                    productView.getProductById(id);
                    break;
                case 3:
                    productView.updateProduct();
                    break;
                case 4:
                    productView.getAllProducts();
                    break;
                case 5:
                    productView.deleteProduct();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Opcion no valida, por favor seleccione una opcion valida");
            }
        }
    }
}
