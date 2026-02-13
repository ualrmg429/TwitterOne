import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/text-area/src/vaadin-text-area.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-verperfil')
export class VistaVerperfil extends LitElement {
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
 <vaadin-vertical-layout style="width: 100%; height: 550px; align-self: stretch; align-items: stretch; flex-grow: 1; flex-shrink: 0;" theme="spacing-xs">
  <vaadin-horizontal-layout style="width: 100%; height: 35%; justify-content: center; flex-shrink: 1;" src="">
   <vaadin-vertical-layout id="fotoFondoI" style="width: 100%; height: 100%;"></vaadin-vertical-layout>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 40%; flex-shrink: 1;">
   <vaadin-vertical-layout style="width: 50%; height: 100%; margin-left: var(--lumo-space-xl); flex-shrink: 1;">
    <vaadin-vertical-layout id="fotoPerfil_Verperfil" style="width: 25%; height: 30%;"></vaadin-vertical-layout>
    <label id="nickPerfilL" style="width: 100%; height: 10%;">Nick de usuario</label>
    <label id="nombrePerfilL" style="width: 100%; height: 10%;">nombre_usuario </label>
    <vaadin-text-area label="" placeholder="Descripción" id="descripcionPerfilL" style="width: 100%; height: 50%; align-self: stretch; color: black; /* color del texto */
  background-color: white; /* opcional: fondo blanco */
  border: none; /* quita el contorno */
  box-shadow: none; /* quita el resaltado de foco */
  " readonly></vaadin-text-area>
   </vaadin-vertical-layout>
   <vaadin-vertical-layout theme="spacing-xs" style="width: 50%; height: 100%; justify-content: center; flex-shrink: 1;">
    <vaadin-button id="editarPerfilB" style="color: black; align-self: center; border-radius: 15px; width: 60%;" tabindex="0">
      Editar perfil 
    </vaadin-button>
    <vaadin-button id="Seguir" style="width: 60%; align-self: center; border-radius: 15px; color: white; background-color: #4da6ff;" tabindex="0">
      Seguir 
    </vaadin-button>
    <vaadin-button id="Bloquear" style="width: 60%; align-self: center; border-radius: 15px; color: white; background-color: #FF7043;" tabindex="0">
      Bloquear 
    </vaadin-button>
    <vaadin-horizontal-layout theme="spacing" id="botonesAdminLayout" style="width: 100%; height: 100%; justify-content: center; align-items: center;">
     <vaadin-button id="Eliminarusuario" style="width: 40%; border-radius: 15px; color: white; background-color: #FF3B30; " tabindex="0">
       Eliminar 
     </vaadin-button>
     <vaadin-button id="BanearUsuarioPerfilB" style="width: 40%; border-radius: 15px; color: white; background-color: #FF7043;" tabindex="0">
       Banear 
     </vaadin-button>
    </vaadin-horizontal-layout>
   </vaadin-vertical-layout>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout theme="spacing" style="height: 5%; width: 90%; margin-left: var(--lumo-space-xl); margin-right: var(--lumo-space-xl); flex-shrink: 1;">
   <vaadin-horizontal-layout theme="spacing" style="width: 50%; height: 100%;">
    <label id="fechaPerfilL">Se unió el dia/mes/año </label>
   </vaadin-horizontal-layout>
   <vaadin-horizontal-layout theme="spacing" style="width: 43%; justify-content: flex-end; height: 100%;">
    <label id="numSegPerfil">N seguidores</label>
    <label id="numSeguidosPerfil">N seguidos </label>
   </vaadin-horizontal-layout>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout style="height: 10%; width: 100%; border-top: 1px solid gray; border-bottom: 1px solid gray; padding-right: var(--lumo-space-s); padding-left: var(--lumo-space-s); flex-shrink: 1;">
   <vaadin-horizontal-layout id="verPostsB" style="width: 50%; justify-content: center; height: 100%; flex-shrink: 1;">
    <label style="align-self: center;">Posts </label>
   </vaadin-horizontal-layout>
   <vaadin-horizontal-layout id="verMeGustasB" style="width: 50%; justify-content: center; height: 100%; flex-shrink: 1;">
    <label style="align-self: center;">Me gusta</label>
   </vaadin-horizontal-layout>
  </vaadin-horizontal-layout>
 </vaadin-vertical-layout>
 <vaadin-vertical-layout id="listaPostsLayout" style="width: 100%; align-self: stretch; align-items: stretch; flex-grow: 0; height: 100%; flex-shrink: 1;"></vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
