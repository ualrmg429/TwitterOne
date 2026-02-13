package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

@Tag("vista-comentario_item")
@JsModule("./views/vista-comentario_item.ts")
public class VistaComentario_item extends LitTemplate {

    @Id("nickComentarioL")
	private Label nickComentarioL;
	@Id("nombreComentarioL")
	private Label nombreComentarioL;
	@Id("fechaComentarioL")
	private Label fechaComentarioL;
	@Id("contenidoComentarioL")
	private TextArea contenidoComentarioL;
	@Id("meGustaComentarioL")
	private Label meGustaComentarioL;
	@Id("Eliminarcomentario")
	private Button eliminarcomentario;
	@Id("meGustaVL")
	private Element meGustaVL;
	@Id("comentario")
	private Element comentario;
	@Id("layoutImagen")
	private HorizontalLayout layoutImagen;
	@Id("fotoPerfil_Comentario")
	private Element fotoPerfil_Comentario;
	@Id("contenidoSubidoComentario")
	private Element contenidoSubidoComentario;
	@Id("contenidoSubidoComentario2")
	private Element contenidoSubidoComentario2;
	public VistaComentario_item() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getFotoPerfil_Comentario() {
		return fotoPerfil_Comentario;
	}

	public void setFotoPerfil_Comentario(Element fotoPerfil_Comentario) {
		this.fotoPerfil_Comentario = fotoPerfil_Comentario;
	}

	public Label getNickComentarioL() {
		return nickComentarioL;
	}

	public void setNickComentarioL(Label nickComentarioL) {
		this.nickComentarioL = nickComentarioL;
	}

	public Label getNombreComentarioL() {
		return nombreComentarioL;
	}

	public void setNombreComentarioL(Label nombreComentarioL) {
		this.nombreComentarioL = nombreComentarioL;
	}

	public Label getFechaComentarioL() {
		return fechaComentarioL;
	}

	public void setFechaComentarioL(Label fechaComentarioL) {
		this.fechaComentarioL = fechaComentarioL;
	}

	public TextArea getContenidoComentarioL() {
		return contenidoComentarioL;
	}

	public void setContenidoComentarioL(TextArea contenidoComentarioL) {
		this.contenidoComentarioL = contenidoComentarioL;
	}

	public Label getMeGustaComentarioL() {
		return meGustaComentarioL;
	}

	public void setMeGustaComentarioL(Label meGustaComentarioL) {
		this.meGustaComentarioL = meGustaComentarioL;
	}

	public Button getEliminarcomentario() {
		return eliminarcomentario;
	}

	public void setEliminarcomentario(Button eliminarcomentario) {
		this.eliminarcomentario = eliminarcomentario;
	}

	public Element getMeGustaVL() {
		return meGustaVL;
	}

	public void setMeGustaVL(Element meGustaVL) {
		this.meGustaVL = meGustaVL;
	}

	public Element getComentario() {
		return comentario;
	}

	public void setComentario(Element comentario) {
		this.comentario = comentario;
	}

	public HorizontalLayout getLayoutImagen() {
		return layoutImagen;
	}

	public void setLayoutImagen(HorizontalLayout layoutImagen) {
		this.layoutImagen = layoutImagen;
	}

	public Element getContenidoSubidoComentario() {
		return contenidoSubidoComentario;
	}

	public void setContenidoSubidoComentario(Element contenidoSubidoComentario) {
		this.contenidoSubidoComentario = contenidoSubidoComentario;
	}

	public Element getContenidoSubidoComentario2() {
		return contenidoSubidoComentario2;
	}

	public void setContenidoSubidoComentario2(Element contenidoSubidoComentario2) {
		this.contenidoSubidoComentario2 = contenidoSubidoComentario2;
	}

	
	

}