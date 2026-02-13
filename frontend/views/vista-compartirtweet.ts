import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@polymer/iron-icon/iron-icon.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/text-area/src/vaadin-text-area.js';

@customElement('vista-compartirtweet')
export class VistaCompartirtweet extends LitElement {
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
<vaadin-vertical-layout theme="spacing" style="width: 100%; height: 100%; position:absolute; align-items: center; justify-content: center;">
 <vaadin-vertical-layout style="flex-grow: 0; width: 65%; height: 60%; border-radius:15px; border: 1px solid gray;">
  <vaadin-vertical-layout theme="spacing" id="cerrarLayout" style="margin-top: var(--lumo-space-xs); margin-left: var(--lumo-space-s);">
   <iron-icon icon="lumo:cross" id="cerrar"></iron-icon>
  </vaadin-vertical-layout>
  <vaadin-horizontal-layout theme="spacing" style="flex-grow: 0; align-self: stretch; height: 20%; width: 100%;">
   <vaadin-vertical-layout style="width: 8%; flex-grow: 0; margin-left: var(--lumo-space-xs);">
    <img style="height: 100%; flex-grow: 0; width: 100%;" src="img/default-avatar-profile-icon-of-social-media-user-vector.jpg" id="fotoPerfil_Retweet">
   </vaadin-vertical-layout>
   <vaadin-vertical-layout theme="spacing" style="width: 80%; height: 100%;">
    <vaadin-text-area placeholder="Contenido del retweet" id="contenidoRetweet" style="flex-grow: 0; height: 100%; flex-shrink: 0; width: 100%;"></vaadin-text-area>
   </vaadin-vertical-layout>
  </vaadin-horizontal-layout>
  <vaadin-vertical-layout theme="spacing" style="flex-grow: 0; flex-shrink: 1; width: 100%; height: 55%; align-self: center; justify-content: center; align-items: stretch;" id="tweetCompartirLayout"></vaadin-vertical-layout>
  <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 15; justify-content: flex-end;">
   <vaadin-button id="compartirB" style="margin-right: var(--lumo-space-xl); align-self: center;" tabindex="0">
     Compartir 
   </vaadin-button>
  </vaadin-horizontal-layout>
 </vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
