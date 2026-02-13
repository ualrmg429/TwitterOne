package basededatos;

public interface iInvitado extends iNologueado {

	public Hashtag[] cargarHashtags();

	public Comentario[] cargarComentarios(int idTweet);

	public Tweet[] cargarTweets();
	
	public Tweet[] cargarTweetsGustados(int idUsuario);

	public Tweet[] cargarTweetsPosteados(int idUsuario);
	
	public Usuario[] cargarUsuarios();
	
	public Tweet[] cargarTweetsConHashtag(String hashtag);
	
	public Contenido[] cargarContenidoTweet(int idTweet);
	
	public Contenido[] cargarContenidoUsuario(int idContenido);
	
	public Comentario obtenerComentarioPorId(int idComentario);
	
	public Usuario obtenerUsuarioPorCorreo(String correo);
}