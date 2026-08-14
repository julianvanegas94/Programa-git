# Trazabilidad de artefactos a implementación

La implementación toma como referencia los casos de uso documentados previamente.

## Agendar Cita Médica
El documento define: paciente autenticado, selección de especialidad y fecha/hora, validación de disponibilidad, confirmación y registro de la cita.

Código:
- `agendar-cita.jsp`
- `CitaServlet`
- `CitaDAO`
- `Cita`
- tabla `citas`

## Cancelar Cita
El documento define: acceso a Mis citas, selección de una cita, confirmación, liberación del horario y notificación.

Código:
- `mis-citas.jsp`
- `CancelarCitaServlet`
- `MisCitasServlet`
- `CitaDAO`
- campo `estado` de la tabla `citas`

## Gestionar disponibilidad médica
El documento define: médico autenticado, consulta de horarios y adición/modificación/eliminación de bloques con validación de conflictos.

Código:
- `disponibilidad.jsp`
- `DisponibilidadServlet`
- `DisponibilidadDAO`
- `Disponibilidad`
- tabla `disponibilidad`

## Arquitectura
JSP/HTML -> Servlet -> DAO -> JDBC/Connector-J -> MySQL.

## Versionamiento
El proyecto se entrega preparado para Git y GitHub mediante el repositorio indicado en `docs/enlace-repositorio.txt`.
