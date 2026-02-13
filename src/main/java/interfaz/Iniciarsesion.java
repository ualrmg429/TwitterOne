package interfaz;

import basededatos.Autenticado;
import basededatos.Usuario;

import com.vaadin.flow.component.notification.Notification;

import basededatos.Administrador;
import vistas.VistaIniciarsesion;

public class Iniciarsesion extends VistaIniciarsesion{
	/*
	private Label _iniciarSesionTituloL;
	private TextField _nickInicioSesionTF;
	private TextField _contrasenaInicioSesion;
	private Button _haciaAtrasB_IniciarSesion;
	private Button _recuperarContrasenaB;
	private Button _siguienteB_IniciarSesion;
	*/
	public Nologueado _nologueado;
	public Recuperarcontrasea _recuperarcontrasea;
	
	public Iniciarsesion(Nologueado _nologueado) {
		this._nologueado = _nologueado;
		this.getRecuperarContrasenaLayout().setVisible(false); // oculta el layout de clase que contiene
		
		this.getHaciaAtrasB_IniciaSesion().addClickListener(event ->{
			this._nologueado.MainView.removeAll();
			this._nologueado.MainView.add(this._nologueado);
		});
		
		this.getSiguienteB_IniciarSesion().addClickListener(event -> {
		    Validardatos();
		});
		
		this.getRecuperarContrasenaB().addClickListener(event -> Recuperarcontrasea());
	}
	
	public void Validardatos() {
		String nick = this.getNickInicioSesionTF().getValue();
	    String contrasena = this.getContrasenaInicioSesionTF().getValue();

	    boolean hayErrores = false;

	    // Limpiar estados anteriores
	    this.getNickInicioSesionTF().setInvalid(false);
	    this.getContrasenaInicioSesionTF().setInvalid(false);
	    
	    // Validación: Campo usuario vacío
	    if (nick == null || nick.trim().isEmpty()) {
	        this.getNickInicioSesionTF().setErrorMessage("Introduce un usuario");
	        this.getNickInicioSesionTF().setInvalid(true);
	        hayErrores = true;
	    }

	    // Validación: Campo contraseña vacío
	    if (contrasena == null || contrasena.trim().isEmpty()) {
	        this.getContrasenaInicioSesionTF().setErrorMessage("Introduce una contraseña");
	        this.getContrasenaInicioSesionTF().setInvalid(true);
	        hayErrores = true;
	    }
	    

	    if (hayErrores) return; // No intentamos hacer login si hay errores básicos

	    // Intento de login
	    Autenticado aut = this._nologueado._iNologueado.login(nick, contrasena);

	    if (aut == null) {
	        // Usuario no existe o contraseña incorrecta
	        this.getNickInicioSesionTF().setErrorMessage("Usuario o contraseña incorrectos");
	        this.getNickInicioSesionTF().setInvalid(true);
	        this.getContrasenaInicioSesionTF().setInvalid(true);
	        return;
	    }
	    
	    if(aut.getClass().equals(Usuario.class)) {
	    	Usuario usu = (Usuario) aut;
	    	if(usu.getTiempoBaneo() > 0) {
	    		this.getNickInicioSesionTF().setErrorMessage("El usuario se encuentra baneado.");
	    		Notification.show("Baneo de: " + convertirSegundos(usu.getTiempoBaneo()));
	    		return;
	    	}
	    	
	    }

	    this._nologueado.MainView.removeAll();
	    // Login exitoso
	    if (aut instanceof Usuario) {	    	
	        this._nologueado.MainView.add(new Usuarioregistrado(this._nologueado.MainView, (Usuario) aut));
	    } else if (aut instanceof Administrador) {
	        this._nologueado.MainView.add(new interfaz.Administrador(this._nologueado.MainView, (Administrador) aut));
	    }
	}

	public void Recuperarcontrasea() {
		this._recuperarcontrasea = new Recuperarcontrasea(this);
		this._nologueado.MainView.removeAll();
		this._nologueado.MainView.add(this._recuperarcontrasea);
	}
	
	private static String convertirSegundos(long segundos) {
        long dias = segundos / (24 * 3600);
        segundos %= (24 * 3600);

        long horas = segundos / 3600;
        segundos %= 3600;

        long minutos = segundos / 60;

        return String.format("%02d:%02d:%02d", dias, horas, minutos);
    }
	
	
}