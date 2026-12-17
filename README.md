\# Gestión operativa de cocinas profesionales



Proyecto final de ciclo de Desarrollo de Aplicaciones Multiplataforma (Tunivers Formación, curso 2026/2027).

Autor: Juan García Álvarez.



\## Objetivo



Aplicación para la gestión operativa de una cocina profesional, orientada al control APPCC:



\- \*\*Aplicación móvil Android\*\* (Java, SQLite): pedidos y recepciones con lectura de códigos de barras y de albaranes, control de temperaturas y caducidades, lotes vinculados a elaboraciones y servicios, notas y checklists de turno. Funciona sin conexión.

\- \*\*Interfaz de gestión del encargado\*\* (Java, JavaFX): consulta de registros, stock e inventario, usuarios, roles y configuración. Se sincroniza con los dispositivos cuando están en la red local del establecimiento.



\## Estructura del repositorio



| Carpeta | Contenido |

|---|---|

| `docs/` | Anteproyecto, roadmap, diseño, memoria, pruebas y seguimiento |

| `design/` | Archivos editables de diagramas y bocetos |

| `shared/` | Esquema de base de datos común (`schema.sql`) y contrato de sincronización |

| `mobile/` | Proyecto Android (Android Studio) |

| `desktop/` | Proyecto JavaFX (Eclipse IDE) |

| `test-data/` | Datos de prueba anonimizados (albaranes, códigos, CSV) |

| `tools/` | Scripts auxiliares |



\## Requisitos



\- Android Studio (versión estable) y JDK 17

\- Eclipse IDE for Java Developers y OpenJFX

\- Un dispositivo Android con depuración USB, o un emulador



\## Convenciones



\- Rama `main` estable. Una rama por iteración (`iter-1-base-android`, etc.).

\- Mensajes de commit con el número de tarea del roadmap: `\[4.4] Parseo de GS1-128`.

\- Versiones etiquetadas al cerrar cada iteración (`v0.1`, `v0.2`, …).

\- No se suben datos personales reales ni binarios (APK, ejecutables). Los binarios se publican como \*Releases\*.



\## Estado



Fase 0 en curso. Seguimiento de tareas en `docs/seguimiento/`.

