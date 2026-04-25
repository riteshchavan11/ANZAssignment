# ANZ Assignment - Android Application

This is an Android application developed as part of the ANZ assignment. It demonstrates fetching a list of users from a remote API and showing their details using modern Android development practices.

## 📱 Screenshots

<p align="center">
  <img src="screenshots/user_list.png" width="250"/>
  <img src="screenshots/user_details.png" width="250"/>
</p>


https://github.com/user-attachments/assets/eebc8c81-2a69-4596-8865-673f068fb0e5


## Technologies Used

- **Kotlin**: The primary programming language used for development.
- **Jetpack Compose**: Used for building the entire UI with a declarative approach.
- **Hilt (Dagger)**: For Dependency Injection, ensuring modular and testable code.
- **Retrofit & Gson**: For making network requests and parsing JSON responses.
- **Coil**: For efficient image loading and caching.
- **Navigation Compose**: Handles in-app navigation between the user list and detail screens.
- **Coroutines & Flow**: Used for asynchronous programming and reactive data streams.
- **Clean Architecture**: The project follows Clean Architecture principles, separating code into `data`, `domain`, and `presentation` layers.
- **MVVM Pattern**: Used to manage UI-related data and logic in a lifecycle-conscious way.
- **Unit Testing**: Implemented using JUnit, Mockk, and Kotlinx Coroutines Test.

## Project Structure

- `data`: Contains API service definitions, DTOs, and repository implementations.
- `domain`: Contains business logic, including Use Cases and Repository interfaces.
- `presentation`: Contains UI components (Composables), ViewModels, and the MainActivity.
- `ui.theme`: Contains the theme and styling configurations for the app.

## Assumptions

- **API Configuration**: The base URL is configured within the network module.
- **Error Handling**: Basic error handling is implemented to show error messages when data fetching fails.
- **Navigation**: Simple route-based navigation is used for moving between screens.
- **State Management**: `MutableStateFlow` is used in the ViewModel to manage and expose UI state.

## Potential Improvements

- **Offline Support**: Integrate **Room Database** to cache user data for offline viewing.
- **Pagination**: Implement pagination (using the Paging 3 library) to handle large lists of users efficiently.
- **Pull-to-Refresh**: Add a pull-to-refresh mechanism to the user list screen.
- **Search Functionality**: Include a search bar to allow users to filter the list.
- **Comprehensive Testing**: Expand test coverage to include UI/Integration tests using Compose Test Rule.
- **Advanced Error Handling**: Implement a more robust error handling strategy with custom error types and user-friendly messages.
- **Dark Mode Optimization**: Further refine the UI for a seamless Dark Mode experience.
