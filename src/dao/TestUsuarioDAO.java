package dao;

import modelo.Usuario;

public class TestUsuarioDAO {
    public static void main(String[] args) {
        // Crear un objeto Usuario con datos de prueba
        Usuario usuario = new Usuario();
        usuario.setNombre("Paula Ipuz");
        usuario.setCorreo("paula@example.com");
        usuario.setContraseña("123456");

        // Crear instancia de UsuarioDAO
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        // Insertar el usuario en la base de datos
        boolean exito = usuarioDAO.insertarUsuario(usuario);

        // Mostrar resultado
        if (exito) {
            System.out.println("✅ Usuario insertado correctamente.");
        } else {
            System.out.println("❌ Error al insertar el usuario.");
        }
    }
}
