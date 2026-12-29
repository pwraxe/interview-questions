#### 31. What is Retrofit?
Retrofit is a type-safe HTTP client library for Android and Java developed by Square.

It makes API integration easier by:
- Defining APIs using Kotlin interfaces.
- Making HTTP requests.
- Converting JSON responses into Kotlin data classes.
- Supporting synchronous and asynchronous API calls.
- Integrating with Coroutines.

```
interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}

val retrofit = Retrofit.Builder()
    .baseUrl("https://api.example.com/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()

val apiService = retrofit.create(ApiService::class.java)

val users = apiService.getUsers()
```

---

#### 32. What is OkHttp?
OkHttp is an HTTP client library that handles actual network communication.
In simple terms: Retrofit defines what API we want to call, while OkHttp handles how the actual network request is executed.

It is responsible for:
- Establishing network connections.
- Sending HTTP requests.
- Receiving server responses.
- Connection pooling.
- Caching.
- Interceptors.
- Timeouts.
- HTTPS communication.

| Retrofit | OkHttp |
| --- | --- |
| High-level HTTP | Low-level HTTP clien |
| Defines APIs using interfaces | Executes HTTP requests |
| Converts JSON into Kotlin objects | Handles network communication |
| Supports converters | Supports interceptors |
| Internally uses OkHttp by default | Can be used independently |

---


#### 33. What is the difference between HTTP and HTTPS?
 - HTTP:  Hypertext Transfer Protocol.
 - HTTPS: Hypertext Transfer Protocol Secure.
    - The main difference is security.
- HTTP sends data without TLS encryption.
- HTTPS uses TLS encryption to secure communication.
- HTTPS protects sensitive information such as passwords, tokens and personal details.
- HTTPS also helps verify the identity of the server.
For Android applications, we should prefer HTTPS for API communication.

--- 

#### 34. How would you make a network request using Retrofit?  OR What happens when an Android application makes an API call?
- Suppose we call a login API. The following steps take place:
  - The user enters a username and password.
  - The Android application creates an API request.
  - Retrofit passes the request to OkHttp.
  - OkHttp establishes a connection with the server.
  - The request is sent over the network using HTTP/HTTPS.
  - The backend processes the request.
  - The server returns an HTTP response.
  - Retrofit converts the response into the required Kotlin data class.
  - The repository passes the result to the ViewModel.
  - ViewModel updates the UI using StateFlow or LiveData.

---


#### 35). What is an idempotent API?
An API is called idempotent if making the same request multiple times produces the same intended server-side effect as making it once.

Examples:
- GET: Idempotent.
- PUT: Idempotent.
- DELETE: Idempotent in terms of intended final state.
- POST: Generally not idempotent.

Example:
<br>If we call a DELETE API five times, the resource should still be deleted, not deleted five separate times.
This concept is especially important when implementing API retries.

---

#### 36. What is an Interceptor in OkHttp?
 An interceptor allows us to monitor, modify or inspect HTTP requests and responses.
For example, suppose every API requires an authorization token.
Instead of adding the token manually to every API request, we can use an interceptor.
Registering the interceptor:
```
val okHttpClient = OkHttpClient.Builder()
    .addInterceptor(AuthInterceptor(tokenProvider))
    .build()
```
Now every request made through this client automatically includes the authorization header.

---

#### 37. What are the different types of OkHttp interceptors?
##### 1. Application Interceptor
 - Added using addInterceptor().
 - Operates at the application level.
 - Can observe the logical request and response.
 - Suitable for adding authentication headers, logging and common request modifications.

##### 2. Network Interceptor
- Added using addNetworkInterceptor().
- Operates closer to the actual network communication.
- Can inspect network-level requests and responses.
- Useful for network-specific operations.

```
val client = OkHttpClient.Builder()
    .addInterceptor(AuthInterceptor(tokenProvider))
    .addNetworkInterceptor(
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    )
    .build()
```
Interview tip: Remember that application interceptors run once per logical call, while network interceptors can run for individual network exchanges, such as redirects.

----

##### 38. What is an Authenticator in OkHttp?
An Authenticator is used to handle authentication challenges, commonly HTTP 401 responses.

For example:
1. Android sends an API request with an access token.
2. Server responds with 401 because the token has expired.
3. OkHttp Authenticator attempts to obtain a new access token.
4. It retries the original request with the new token.

| Interceptor | Authenticator | 
| --- | --- | 
| Modifies requests and responses  | Handles authentication challenges |
| Can add authorization tokens | Can refresh expired tokens | 
| Runs as part of request processing | Invoked for supported authentication challenges | 
| Commonly handles headers and logging | Commonly handles 401 authentication | 

---

#### 39. What is OkHttp and why is it often used with Retrofit?
- It is an HTTP client that supports HTTP, HTTPS/2, and WebSocket
- It is used to handle network requests
- It works on a worker thread so the main thread remains responsive
- We can use interceptors, authentication, logging as well

---

#### 40. Explain how you would manage background tasks and network calls using Kotlin Coroutines.
- Kotlin Coroutines provide different Dispatchers such as Main, IO, Default, Unconfined
- Dispatcher.IO is used for network-related operations and any background task,

---

#### 41. What are some strategies to handle slow network connections in Android apps?
- Show Loader, Use Retrofit Timeout setting, retry fail request, display message related to.

---

#### 42. How do you implement caching with Retrofit?
- Caching support in OkHttp, which is used to store cached data in a file 
- Take a file instance, and create a Cache object with a specified size
- It uses a file to store cache data along with a custom size in MB

---

#### 43. What is the purpose of the @Query annotation in Retrofit?
- Passing Extra information in the URL to the server, such as getting data from an ID
- The @Query annotation is used on a function parameter that aligns with the end of the URL
- The @Query annotation is used in the GET Method 

---

#### 44. What are the main differences between Volley and Retrofit?
| Retrofit | Volley |
| --- | --- |
| Square | Google|
| return Json object or array | return json string |
| more easier to work with data | complex to work on object | 

---

#### 45. What is the purpose of RESTful APIs, and how do you consume them in Android?
-> RESTful API design to use HTTP methods for CRUD operations 
-> Consume them by making network requests
 
