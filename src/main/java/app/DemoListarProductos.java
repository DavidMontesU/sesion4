package app;

import model.Producto;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public class DemoListarProductos {

    public static void main(String[] args) {
        
        // 1. Instanciar el EntityManagerFactory
        // IMPORTANTE: El texto "jpa_pu" debe coincidir EXACTAMENTE con el nombre de tu 
        // <persistence-unit name="..."> en el archivo META-INF/persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa_pu");
        
        // 2. Crear el EntityManager (tu gestor de contexto de persistencia)
        EntityManager em = emf.createEntityManager();

        try {
            // 3. Crear la consulta usando JPQL
            // Ojo: En JPQL trabajamos con las Clases y sus atributos, NO con las tablas de BD.
            // Por eso usamos "Producto" y no "tb_productos".
            String jpql = "SELECT p FROM Producto p";
            TypedQuery<Producto> query = em.createQuery(jpql, Producto.class);

            // 4. Ejecutar la consulta y guardar el resultado en una Lista
            List<Producto> listaProductos = query.getResultList();

            // 5. Recorrer y mostrar los objetos
            System.out.println("==========================================");
            System.out.println("          LISTADO DE PRODUCTOS            ");
            System.out.println("==========================================");
            
            if (listaProductos.isEmpty()) {
                System.out.println("No hay productos en la base de datos.");
            } else {
                for (Producto p : listaProductos) {
                    System.out.println("ID: " + p.getId_prod() + 
                                       " | Descripción: " + p.getDes_prod() + 
                                       " | Stock: " + p.getStk_prod() + 
                                       " | Precio: S/ " + p.getPre_prod());
                }
            }
            System.out.println("==========================================");

        } catch (Exception e) {
            System.err.println("Ocurrió un error al consultar la base de datos: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // 6. Cerrar las conexiones (Buena práctica para liberar recursos)
            if (em != null) {
                em.close();
            }
            if (emf != null) {
                emf.close();
            }
        }
    }
}