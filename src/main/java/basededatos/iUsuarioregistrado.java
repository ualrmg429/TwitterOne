package basededatos;

public interface iUsuarioregistrado {

	public Usuario obtenerUsuarioPorId(int id);

	public Contenido obtenerContenidoPorId(int id);

	public Tweet obtenerTweetPorId(int id);

	public void eliminarUsuario(int id);

	public void darMeGustaTweet(int idUsuario, int idTweet);

	public void seguir(int idSeguidor, int idSeguido);

	public void bloquear(int idBloqueador, int idBloqueado);

	public void darMeGustaComentario(int idUsuario, int idComentario);

	public Tweet crearTweet(int idUsuario, String texto);
	
	public Tweet crearRetweet(int idUsuario, int idRetweet, String texto);

	public Usuario obtenerUsuarioPorNombre(String nombre);

	public Hashtag obtenerHashtagPorNombre(String nombre);

	public Comentario crearComentario(int idUsuario, int idTweet, String texto);

	public void editarPerfil(String nick, String nombre, String descripcion, String fotoPerfilUrl, String fotoFondoUrl, int idUsuario, String contrasena);

	public Tweet[] cargarTweetsMuro(int id);
	
	public Usuario[] cargarUsuariosRegistrado(int idUsuario);
	
	public Comentario[] cargarComentariosRegistrado(int idUsuario, int idTweet);
	
	public Tweet[] cargarMenciones(int idUsuario);
	
	public Tweet[] cargarRetweets(int idUsuario);
	
	public Usuario[] cargarSeguidores(int idUsuario);

	
}
