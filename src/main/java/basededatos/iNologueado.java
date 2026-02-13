package basededatos;

public interface iNologueado {

	public Autenticado login(String nick, String password);

	public Usuario registrar(String nick, String nombre, String fotoPerfilUrl, String fotoFondoUrl, String correo, String password, String password2, String descripcion);
	
	public int comprobarUsuario(String nombreUsuario, String correo);
}