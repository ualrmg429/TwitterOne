package interfaz;

import vistas.VistaEditarperfil;
import basededatos.iUsuarioregistrado;

import org.vaadin.twitterone.AppConstants;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.BD_Contenidos;
import basededatos.Usuario;

public class Editarperfil extends VistaEditarperfil{
	/*
	private event _guardarcambios;
	private Button _eliminarCuentaB;
	private TextField _nickEditarTF;
	private TextField _nombreEditarTF;
	private TextField _descripcionEditarTF;
	private TextField _fotoPerfilEditarTF;
	private TextField _fondoPerfilEditarTF;
	private Imagen _fotoPerfilI_Editar;
	private Imagen _fotoFondoI_Editar;
	*/

	public Eliminarcuenta _eliminarcuenta;
	public Verperfilpropio _verperfilpropio;
	
	protected iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
	
	public Editarperfil(Verperfilpropio verperfilpropio){
		_verperfilpropio = verperfilpropio;
		basededatos.Usuario usu = 
				_iUsuarioregistrado.obtenerUsuarioPorId(this._verperfilpropio._usuarioregistrado.u.getId_autenticado());
		
		this.getUsuarioTF().setValue(usu.getNombre_usuario());
		this.getNombreTF().setValue(usu.getNick());
		this.getDescripcionTA().setValue(usu.getDescripcion());
		
		Image image1 = null;
		basededatos.Contenido fotoPerfil = usu.getTiene_fPerfil();
		if(fotoPerfil != null && fotoPerfil.getUrl() != null && !fotoPerfil.getUrl().isEmpty() && !fotoPerfil.getUrl().isBlank()) {
			this.getFotoPerfilTF().setValue(fotoPerfil.getUrl());
			image1 = new Image(fotoPerfil.getUrl(), "Foto Perfil");
		} else {
			this.getFotoPerfilTF().setValue("");
			image1 = new Image(AppConstants.fPerfil
					, "Foto Perfil");
		}
		
		Image image2 = null;
		basededatos.Contenido fotoFondo = usu.getTiene_fFondo();
		if(fotoFondo != null && fotoFondo.getUrl() != null && !fotoFondo.getUrl().isEmpty() && !fotoFondo.getUrl().isBlank()) {
			this.getFotoFondoTF().setValue(fotoFondo.getUrl());
			image2 = new Image(fotoFondo.getUrl(), "Foto Fondo");
		} else {
			this.getFotoFondoTF().setValue("");
			image2 = new Image(AppConstants.fFondo, "Foto Fondo");
		}
			

		image1.setWidth("100%");
		image1.setHeight("100%");
		image2.setWidth("100%");
		image2.setHeight("100%");
			
		this.getFotoPerfil().as(VerticalLayout.class).add(image1);
		this.getFotoFondoI().as(VerticalLayout.class).add(image2);
		
		this.getCancelarGuardado().addClickListener(event -> {
			// Volver a mostrar la vista de perfil propio
		    Usuarioregistrado ur = new Usuarioregistrado(this._verperfilpropio._usuarioregistrado.MainView, 
		    		this._verperfilpropio._usuarioregistrado.u);
		    this._verperfilpropio._usuarioregistrado.MainView.removeAll();
		    this._verperfilpropio._usuarioregistrado.MainView.add(ur);
		    ur.getOtroCasoLayout().removeAllChildren();
		    ur.getOtroCasoLayout().as(VerticalLayout.class).add(this._verperfilpropio);
		});
		this.getGuardarB().addClickListener(event -> Guardarcambios());
		this.getEliminarCuentaB().addClickListener(event -> Eliminarcuenta());
	}
	
	
	public void Eliminarcuenta() {
		this._eliminarcuenta = new Eliminarcuenta(this);
		this._verperfilpropio._usuarioregistrado.MainView.removeAll();
		this._verperfilpropio._usuarioregistrado.MainView.add(this._eliminarcuenta);
	}

	public void Guardarcambios() {
		String nombre = this.getUsuarioTF().getValue();
		String nick = this.getNombreTF().getValue();
		String descripcion = this.getDescripcionTA().getValue();
		String fotoPerfil = this.getFotoPerfilTF().getValue();
		String fotoFondo = this.getFotoFondoTF().getValue();

		// Validaciones
		boolean hayErrores = false;

		// Validación de nombre de usuario
		if (nombre.length() > 30) {
		    this.getUsuarioTF().setErrorMessage("El nombre de usuario no puede superar los 30 caracteres");
		    this.getUsuarioTF().setInvalid(true);
		    hayErrores = true;
		} 

		// Validación de nick
		if (nick.length() > 30) {
		    this.getNombreTF().setErrorMessage("El nick no puede superar los 30 caracteres");
		    this.getNombreTF().setInvalid(true);
		    hayErrores = true;
		} 

		// Validación de descripción
		if (descripcion != null && descripcion.length() > 255) {
		    this.getDescripcionTA().setErrorMessage("La descripción no puede superar los 255 caracteres");
		    this.getDescripcionTA().setInvalid(true);
		    hayErrores = true;
		} 
		
		if(!fotoPerfil.isBlank()) {
			// Validación de foto de perfil
			if (!BD_Contenidos.inferirTipo(fotoPerfil).equals("Imagen")) {
			    this.getFotoPerfilTF().setErrorMessage("La URL de imagen de perfil no es válida o no es una imagen");
			    this.getFotoPerfilTF().setInvalid(true);
			    hayErrores = true;
			} 

			// Validación de foto de fondo
			if (!BD_Contenidos.inferirTipo(fotoFondo).equals("Imagen")) {
			    this.getFotoFondoTF().setErrorMessage("La URL de fondo no es válida o no es una imagen");
			    this.getFotoFondoTF().setInvalid(true);
			    hayErrores = true;
			} 
		}

		if (hayErrores) {
		    return;
		}

		// Si no hay errores, proceder con la edición del perfil
		_iUsuarioregistrado.editarPerfil(nick, nombre, descripcion, fotoPerfil, fotoFondo, 
		        this._verperfilpropio._usuarioregistrado.u.getId_autenticado(), null);
		
		// Refrescar datos del usuario en la vista Verperfilpropio
	    Usuario ubd = _iUsuarioregistrado.obtenerUsuarioPorId(this._verperfilpropio._usuarioregistrado.u.getId_autenticado());
	    this._verperfilpropio._usuarioregistrado.u = ubd;

	    // Volver a mostrar la vista de perfil propio
	    Usuarioregistrado ur = new Usuarioregistrado(this._verperfilpropio._usuarioregistrado.MainView, ubd);
	    this._verperfilpropio._usuarioregistrado.MainView.removeAll();
	    this._verperfilpropio._usuarioregistrado.MainView.add(ur);
	    ur.getOtroCasoLayout().removeAllChildren();
	    ur.getOtroCasoLayout().as(VerticalLayout.class).add(this._verperfilpropio);

		
	}
}