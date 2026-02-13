import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/text-field/src/vaadin-text-field.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';

@customElement('vista-vercomentarios')
export class VistaVercomentarios extends LitElement {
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
<vaadin-vertical-layout style="width: 100%; height: 100%; position: absolute;">
 <vaadin-horizontal-layout id="tweetLayout" style="width: 100%; height: 30%; position:relative; flex-shrink: 0; align-self: stretch; flex-grow: 1;"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" id="comentarioTituloLayout" style="width: 100%; height: 8%; justify-content: center;">
  <h1 id="comentarioTituloL" style="align-self: center; font-size: 24px;">Comentarios</h1>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" id="responderTweetLayout" style="width: 100%; height: 8%; margin-right: var(--lumo-space-s); margin-left: var(--lumo-space-m); align-self: stretch; margin-top: var(--lumo-space-s);">
  <vaadin-horizontal-layout theme="spacing" style="width: 70%; height: 100%; justify-content: center;">
   <vaadin-text-field label="" placeholder="" id="contenidoComentarioTF" style="align-self: center; width: 80%;" type="text"></vaadin-text-field>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout theme="spacing" style="width: 30%; height: 100%; justify-content: flex-start; align-items: center; align-self: center;">
   <vaadin-button id="Enviarcomentario" style="width: 60%; align-self: center; border-radius: 15px;margin-right: var(--lumo-space-xl); border-radius: 15px; color: white; background-color: #4da6ff; " tabindex="0">
     Responder 
   </vaadin-button>
  </vaadin-horizontal-layout>
 </vaadin-horizontal-layout>
 <vaadin-vertical-layout id="listaComentariosLayout" style="width: 100%; height: 54%; position: relative;"></vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
