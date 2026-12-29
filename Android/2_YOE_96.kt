1. What is the Android Architecture Components Library? List some of its main components.
-> It is a set of libraries, classes, and functions with which a developer can create an app easily and effectively
-> Main Components: ViewModel, LiveData, Room, Paging, Fragment Component, WorkManager


2. Explain the role of ViewModel in MVVM architecture.
-> View <--> ViewModel <--> Model


3. How do LiveData and MutableLiveData differ?
-> LiveData is read/Immutable only class
-> MutableLiveData is mutable in nature
-> LiveData is an abstract class, and MutableLiveData is a child class of the LiveData class


4. Why and when should you use a Repository pattern in Android?
-> When we have to take data from different data sources, then we can use the Repository Pattern


5. What are Android WorkManager and its primary use cases?
-> WorkManager schedules and manages different tasks in the background
-> WorkManager guarantees that tasks will execute in the background
-> OneTimeWorkRequest, PeriodicWorkRequest | constraints | data send received from WM | Retrurn success and fail result


6. Describe the difference between onCreate() and onStart() in an Activity.
-> onCreate(): When the activity is created for the first time
-> onStart(): When the Activity is about to become visible


7. What is the role of ViewBinding and how is it different from findViewById()
-> ViewBinding and findViewById are both used to access views 
-> ViewBinding generates a binding class so you have direct access to views


8. What is the purpose of DataBinding and how is it different from ViewBinding?
-> DataBinding is used to bind UI Components directly to a data source
-> DataBinding allows two-way binding; changes in the object will be reflected in the UI
-> ViewBinding generates classes that provide direct access to views in the layout


9. Explain Coroutines in the context of Android.
-> Explain coroutines 


10. What is an Android Service and how would you start it?
-> A Service is a core component in Android
-> A Service is used to run long-running tasks in the background without a user interface
-> It uses startService() methid to start


Activity, Fragment, and Lifecycle
===================================


11. Describe the Activity lifecycle in Android.
-> lifecycle | activity has its own lifecycle | methods | activity restart story



12. What are the primary differences between Activities and Fragments?
-> Activity: core comp | has lifecycle | not dependent | declare manifest
-> Fragment: !core comp| has lifecycle | dependent | no need to declare


13. How would you handle configuration changes in Android without recreating the Activity?
-> By overriding onSaveInstanceState(), and using ViewModel


14. Explain the role of onSaveInstanceState() and onRestoreInstanceState().
-> onSaveInstanceState: save state before the activity is destroyed (called before destroy)
-> onRestoreInstanceState: when the activity is newly recreated (called after recreation)


15. What is the purpose of the FragmentManager?
-> Which manages the lifecycle of fragments
-> Manages the back stack of fragments
-> Manages creation, change, and destruction of fragments


16. How do you pass data between two Fragments?
-> By using an interface
-> By SafeArgs in the Navigation component
-> By a Shared ViewModel


17. When would you use startActivityForResult() and what alternatives are available in modern Android?
-> We start an activity to get the result
-> When we want data/result back from a launched activity, then we will use startActivityForResult
-> registerForActivityResult() is now used in place of the deprecated startActivityForResult


18. What is the ViewModel’s role in maintaining UI-related data?
-> ViewModel survives config changes and retain ui related data even activity destroy


19. How would you manage the back stack of Fragments in an Activity?
-> When a Fragment is added, removed, or changed, maintain its entries in the fragment back stack
-> we use addToBackStack(), popupBackStack(), methods to work with fragment backstack


20. Explain the FragmentTransaction methods and their use cases.
-> add(), remove(), Replace(), commit(), 


UI Design and Layouts
======================

21. What is ConstraintLayout, and why would you prefer it over LinearLayout or RelativeLayout?
-> ConstraintLayout: allows you to declare complex layouts without nesting them, improves performance and uses less memory | Auto-resize for large screens
-> LinearLayout and RelativeLayout 


22. How would you optimize UI performance in a complex layout?
-> reduce nested declarations of layouts 
-> Rich use of ConstraintLayout for complex ui and flexibility for layout


23. Describe the RecyclerView and how it differs from ListView.
-> RecyclerView is an advanced ListView in Android
-> RecyclerView uses an adapter for defining complex ui and defining multiple layouts for a single item
-> RecyclerView allows you to declare a custom layout which is easily inflated and set data to ui item
-? Custom Animation | Flexible Layout


24. What are ViewHolders in RecyclerView, and why are they essential?
-> They are used to hold references to views in a RecyclerView item
-> They improve performance by avoiding repeated view lookups 


25. What is DiffUtil, and when should you use it in RecyclerView?
-> DiffUtil is a data class which checks the difference between two data sets and updates only the item which changed
-> DiffUtil is a data class which is used in RecyclerView for updating only the data item if its equivalent data has been changed


26. What is a Custom View, and when should you create one?
-> A CustomView is a view that does not come with the Android package; we need to create it externally based on business requirements
-> A CustomView can be created by extending the View class and by overriding the onDraw method


27. Explain how Adapter classes work in Android.
-> An Adapter is an intermediary between data and the view layout 
-> An adapter binds data to the view


28. What is the role of the CoordinatorLayout?
-> CoordinatorLayout is a layout which manages the behaviour of its children
-> You can also customize the behaviour of child views of CoordinatorLayout
-> It is used for animating views and managing interaction between views for showing and hiding
-> It is also used for animation purposes 
-> When Complex UI elements want to coordinate with each other, then CoordinatorLayout is used


29. What are Drawables, and how would you work with them programmatically?
-> A Drawable is a resource like an image, vector, SVG icon, or shape
-> You can use a drawable file statically and programmatically by setting the icon or image of an ImageView, or setting the background


30. How do you support multiple screen sizes and densities in Android?
-> Use resource qualifiers (res/layout-mdpi, res/layout-hdpi, res/layout-xdpi)


Networking and APIs

# 3. What is the difference between HTTP and HTTPS?
 - HTTP:  Hypertext Transfer Protocol.
 - HTTPS: Hypertext Transfer Protocol Secure.
The main difference is security.
- HTTP sends data without TLS encryption.
- HTTPS uses TLS encryption to secure communication.
- HTTPS protects sensitive information such as passwords, tokens and personal details.
- HTTPS also helps verify the identity of the server.
For Android applications, we should prefer HTTPS for API communication.


31-A). How would you make a network request using Retrofit?  OR 
31-B). What happens when an Android application makes an API call?
Suppose we call a login API.
The following steps take place:
1. The user enters a username and password.
2. The Android application creates an API request.
3. Retrofit passes the request to OkHttp.
4. OkHttp establishes a connection with the server.
5. The request is sent over the network using HTTP/HTTPS.
6. The backend processes the request.
7. The server returns an HTTP response.
8. Retrofit converts the response into the required Kotlin data class.
9. Repository passes the result to ViewModel.
10. ViewModel updates the UI using StateFlow or LiveData.

login/Pass ---> Android Create API Request ----> Retrofit pass request to ---------> okhttp <--- establish connection -----> Send request to ----> Server by HTTP/HTTPS ---> Backend (process request) ---
                                                                                                                                                                                                         |
                                                                           VM update ui using stateFlow/LiveData <---- pass response to VM <---- Retrofit object conversion <--- return HTTP response <---


32. What is OkHttp and why is it often used with Retrofit?
-> It is an HTTP client that supports HTTP, HTTPS/2, and WebSocket
-> It is used to handle network requests
-> It works on a worker thread so the main thread remains responsive
-> We can use interceptors, authentication, logging as well


33. Explain how you would manage background tasks and network calls using Kotlin Coroutines.
-> Kotlin Coroutines provide different Dispatchers such as Main, IO, Default, Unconfined
-> Dispatcher.IO is used for network-related operations and any background task,


34. What are some strategies to handle slow network connections in Android apps?
-> Show Loader, Use Retrofit Timeout setting, retry fail request, display message related to.


35. How do you implement caching with Retrofit?
-> Caching support in OkHttp, which is used to store cached data in a file 
-> Take a file instance, and create a Cache object with a specified size
-> It uses a file to store cache data along with a custom size in MB


36. What is the purpose of the @Query annotation in Retrofit?
-> Passing Extra information in the URL to the server, such as getting data from an ID
-> The @Query annotation is used on a function parameter that aligns with the end of the URL
-> The @Query annotation is used in the GET Method 


37. What are the main differences between Volley and Retrofit?
-> Retrofit: Square | return Json object or array | more easier to work with data
-> Volley: Google | return json string | complex to work on object


40. What is the purpose of RESTful APIs, and how do you consume them in Android?
-> RESTful API design to use HTTP methods for CRUD operations 
-> Consume them by making network requests
 

Jetpack Compose (if experienced with Jetpack Compose)
========================================================

41. What is Jetpack Compose, and how does it differ from traditional View-based development?
-> It is a modern and declarative ui toolkit that simplifies ui development by using kotlin code instead of traditional XML
-> It allows UI to be built in composable functions


42. How would you create a simple UI using Jetpack Compose?
-> By defining a composable function and using composable UI functions like Text(), Button()


43. Explain the concept of @Composable in Jetpack Compose.
-> Composable is an annotation in Jetpack Compose which makes a normal function a composable function
-> Such functions are used to define composable UI


44. How do you manage state in Jetpack Compose?
-> By using the remember function to store a value across recompositions
-> By using ViewModel
-> By using LiveData
-> By using StateFlow


45. What are remember and mutableStateOf, and when would you use them?
-> remember: a function that stores and retains Compose state even after recomposition
-> mutableStateOf: creates a state variable that changes state to recompose ui


46. What are some advantages of using Jetpack Compose?
-> Declarative UI, Dynamic UI, Less complexity, ...


47. How would you handle lists in Jetpack Compose?
-> LazyRow, LazyColumn


48. What are Modifiers in Jetpack Compose, and how are they used?
-> A Modifier allows you to modify the UI element, set size, padding, shape, click event, etc


49. How do you handle navigation in Jetpack Compose?
-> By NavHost and NavController, which define composables for navigating UI


50. How do you use animations in Jetpack Compose?
-> It provides various types of animation to state, like animateDpAsState(), animateVisibility()


Database and Storage
=====================

51. Explain Room and its benefits over SQLite.
-> It is part of the Android Jetpack library used to store data locally
-> Room is an abstract layer over SQLite; it is lightweight and built on top of SQLite
-> Room uses annotations to define Entities and a Database singleton object


52. How would you define a one-to-many relationship in Room?


53. What are Data Access Objects (DAOs) in Room, and why are they important?


54. What are SharedPreferences, and when would you use them?
-> Use to store user preferences; it stores data in key-value pairs
-> It uses an XML file to store data, and the XML tags are the same as strings


55. How would you encrypt data stored in SharedPreferences?
-> Use EncryptedSharedPreferences
-> It encrypts the key and value using the Android Keystore system


56. What is the use of Content Providers?


58. Explain how to use LiveData with a Room database.


Third-Party Libraries and Dependency Management
==================================================

61. What is Gradle, and how is it used in Android development?


62. How would you add a third-party library to your Android project?


63. What is Dagger Hilt, and how does it simplify dependency injection in Android?


64. Explain the role of Glide or Picasso in image loading.


65. How would you implement logging in your Android app?


66. What is the benefit of using Gson or Moshi for JSON parsing?
-> These provide simple ways to parse data from JSON to kotlin object and vice versa


67. How would you use Retrofit and Moshi together in an Android app?
-> Define an instance, pass it as a converter to addConverterFactory()


68. What is Lottie, and when would you use it in Android development?




Performance and Optimization
============================

81. How would you improve the performance of an Android app?
-> Optimized UI layout, avoid memory leaks, minimum-size images, lightweight background tasks, only required resources, ProGuard


82. What are memory leaks, and how would you prevent them?


83. How do you manage background tasks efficiently in Android?
-> WorkManager for deferrable tasks
-> Coroutine for lightweight concurrency
-> JobScheduler PeriodicTask

84. What is APK size optimization, and how would you achieve it?


85. What are some techniques to improve app startup time?
-> Delay heavy initialization
-> lazy loading for data
-> avoid complex ui on screen 


88. How do you handle offline scenarios in an Android app?
-> Room, shared preferences, WorkManager, sync data


89. What is the role of vector graphics, and why should you use them in Android apps?


91. What is Android Jetpack, and why is it recommended?

92. Explain the differences between implicit and explicit Intents.

93. How would you handle localization in your Android app?

95. What is a BroadcastReceiver, and when would you use it?

96. How do you handle push notifications in Android using Firebase Cloud Messaging (FCM)?
-> Set up Firebase, USe FCMService, use a token to send a message to the device
