Feature: Búsqueda de producto en Mercado Libre con usuario autenticado

Scenario: Buscar zapatillas Skechers específicas tras validación de seguridad
Given que el usuario accede a la página principal de Mercado Libre Perú
And selecciona la opción de ingresar a su cuenta
When el usuario ingresa sus credenciales válidas
      | usuario            | clave   |
      | test@gmail.com | ******** |
And resuelve el desafío de reCAPTCHA manualmente
And selecciona el método de verificación por Código QR
And escanea el código desde su dispositivo móvil
Then el sistema permite el acceso a la sesión
And el bot busca "Skechers Billion 2 177345 WNT" en la barra de búsqueda
And selecciona el primer resultado de la lista
And se verifica que la navegación fue exitosa