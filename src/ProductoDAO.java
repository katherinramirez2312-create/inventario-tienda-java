import java.sql.*;

public class ProductoDAO {

    Connection con = conexion.conectar();

    // AGREGAR PRODUCTO
    public void agregar(producto p) {

        try {

            String sql = "INSERT INTO productos(codigo_barras,nombre,precio,stock,fecha_vencimiento) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getCodigo_barras());
            ps.setString(2, p.getNombre());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getFecha());

            ps.executeUpdate();

            System.out.println("Producto agregado");

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // MOSTRAR PRODUCTOS
    public void mostrar() {

        try {

            String sql = "SELECT * FROM productos";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                    rs.getInt("id") + " - " +
                    rs.getString("codigo_barras") + " - " +
                    rs.getString("nombre") + " - " +
                    rs.getDouble("precio") + " - " +
                    rs.getInt("stock") + " - " +
                    rs.getDate("fecha_vencimiento")
                );
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // ACTUALIZAR STOCK
    public void actualizarStock(int id, int stock) {

        try {

            String sql = "UPDATE productos SET stock=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, stock);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Stock actualizado");

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // ELIMINAR PRODUCTO
    public void eliminar(int id) {

        try {

            String sql = "DELETE FROM productos WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Producto eliminado");

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}

