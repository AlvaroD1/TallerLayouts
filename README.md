# Informe del proyecto: diseños de interfaz en Android

## Objetivo

El proyecto presenta ejemplos prácticos de los principales contenedores de vistas de Android: `LinearLayout`, `RelativeLayout`, `ConstraintLayout`, `FrameLayout` y `GridLayout`. La pantalla de ejercicios reúne los ejemplos en una vista desplazable.

## Ejercicios implementados

- **LinearLayout:** tarjeta de perfil con imagen, biografía y tres botones distribuidos mediante `layout_weight`.
- **RelativeLayout:** tarjeta de noticia con imagen, título, fecha, autor y botón alineado al borde inferior de la imagen.
- **ConstraintLayout:** formulario de inicio de sesión con correo, contraseña, casilla «Recordarme» y botones «Ingresar» y «Cancelar» separados por una guideline.
- **FrameLayout:** insignia superpuesta a un ícono y banner con texto sobre una imagen.
- **GridLayout:** teclado de calculadora de cuatro columnas, pantalla de resultado y tecla «=» extendida a dos columnas.

## Tarea 1
- **Cambia el layout_weight del segundo botón a 2. ¿Qué ocurre y por qué?**
  
El botón aumento de tamaño ocupando mas espacio que los otros dos botones

## Tarea 2
- **Reflexiona: ¿qué pasaría si eliminas el id de la imagen? ¿Por qué las demás vistas dejarían de
posicionarse bien?**

Si eliminamos el id de la imagen pero mantenemos sus referencias la compilación fallaría porque ya no tendría un destino

## Tarea 3
- **Elimina una restricción horizontal de cualquier vista y observa qué ocurre en el emulador.
Explica el resultado.**

Al eliminar la restricción horizontal se pierde la referencia para ubicar la vista, lo que pasa es que se deja de ver correctamente y todo se vería afectado mostrando ya sea todo a la derecha o a la izquierda

## Tarea 4 
- **Cambia el orden de las vistas en el XML. ¿Qué vista queda al frente y por qué?**
  
La ultima vista declarada es que se muestra delante del resto

## Respuestas de verificación

1. **¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?**  
   Permite posicionar vistas mediante restricciones y construir interfaces complejas con una jerarquía más plana. Esto puede reducir el costo de medir y dibujar layouts muy anidados. No siempre reemplaza a `LinearLayout`: conviene elegir el contenedor que haga el diseño más claro y adecuado.

2. **¿Para qué sirve usar 0dp junto con `layout_weight`?**  
   En un `LinearLayout`, `0dp` en la dimensión de su orientación permite que `layout_weight` reparta el espacio disponible proporcionalmente entre las vistas. Por ejemplo, en una fila con pesos 1 y 2, la segunda vista recibe el doble del espacio asignado a la primera. No es una regla específica de `ListView`.

3. **¿Cuál es la diferencia entre `gravity` y `layout_gravity`?**  
   `gravity` alinea el contenido dentro de una vista o los elementos dentro de un contenedor. `layout_gravity` indica cómo se alinea una vista dentro de su contenedor padre, cuando ese contenedor admite dicha propiedad.

4. **¿Por qué se recomienda usar `dp` para medidas y `sp` para texto?**  
   `dp` proporciona dimensiones independientes de la densidad de pantalla para elementos de interfaz. `sp` se usa para tamaños de texto y también considera las preferencias de escala de fuente y accesibilidad del usuario.

5. **¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**  
   Una jerarquía demasiado profunda puede aumentar el trabajo de medición y dibujo, dificultar el mantenimiento y hacer más compleja la interfaz. Se puede reducir evitando contenedores innecesarios y usando una jerarquía más plana; `ConstraintLayout` puede ayudar en pantallas con relaciones complejas.

## Conclusión

Los ejercicios muestran que cada layout responde a necesidades distintas: organizar elementos linealmente, relacionarlos, restringirlos, superponerlos o distribuirlos en una cuadrícula. La elección depende de la estructura de la pantalla; una jerarquía clara y poco profunda favorece el rendimiento y el mantenimiento.

## Captura Ejercicio 1
<img width="305" height="692" alt="image" src="https://github.com/user-attachments/assets/e2b62ef6-b528-407f-a033-306b9fed6858" />

## Captura Ejercicio 2
<img width="298" height="152" alt="image" src="https://github.com/user-attachments/assets/8bd87938-5667-4464-a3c3-ae80033303c9" />

## Captura Ejercicio 3
<img width="306" height="677" alt="image" src="https://github.com/user-attachments/assets/37be20a0-1670-4dd1-879a-b131da25eb07" />

## Captura Ejercicio 4
<img width="302" height="345" alt="image" src="https://github.com/user-attachments/assets/938a1e72-5854-41a2-b877-71136f9ee9d4" />

## Captura Ejercicio 5
<img width="280" height="325" alt="image" src="https://github.com/user-attachments/assets/5bcf7725-69d8-4a11-acb0-e783d6d6096e" />
