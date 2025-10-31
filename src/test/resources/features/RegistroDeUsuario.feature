#language: es

Característica: Registro de usuario

  Yo como usuario quiero registarme en la pagina de alkomprar para
  tener una cuenta activa

  Escenario: Registro de usuario exitoso
    Dado que el usuario abre la pagina de alkomprar
    Y pulsa el boton de mi cuenta
    Cuando el suario ingresa el correo registrado
      | Correo                | Nombre | Apellido | Telefono   |
      | genera.t.or@gmail.com | Jose   | pinto    | 3202155896 |
    Entonces vera el panel de perfil de usuario
