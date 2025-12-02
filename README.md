# Birthday Card – Android Client

Android application that connects to a remote **Birthday Server App** via WebSocket  
and displays a themed birthday card based on the received data.

## Technologies

- **Kotlin**
- **Jetpack Compose**
- **Hilt (DI)**
- **Clean Architecture + Feature Modules**
- **OkHttp WebSocket**
- **Coil Compose**
- **Navigation Compose**

## Architecture
```
core/
    essentials/      # result class
    theme/           # theme + helpers
features/birthday/
    domain/          # entities + use cases
    data/            # repository, WebSocket, DTOs
    presentation/
        connection/  # IP/port input screen
        card/        # birthday card UI
        theme/       # theming system + resources
        navigation/  # routes + NavHost
```

## Networking
### WebSocket URL
```ws://<ip>:<port>/nanit```
### Server response example
```
{
  "name": "Cristiano",
  "dobMillis": 1700000000000,
  "theme": "FOX"
}
```

## How to Run
- Run the server app. It will show the IP address you must connect to.
- Open this client app and enter IP and Port.

## Requirements
- minSdk 24
- targetSdk 36
- compileSdk 36