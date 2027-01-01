# Seguridad

## Autenticación

El inicio de sesión usa Spring Security y la vista Vaadin `/login`. El correo se busca sin distinguir mayúsculas y minúsculas después de eliminar espacios exteriores. Las contraseñas registradas se almacenan con BCrypt. Los errores de autenticación muestran siempre el mensaje genérico «Correo o contraseña incorrectos».

La ruta `/registro` permite crear una cuenta pública; las cuentas nuevas reciben el rol `USUARIO`. La ruta `/` también es pública. El cierre de sesión está disponible en la barra superior cuando existe una sesión iniciada e invalida la sesión actual.

## Roles y rutas

Los roles se convierten en autoridades Spring Security con el prefijo `ROLE_`:

| Rol almacenado | Autoridad |
| --- | --- |
| `USUARIO` | `ROLE_USUARIO` |
| `ADMINISTRADOR` | `ROLE_ADMINISTRADOR` |

`/admin/ediciones` requiere `ADMINISTRADOR`. `/agrupacion` requiere cualquier sesión iniciada (`@PermitAll` en el control de acceso de rutas Vaadin). Quien no haya iniciado sesión es redirigido a `/login`; un usuario autenticado sin el rol requerido no puede acceder a la ruta de administración.
