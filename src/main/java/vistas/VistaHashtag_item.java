package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;


@Tag("vista-hashtag_item")
@JsModule("./views/vista-hashtag_item.ts")
public class VistaHashtag_item extends LitTemplate {

    @Id("hashtag")
	private Label hashtag;
	@Id("num_tweets")
	private Label num_tweets;
	@Id("titulo")
	private Label titulo;
	@Id("hashtagLayout")
	private HorizontalLayout hashtagLayout;

	public VistaHashtag_item() {
        // You can initialise any data required for the connected UI components here.
  }

	public Label getHashtag() {
		return hashtag;
	}

	public void setHashtag(Label hashtag) {
		this.hashtag = hashtag;
	}

	public Label getNum_tweets() {
		return num_tweets;
	}

	public void setNum_tweets(Label num_tweets) {
		this.num_tweets = num_tweets;
	}

	public Label getTitulo() {
		return titulo;
	}

	public void setTitulo(Label titulo) {
		this.titulo = titulo;
	}

	public HorizontalLayout getHashtagLayout() {
		return hashtagLayout;
	}

	public void setHashtagLayout(HorizontalLayout hashtagLayout) {
		this.hashtagLayout = hashtagLayout;
	}
	
	

}