# Bitácora de uso de GitHub Copilot

> Borrador basado en el trabajo de esta solución. Antes de entregar, ajusten los prompts y las correcciones para que reflejen fielmente lo que su pareja escribió y revisó en Copilot.

## 1. Extracción de requerimientos

**Prompt modelo:** «A partir de esta entrevista, enumera los requerimientos funcionales, las reglas de negocio y lo que queda fuera de alcance. Presta atención a las correcciones que hace la clienta».

**Qué se corrigió:** Se tomó el límite vigente de perro grande como más de 25 kg, no más de 30 kg. Se aclaró que el descuento por edad aplica solo a la consulta si el paciente tiene más de 10 años; cada vacuna cuesta $12.

## 2. Diseño orientado a objetos

**Prompt modelo:** «Propón un diseño Java sencillo con una clase abstracta para pacientes, subclases perro/gato/conejo, una clase para la atención y una clínica que gestione fichas, turnos y cobros».

**Qué se corrigió:** La tarifa adicional por peso se dejó únicamente en `Perro`, mediante sobrescritura polimórfica. Los pacientes se almacenan en `ArrayList`; los ocho turnos fijos se representan con un arreglo.

## 3. Agenda y cobro

**Prompt modelo:** «Implementa la operación de atender: ficha existente, turno libre, de cero a tres vacunas, descuento para pacientes de 10 años o más solo en consulta, y desglose de valores».

**Qué se corrigió:** Se verificó que el turno se marque ocupado solo después de comprobar ficha, turno y número de vacunas; así no se bloquea por una entrada inválida.

## 4. Interfaz gráfica y validación

**Prompt modelo:** «Cambia el menú de consola por una interfaz de escritorio Java Swing con pestañas de pacientes, agenda y cobro, y resumen diario. Valida los datos ingresados».

**Qué se corrigió:** Se prefirieron formularios, botones y listas sencillas. Se agregó un menú para salir o consultar la ayuda; los errores y confirmaciones aparecen en cuadros de diálogo, y el personal puede ver el nombre de la mascota junto a cada turno.

## 5. Revisión de casos de prueba

**Prompt modelo:** «Revisa estos casos: perro de 25 kg, perro de más de 25 kg, paciente de 10 y de 11 años, una vacuna, búsqueda de Carla Vega y dos intentos de usar el mismo turno».

**Qué se corrigió:** El recargo es estrictamente para peso mayor de 25 kg. El descuento empieza al superar los 10 años y no se aplica al costo fijo de $12 por vacuna. La búsqueda de Carla devuelve tanto a Misha como a Tambor y el segundo uso del turno se rechaza.
