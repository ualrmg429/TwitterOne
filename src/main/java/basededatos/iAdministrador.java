package basededatos;

public interface iAdministrador {

	public void eliminarComentario(int id);

	public void eliminarUsuario(int id);

	public void eliminarTweet(int id);

	public void banear(int idUsuario, int tiempo);
}