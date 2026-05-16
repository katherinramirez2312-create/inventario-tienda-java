import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductoDAO dao = new ProductoDAO();

        int op;

        do {
            System.out.println("\n--- INVENTARIO TIENDA ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Actualizar stock");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");
            op = sc.nextInt();

            switch (op) {

                case 1:
                    producto p = new producto();

                    System.out.print("Codigo barras: ");
                    p.setCodigo_barras(sc.next());

                    System.out.print("Nombre: ");
                    p.setNombre(sc.next());

                    System.out.print("Precio: ");
                    p.setPrecio(sc.nextDouble());

                    System.out.print("Stock: ");
                    p.setStock(sc.nextInt());

                    System.out.print("Fecha vencimiento (YYYY-MM-DD): ");
                    p.setFecha(sc.next());

                    dao.agregar(p);
                    break;

                case 2:
                    dao.mostrar();
                    break;

                case 3:
                    System.out.print("ID: ");
                    int idUp = sc.nextInt();

                    System.out.print("Nuevo stock: ");
                    int stock = sc.nextInt();

                    dao.actualizarStock(idUp, stock);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int idDel = sc.nextInt();
                    dao.eliminar(idDel);
                    break;
            }

        } while (op != 5);
    }
}
