package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.dom.Element;

@Tag("vista-vertweetsdeunhashtag")
@JsModule("./views/vista-vertweetsdeunhashtag.ts")
public class VistaVertweetsdeunhashtag extends LitTemplate {

    @Id("tituloHashtag")
	private H1 tituloHashtag;
	@Id("panelTweetsHashtag")
	private Element panelTweetsHashtag;

	public VistaVertweetsdeunhashtag() {
        // You can initialise any data required for the connected UI components here.
    }

	public H1 getTituloHashtag() {
		return tituloHashtag;
	}

	public void setTituloHashtag(H1 tituloHashtag) {
		this.tituloHashtag = tituloHashtag;
	}

	public Element getPanelTweetsHashtag() {
		return panelTweetsHashtag;
	}

	public void setPanelTweetsHashtag(Element panelTweetsHashtag) {
		this.panelTweetsHashtag = panelTweetsHashtag;
	}
	

}