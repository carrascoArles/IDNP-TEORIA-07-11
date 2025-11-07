### INTEGRANTES : 
-CARRASCO CHOQUE ARLES MELVIN 
-NINA SUYO DIEGO CLAUDIO  

EXPLICACION DEL PORQUE USAMOS SHAREDPREFERENCES:

- Técnicamente se usa porque:
- Tiene acceso inmediato en memoria.
- Es simple y rápido para configuraciones pequeñas.
- No requiere infraestructura adicional.
- Consume menos recursos que DataStore cuando los datos son mínimos.

En escenarios donde la app necesita velocidad de acceso sin flujos reactivos, SharedPreferences es más eficiente.

## Resumen técnico
# 📈 Resumen técnico: SharedPreferences vs DataStore

| Característica      | SharedPreferences                       | DataStore                                           |
|--------------------|----------------------------------------|---------------------------------------------------|
| **Velocidad de lectura** | Muy rápida (cacheada en memoria)     | Más lenta (lectura desde disco)                  |
| **Consistencia**       | Puede corromperse si se modifica desde múltiples hilos | Totalmente segura (basada en transacciones)      |
| **Modelo de datos**    | Clave-valor XML                        | Basado en protobuf o Preferences                 |
| **Compatibilidad**     | Desde API 1                             | Desde Jetpack (AndroidX)                         |
| **Soporte reactivo**   | Manual                                  | Integrado con Flow                               |
| **Ideal para**         | Configuración rápida y pequeña         | Configuración compleja, reactiva, o datos críticos |

---

##  Por qué usamos esta estructura

- **SharedPreferences / DataStore:** se usan para **configuraciones pequeñas**, rápidas de leer/escribir y persistentes entre sesiones.  
- **Room:** se utiliza para **datos estructurados o relaciones complejas**, como listas de medicamentos, usuarios o registros históricos.  
  - Permite consultas SQL avanzadas, integridad referencial y manejo eficiente de grandes volúmenes de datos.  
  - Más seguro y consistente para información crítica comparado con guardar todo en SharedPreferences/DataStore.  

>  En pocas palabras: **configuraciones → SharedPreferences/DataStore**, **datos persistentes complejos → Room**.
