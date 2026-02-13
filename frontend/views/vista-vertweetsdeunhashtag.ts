import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-vertweetsdeunhashtag')
export class VistaVertweetsdeunhashtag extends LitElement {
  static get styles() {
    return css`
      :host {
          display: block;
          height: 100%;
      }
      `;
  }

  render() {
    return html`
<vaadin-vertical-layout theme="spacing" style="width: 100%; height: 100%; position: absolute;">
 <vaadin-vertical-layout theme="spacing" style="align-self: stretch; height: 15%; align-items: center; justify-content: center;">
  <h1 id="tituloHashtag">#Titulo_hashtag</h1>
 </vaadin-vertical-layout>
 <vaadin-vertical-layout theme="spacing" id="panelTweetsHashtag" style="align-self: stretch; height: 85%; position: relative;"></vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
