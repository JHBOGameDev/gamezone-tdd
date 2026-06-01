# Registro de Defectos

## Defecto 01
- **Caso:** Jugador baneado (activo=false)
- **Esperado:** BANEADO
- **Obtenido:** EXITOSO (antes de implementar validación)
- **Causa probable:** Ausencia de validación del estado activo en GameRegistry
- **Estado:** Cerrado ✅

## Defecto 02
- **Caso:** Username con menos de 4 caracteres
- **Esperado:** USERNAME_INVALIDO
- **Obtenido:** EXITOSO
- **Causa probable:** Falta de validación de longitud mínima del username
- **Estado:** Cerrado ✅

## Defecto 03
- **Caso:** Jugador con edad 100
- **Esperado:** MAYOR
- **Obtenido:** EXITOSO
- **Causa probable:** Ausencia de validación de límite superior de edad
- **Estado:** Cerrado ✅