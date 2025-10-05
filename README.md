## 🏠 Project Description: Offline-First RealEstate App

An **Offline-First** property listing application for the Android platform, strictly adhering to **Clean Architecture** principles. The application is built entirely with **Kotlin** and leverages modern Jetpack libraries to ensure a high-quality, maintainable, and robust codebase. The project also features **extensive Unit Testing** to guarantee the reliability of the core business logic.

### 🛠️ Technical Stack

| Component | Technology | Purpose |
| :--- | :--- | :--- |
| **Language** | **Kotlin** | Primary programming language. |
| **Architecture** | **Clean Architecture** & **MVVM** | Strict separation of concerns across Domain, Data, and Presentation layers. |
| **Concurrency** | **Kotlin Flow** & **Coroutines** | Handling asynchronous operations, efficient data streams, and managing background tasks. |
| **UI** | **Jetpack Compose** | Modern, declarative UI development. |
| **Networking** | **Retrofit** | Handling secure and efficient remote data fetching. |
| **Dependency Injection** | **Hilt** (Dagger) | Managing dependencies, ensuring testability, and simplifying lifecycle management. |
| **Data Persistence** | **Room** & **DataStore** | **Room** for structured listings data (SQLite), and **DataStore** for caching logic/preferences. |

### 🚀 Key Features & Strategy

- **Offline-First Policy:** Ensures seamless user experience with guaranteed local data availability.
- **Cache Policy:** Implements a robust caching mechanism with a **5-minute stale-while-revalidate strategy** to balance data freshness and network efficiency.
- **Quality Assurance:** Features **Unit Tests** across the Domain and Data layers to validate critical business rules and data flow integrity.
