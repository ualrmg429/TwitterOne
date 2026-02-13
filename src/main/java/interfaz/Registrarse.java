package interfaz;

import org.vaadin.twitterone.MainView;

import com.vaadin.flow.component.notification.Notification;

import basededatos.BD_Contenidos;
import vistas.VistaRegistrarse;

// import DCL_GUI.Verificaridentidad;

public class Registrarse extends VistaRegistrarse{
	/*
	private Label _crearCuentaTituloL;
	private TextField _nickRegistrarseTF;
	private TextField _imagenPerfilRegistrarseTF;
	private TextField _imagenFondoRegistrarseTF;
	private TextField _correoRegistrarseTF;
	private TextField _contrasenaRegistrarseTF;
	private TextField _repContrasenaRegistrarseTF;
	private TextField _descripcionRegistrarseTF;
	private Button _siguienteRegistrarseB;
	private Button _haciaAtrasB_Registrarse;
	*/
	public Nologueado _nologueado;
	public Verificaridentidad _verificaridentidad;
	
	protected String _nick, _usuario, _imagenPerfil, _fondoPerfil, _correo, _contrasena, _contrasena2, _descripcion, _codigoConfirmacion;

	public Registrarse(Nologueado _nologueado) {
		this._nologueado = _nologueado;
		this.getVerificarIdentidadLayout().setVisible(false); // oculta el panel donde estará Verificaridentidad.
		
		this.getSiguienteRegistrarseB().addClickListener(event -> {
			boolean hayErrores = Comprobardatos();
			if(!hayErrores) {
				Verificaridentidad();
			}
			
		});
		
		
		this.getHaciaAtrasB_Registrarse().addClickListener(event -> {
			this._nologueado.MainView.removeAll();
			this._nologueado.MainView.add(this._nologueado);
		});
	}
	

	public boolean Comprobardatos() {
		String nick = this.getNickRegistrarseTF().getValue();
		String correo = this.getCorreoRegistrarseTF().getValue();
		String usuario = this.getNombreUsuarioRegistrarse().getValue();
		String imagenPerfil = this.getImagenPerfilRegistrarseTF().getValue();
		String fondoPerfil = this.getImagenFondoRegistrarseTF().getValue();
		String descripcion = this.getDescripcionRegistrarseTF().getValue();
		String contrasena = this.getContrasenaRegistrarseTF().getValue();
		String contrasena2 = this.getRepContrasenaRegistrarseTF().getValue();

		
		// Validaciones
		boolean hayErrores = false;
		int comprobarUsuario = this._nologueado._iNologueado.comprobarUsuario(usuario, correo);
		
		if (nick == null || nick.trim().isEmpty()) {
		    this.getNickRegistrarseTF().setErrorMessage("El nick es obligatorio");
		    this.getNickRegistrarseTF().setInvalid(true);
		    hayErrores = true;
		} else if (nick.length() > 30) {
		    this.getNickRegistrarseTF().setErrorMessage("El nick no puede superar los 30 caracteres");
		    this.getNickRegistrarseTF().setInvalid(true);
		    hayErrores = true;
		} else {
		    this.getNickRegistrarseTF().setInvalid(false);
		}

		if (usuario == null || usuario.trim().isEmpty()) {
		    this.getNombreUsuarioRegistrarse().setErrorMessage("El nombre de usuario es obligatorio");
		    this.getNombreUsuarioRegistrarse().setInvalid(true);
		    hayErrores = true;
		} else if (usuario.length() > 30) {
		    this.getNombreUsuarioRegistrarse().setErrorMessage("El nombre de usuario no puede superar los 30 caracteres");
		    this.getNombreUsuarioRegistrarse().setInvalid(true);
		    hayErrores = true;
		 } else if(comprobarUsuario == 1 || comprobarUsuario == 3){
			this.getNombreUsuarioRegistrarse().setErrorMessage("Ya existe un usuario registrado con este nombre de usuario");
			this.getNombreUsuarioRegistrarse().setInvalid(true);
		} else {
			this.getNombreUsuarioRegistrarse().setInvalid(false);
		}

		if (correo == null || correo.trim().isEmpty()) {
		    this.getCorreoRegistrarseTF().setErrorMessage("El correo es obligatorio");
		    this.getCorreoRegistrarseTF().setInvalid(true);
		    hayErrores = true;
		} else if (!correo.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
		    this.getCorreoRegistrarseTF().setErrorMessage("Correo electrónico no válido");
		    this.getCorreoRegistrarseTF().setInvalid(true);
		    hayErrores = true;
		} else if(comprobarUsuario == 2 || comprobarUsuario == 3) {
			this.getNombreUsuarioRegistrarse().setErrorMessage("Ya existe un usuario registrado con este correo");
		} else {
		    this.getCorreoRegistrarseTF().setInvalid(false);
		}

		if (descripcion != null && descripcion.length() > 255) {
		    this.getDescripcionRegistrarseTF().setErrorMessage("La descripción no puede superar los 255 caracteres");
		    this.getDescripcionRegistrarseTF().setInvalid(true);
		    hayErrores = true;
		} else {
		    this.getDescripcionRegistrarseTF().setInvalid(false);
		}

		if (contrasena == null || contrasena.trim().isEmpty()) {
		    this.getContrasenaRegistrarseTF().setErrorMessage("La contraseña es obligatoria");
		    this.getContrasenaRegistrarseTF().setInvalid(true);
		    hayErrores = true;
		} else if (!contrasena.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*()_+\\-={}:;\"',.<>?]).{8,14}$")) {
		    this.getContrasenaRegistrarseTF().setErrorMessage("La contraseña no es válida");
		    this.getContrasenaRegistrarseTF().setInvalid(true);
		    hayErrores = true;
		} else {
		    this.getContrasenaRegistrarseTF().setInvalid(false);
		}

		if (contrasena2 == null || contrasena2.trim().isEmpty()) {
		    this.getRepContrasenaRegistrarseTF().setErrorMessage("Debes repetir la contraseña");
		    this.getRepContrasenaRegistrarseTF().setInvalid(true);
		    hayErrores = true;
		} else if (!contrasena2.equals(contrasena)) {
		    this.getRepContrasenaRegistrarseTF().setErrorMessage("Las contraseñas no coinciden");
		    this.getRepContrasenaRegistrarseTF().setInvalid(true);
		    hayErrores = true;
		} else {
		    this.getRepContrasenaRegistrarseTF().setInvalid(false);
		}

		if (imagenPerfil != null && !imagenPerfil.trim().isEmpty() && !BD_Contenidos.inferirTipo(imagenPerfil).equals("Imagen")) {
		    this.getImagenPerfilRegistrarseTF().setErrorMessage("La URL de imagen de perfil no es válida o no es una imagen");
		    this.getImagenPerfilRegistrarseTF().setInvalid(true);
		    hayErrores = true;
		} else {
		    this.getImagenPerfilRegistrarseTF().setInvalid(false);
		}

		if (fondoPerfil != null && !fondoPerfil.trim().isEmpty() && !BD_Contenidos.inferirTipo(fondoPerfil).equals("Imagen")) {
		    this.getImagenFondoRegistrarseTF().setErrorMessage("La URL de fondo no es válida o no es una imagen");
		    this.getImagenFondoRegistrarseTF().setInvalid(true);
		    hayErrores = true;
		} else {
		    this.getImagenFondoRegistrarseTF().setInvalid(false);
		}

		if (hayErrores) return hayErrores; 
		
	
		this._nick = nick;
		this._usuario = usuario;
		this._imagenPerfil = imagenPerfil;
		this._fondoPerfil = fondoPerfil;
		this._correo = correo;
		this._contrasena = contrasena;
		this._contrasena2 = contrasena2;
		this._descripcion = descripcion;
		
		return hayErrores;
	}

	public void Verificaridentidad() {
		this._verificaridentidad = new Verificaridentidad(this);
		this._nologueado.MainView.removeAll();
		this._nologueado.MainView.add(this._verificaridentidad);
	}
}