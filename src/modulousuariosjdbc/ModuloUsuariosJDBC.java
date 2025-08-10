package modulousuariosjdbc;

import dao.UsuarioDAO;
import modelo.Usuario;
import java.util.List;

public class ModuloUsuariosJDBC {

    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();

        // 1) Insertar un usuario
        Usuario u = new Usuario();
        u.setNombre("Paula Ipuz");
        u.setCorreo("paula@example.com");
        u.setContraseña("123456");
        boolean okInsert = dao.insertarUsuario(u);
        System.out.println("Insertado? " + okInsert + " -> id = " + u.getId());

        // 2) Listar usuarios
        System.out.println("\nLista de usuarios:");
        List<Usuario> lista = dao.obtenerUsuarios();
        lista.forEach(System.out::println);

        // 3) Actualizar (si se insertó correctamente)
        if (okInsert && u.getId() > 0) {
            u.setNombre("Paula Actualizada");
            u.setCorreo("paula.actualizada@example.com");
            u.setContraseña("654321");
            boolean okUpdate = dao.actualizarUsuario(u);
            System.out.println("\nActualizado? " + okUpdate);
        }

        // 4) Mostrar el usuario por id
        Usuario buscado = dao.obtenerUsuarioPorId(u.getId());
        System.out.println("\nUsuario buscado por id:");
        System.out.println(buscado);

        // 5) Eliminar
        if (u.getId() > 0) {
            boolean okDelete = dao.eliminarUsuario(u.getId());
            System.out.println("\nEliminado? " + okDelete);
        }

        // 6) Lista final
        System.out.println("\nLista final de usuarios:");
        dao.obtenerUsuarios().forEach(System.out::println);
    }
}
