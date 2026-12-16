# AutoHub

A community platform for car enthusiasts, consisting of an **ASP.NET Core web application** and a **native Android app** that share one backend and database.

Built as a seminar project at the Faculty of Sciences, University of Novi Sad.

![Home page](docs/images/home-page.png)

## Features

**Web and Android**
- Registration and login, with hashed passwords
- Posts by type (such as questions), with filtering and responses
- Car meet-ups shown on a map
- User profiles with car details and a photo gallery

**Web only**
- Car modifications on user profiles

**Android only**
- GPS speedometer
- Route timing between a start and a finish marker, with maximum and average speed, distance and time
- Saved routes, stored locally on the device

## Tech stack

| Part | Technology |
|---|---|
| Web and API | C#, ASP.NET Core MVC (.NET 8), Entity Framework Core, Razor |
| Web maps | Leaflet with OpenStreetMap |
| Android | Java, MVVM, Retrofit, Room, Glide, Google Maps SDK, Fused Location Provider |
| Database | Microsoft SQL Server |

## Architecture

The MVC controllers serve the web app and the API controllers serve the Android app. Both use the same service, repository and model layers.

![Architecture](docs/images/architecture.png)

## Screenshots

| Profile | Responses |
|---|---|
| ![Profile](docs/images/profile-owner.png) | ![Responses](docs/images/responses-page.png) |

## Repository structure

```
├── android/    Android application (Gradle project)
├── database/   SQL Server schema script
├── docs/       Full project report (Serbian) and images
└── web/        ASP.NET Core MVC application and REST API
```

## Getting started

### 1. Database

Open `database/AutoHubDbScript.sql` in SQL Server Management Studio, change the `FILENAME` paths at the top to match your installation, and run it. The script creates the tables only, so add rows to `CarBrand`, `CarModel`, `Modifications` and `MessageType` to fill the dropdowns.

### 2. Web application

Requires the .NET 8 SDK. Adjust the connection string in `web/Data/DataBaseContext.cs` if your server is not `localhost\SQLEXPRESS`, then:

```bash
cd web
dotnet run
```

The application listens on `http://localhost:5189`.

### 3. Android application

1. Open `android/` in Android Studio.
2. In `app/src/main/res/values/strings.xml`, replace `YOUR_GOOGLE_MAPS_API_KEY` with your own key.
3. The default server address, `10.0.2.2`, reaches your computer from the Android emulator. For a physical device, set your computer's local IP address in both `strings.xml` (`base_url`) and `RetrofitClient.java` (`BASE_URL`).
4. Start the web application, then run the app.

## Author

Vukašin Zlatković
