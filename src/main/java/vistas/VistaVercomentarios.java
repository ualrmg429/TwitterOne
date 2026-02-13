package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;

@Tag("vista-vercomentarios")
@JsModule("./views/vista-vercomentarios.ts")
public class VistaVercomentarios extends LitTemplate {

    @Id("comentarioTituloLayout")
	private HorizontalLayout comentarioTituloLayout;
	@Id("comentarioTituloL")
	private H1 comentarioTituloL;
	@Id("responderTweetLayout")
	private HorizontalLayout responderTweetLayout;
	@Id("contenidoComentarioTF")
	private TextField contenidoComentarioTF;
	@Id("Enviarcomentario")
	private Button enviarcomentario;
	@Id("listaComentariosLayout")
	private Element listaComentariosLayout;
	@Id("tweetLayout")
	private HorizontalLayout tweetLayout;

	public VistaVercomentarios() {
        // You can initialise any data required for the connected UI components here.
    }

	public HorizontalLayout getComentarioTituloLayout() {
		return comentarioTituloLayout;
	}

	public void setComentarioTituloLayout(HorizontalLayout comentarioTituloLayout) {
		this.comentarioTituloLayout = comentarioTituloLayout;
	}

	public H1 getComentarioTituloL() {
		return comentarioTituloL;
	}

	public void setComentarioTituloL(H1 comentarioTituloL) {
		this.comentarioTituloL = comentarioTituloL;
	}

	public HorizontalLayout getResponderTweetLayout() {
		return responderTweetLayout;
	}

	public void setResponderTweetLayout(HorizontalLayout responderTweetLayout) {
		this.responderTweetLayout = responderTweetLayout;
	}

	public TextField getContenidoComentarioTF() {
		return contenidoComentarioTF;
	}

	public void setContenidoComentarioTF(TextField contenidoComentarioTF) {
		this.contenidoComentarioTF = contenidoComentarioTF;
	}

	public Button getEnviarcomentario() {
		return enviarcomentario;
	}

	public void setEnviarcomentario(Button enviarcomentario) {
		this.enviarcomentario = enviarcomentario;
	}

	public Element getListaComentariosLayout() {
		return listaComentariosLayout;
	}

	public void setListaComentariosLayout(Element listaComentariosLayout) {
		this.listaComentariosLayout = listaComentariosLayout;
	}

	public HorizontalLayout getTweetLayout() {
		return tweetLayout;
	}

	public void setTweetLayout(HorizontalLayout tweetLayout) {
		this.tweetLayout = tweetLayout;
	}
	
	

}