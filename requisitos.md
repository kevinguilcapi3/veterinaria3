# Requisitos funcionales — Clínica Veterinaria San Roque

## Incluidos en esta fase

- **RF01.** Al iniciar, cargar los pacientes de prueba con fichas consecutivas desde 1: Firulais, Misha, Tambor y Rocky, con los datos indicados en la entrevista.
- **RF02.** Registrar pacientes de las especies perro, gato o conejo. Asignar automáticamente el siguiente número de ficha, sin un límite fijo de pacientes.
- **RF03.** Validar que la edad no sea negativa, que el peso sea mayor que cero y que los campos de texto requeridos no estén vacíos. No registrar otras especies.
- **RF04.** Mostrar la lista completa de pacientes registrados.
- **RF05.** Buscar y mostrar todas las mascotas de un dueño por su nombre, sin distinguir mayúsculas de minúsculas.
- **RF06.** Ofrecer ocho turnos diarios de una hora, de 09:00 a 16:00. Mostrar los turnos libres y permitir como máximo una atención por turno.
- **RF07.** En una sola operación, seleccionar un paciente por ficha, asignarle un turno libre, registrar su atención y cobrarla. Avisar si la ficha no existe o el turno está ocupado.
- **RF08.** Cobrar la consulta según la especie: perro $25, gato $20 y conejo $18. Agregar $5 únicamente a perros que pesen más de 25 kg.
- **RF09.** Aplicar un descuento del 15% únicamente al valor de la consulta si el paciente tiene más de 10 años. No aplicar el descuento al precio de las vacunas.
- **RF10.** Permitir registrar de cero a tres vacunas por atención, a $12 cada una, y mostrar por separado consulta, vacunas y total en dólares con centavos.
- **RF11.** Mostrar el resumen del día: recaudación total, cantidad de atenciones por especie y cantidad total de vacunas aplicadas.
- **RF12.** Usar una interfaz gráfica de escritorio sencilla, con menú y secciones para pacientes, agenda y cobro, y resumen diario. Mostrar instrucciones claras y mensajes cuando una acción se complete o falten datos.
- **RF13.** Mantener los datos solo durante la ejecución actual; no se requiere persistencia al cerrar el programa.

## Fuera de alcance

- Registrar loros, tortugas u otras especies exóticas.
- Enviar recordatorios por WhatsApp.
- Ofrecer baño o peluquería.
- Emitir facturación electrónica.
- Guardar pacientes o atenciones entre ejecuciones del programa.
