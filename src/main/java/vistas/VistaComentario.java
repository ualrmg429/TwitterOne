package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.dom.Element;

@Tag("vista-comentario")
@JsModule("./views/vista-comentario.ts")
public class VistaComentario extends LitTemplate {

	@Id("panelComentario")
	private Element panelComentario;

	public VistaComentario() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getPanelComentario() {
		return panelComentario;
	}

	public void setPanelComentario(Element panelComentario) {
		this.panelComentario = panelComentario;
	}
	
}