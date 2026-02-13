package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.dom.Element;

@Tag("vista-notificacin_item")
@JsModule("./views/vista-notificacin_item.ts")
public class VistaNotificacin_item extends LitTemplate {

	@Id("nombre_usuario")
	private Label nombre_usuario;
	@Id("informacion")
	private Label informacion;
	@Id("fecha")
	private Label fecha;
	@Id("fotoPerfil")
	private Element fotoPerfil;


	public VistaNotificacin_item() {
        // You can initialise any data required for the connected UI components here.
    }


	public Element getFotoPerfil() {
		return fotoPerfil;
	}


	public void setFotoPerfil(Element fotoPerfil) {
		this.fotoPerfil = fotoPerfil;
	}


	public Label getNombre_usuario() {
		return nombre_usuario;
	}


	public void setNombre_usuario(Label nombre_usuario) {
		this.nombre_usuario = nombre_usuario;
	}


	public Label getInformacion() {
		return informacion;
	}


	public void setInformacion(Label informacion) {
		this.informacion = informacion;
	}


	public Label getFecha() {
		return fecha;
	}


	public void setFecha(Label fecha) {
		this.fecha = fecha;
	}

   


}