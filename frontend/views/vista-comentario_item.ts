import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/text-area/src/vaadin-text-area.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-comentario_item')
export class VistaComentario_item extends LitElement {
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
<vaadin-vertical-layout theme="spacing" id="comentario" style="width: 100%;">
 <vaadin-vertical-layout style="border-radius: 15px; border: 1px solid gray; width: 100%;">
  <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 20%; color: black; font-size: 12px;">
   <vaadin-vertical-layout style="height: 100%; width: 50%; justify-content: center;">
    <vaadin-horizontal-layout style="width: 100%; height: 70%; margin-left: var(--lumo-space-m);">
     <vaadin-vertical-layout theme="spacing" style="height: 100%; width: 14%; align-self: center;" id="fotoPerfil_Comentario"></vaadin-vertical-layout>
     <vaadin-vertical-layout style="height: 100%; justify-content: center; width: 75%; align-self: center;">
      <label draggable="true" vaadin-dnd-layout-item="true" style="color: black; size: 10px; width: 100%; height: 100%;" id="nickComentarioL">
       <designer-text>
         nick_usuario 
        <label draggable="true" vaadin-dnd-layout-item="true" style="color: black; size: 10px" id="nickTweetL"></label>
       </designer-text></label>
      <label style="color: black; width: 100%; height: 100%;" id="nombreComentarioL">@nombre_usuario</label>
     </vaadin-vertical-layout>
    </vaadin-horizontal-layout>
   </vaadin-vertical-layout>
   <vaadin-vertical-layout theme="spacing" style="width: 50%; align-items: center; justify-content: center;">
    <vaadin-horizontal-layout style="width: 100%; height: 30%; margin-right: var(--lumo-space-m); align-items: center; justify-content: flex-end;">
     <label style="color: black; margin-right: var(--lumo-space-m);" id="fechaComentarioL">dia/mes/año</label>
    </vaadin-horizontal-layout>
   </vaadin-vertical-layout>
  </vaadin-horizontal-layout>
  <vaadin-text-area label="" placeholder="Add detailed explanation" id="contenidoComentarioL" style="width: 95%; height: 30%; align-self: center;" readonly></vaadin-text-area>
  <vaadin-horizontal-layout theme="spacing-s" style="width: 100%; justify-content: center; height: 30%; margin-left: var(--lumo-space-s); margin-right: var(--lumo-space-s); align-self: center; flex-shrink: 1; flex-grow: 0;" id="layoutImagen">
   <vaadin-vertical-layout id="contenidoSubidoComentario" style="width: 50%; height: 100%;"></vaadin-vertical-layout>
   <vaadin-vertical-layout id="contenidoSubidoComentario2" style="width: 50%; height: 100%;"></vaadin-vertical-layout>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 20%;">
   <vaadin-horizontal-layout style="width: 50%; margin-left: var(--lumo-space-l); height: 100%; justify-content: flex-start;">
    <vaadin-horizontal-layout theme="spacing-xs" style="align-self: center;">
     <vaadin-vertical-layout theme="spacing" id="meGustaVL" style="width: 70%; height: 100%;">
      <img style="width: 100%; height: 100%;" src="icons/meGusta.svg">
     </vaadin-vertical-layout>
     <label style="align-self: center;" id="meGustaComentarioL">N</label>
    </vaadin-horizontal-layout>
   </vaadin-horizontal-layout>
   <vaadin-horizontal-layout theme="spacing" style="width: 50%; justify-content: flex-end; margin-right: var(--lumo-space-l); align-items: center;">
    <vaadin-button id="Eliminarcomentario" style="background-color: #FF3B30; color: white; border-radius: 15px; width: 60%; height: 80%;" tabindex="0">
      Eliminar 
    </vaadin-button>
   </vaadin-horizontal-layout>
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
