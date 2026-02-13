import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/button/src/vaadin-button.js';

@customElement('vista-usuario_item')
export class VistaUsuario_item extends LitElement {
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
<vaadin-vertical-layout width: 100%; height: align-items: center; flex-grow: 1; flex-shrink: 0; align-self: stretch; border-radius: 15px; border: 1px solid gray;" id="usuario">
 <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 100%; align-items: center; justify-content: flex-start;">
  <vaadin-horizontal-layout id="usuarioLayout" style="width: 100%; height: 100%; align-items: center; justify-content: flex-start;">
   <vaadin-horizontal-layout theme="spacing-xs" style="width: 50%; height: 100%; justify-content: flex-start;">
    <vaadin-vertical-layout id="fotoPerfil" style="width: 30%; height: 100%; align-self: center; align-items: flex-start;"></vaadin-vertical-layout>
    <vaadin-vertical-layout style="justify-content: center; height: 100%; align-self: center; align-items: flex-start; width: 70%;">
     <label id="nickListaUsuariosL" style="align-self: flex-start;">nick_usuario</label>
     <label id="nombreListaUsuarioL" style="align-self: flex-start;">nombre_usuario</label>
    </vaadin-vertical-layout>
   </vaadin-horizontal-layout>
   <vaadin-horizontal-layout theme="spacing" style="width: 50%; align-items: center; margin-right: var(--lumo-space-m); height: 100%; justify-content: flex-end;">
    <label id="nSeguidoresListaUsuarioL" style="width: 100%; height: 100%;">N seguidores </label>
   </vaadin-horizontal-layout>
  </vaadin-horizontal-layout>
  <vaadin-button id="Seguir" style="border-radius: 15px; color: white; background-color: #4da6ff; width: 50%;" tabindex="0">
    Seguir 
  </vaadin-button>
  <vaadin-button id="banearUsuarioListaB" style="background-color: #DFAF2C; color: white; border-radius: 15px; width: 15%;" tabindex="0">
    Banear 
  </vaadin-button>
  <vaadin-button id="Eliminarusuario" style="background-color: #FF3B30; color: white; border-radius: 15px; width: 15%;" tabindex="0">
    Eliminar 
  </vaadin-button>
 </vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
