# Configuración personal de TechShop

Se conservaron el nombre TechShop, el proyecto Maven original, el SQL original y los derechos de 2025.

## Aiven
Configura DB_URL, DB_USERNAME y DB_PASSWORD con los valores de tu propio servicio MySQL en Aiven. La URL debe mantener el formato:

`jdbc:mysql://HOST:PUERTO/techshop?ssl-mode=REQUIRED`

## Firebase
Crea tu proyecto, habilita Storage, genera una cuenta de servicio y descarga su JSON. Renómbralo como `firebase-service-account.json` y colócalo en `src/main/resources/firebase/`. Configura FIREBASE_BUCKET con el bucket de tu proyecto.

El JSON real está ignorado por Git para que la clave privada no se publique.
