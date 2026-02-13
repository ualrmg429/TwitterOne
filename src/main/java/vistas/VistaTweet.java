package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;

@Tag("vista-tweet")
@JsModule("./views/vista-tweet.ts")
public class VistaTweet extends LitTemplate {

	@Id("panelTweet")
	private Element panelTweet;

	public VistaTweet() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getPanelTweet() {
		return panelTweet;
	}

	public void setPanelTweet(Element panelTweet) {
		this.panelTweet = panelTweet;
	}
	
	

}