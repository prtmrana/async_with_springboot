Question:
You have a REST API that registers a user. After registration, you send a confirmation email. But the API response is slow. What will you do?

Expected Answer:
Use @Async for email sending so the main thread returns response immediately.

--------------------------------------------------------------------------
Question:
You need to log user activity in DB for auditing, but logging slows down API.

Answer:
Use @Async for audit logging.

------------------------------------------------

How will you return data from an async method?

Use:
void
Future
CompletableFuture

---------------------------------------

What happens if an exception occurs inside @Async method?

Answer:

It won’t propagate to main thread
Use:
AsyncUncaughtExceptionHandler
Try-catch inside async method

-----------------------------------------

Your app crashes due to too many async calls. Why?

Answer:

Default thread pool is limited
Threads exhausted

Solution:

Configure custom ThreadPoolTaskExecutor

------------------------------------------


Question:
You added @Async but it is not working. Why?

Common Reasons:

Missing @EnableAsync
Method called internally (same class)
Method not public
Spring proxy not used

--------------------------------------------

Question:
Why does @Async fail when calling method inside same class?

Answer:

Spring uses proxy
Internal calls bypass proxy

Solution:

Call from another bean

----------------------------------------------

Question:
What happens if @Transactional and @Async are used together?

Answer:

Async runs in different thread
Transaction context is NOT shared

Risk:

Data inconsistency

-----------------------------------------------


Question:
You save data and then call async method to process it. But async method doesn't see saved data. Why?

Answer:

Transaction not committed yet
Async runs before commit

Solution:

Use @TransactionalEventListener
Or ensure commit before async call

---------------------------------------------------

Question:
When to use @Async vs Kafka / RabbitMQ?

| @Async            | Kafka/RabbitMQ      |
| ----------------- | ------------------- |
| Simple            | Complex systems     |
| Same application  | Distributed systems |
| No persistence    | Reliable messaging  |
| No retry built-in | Retry supported     |


-------------------------------------------------------

Question:
How will you prevent too many async calls?

Answer:

Thread pool configuration
Queue capacity
Rejection policy

--------------------------------------------------

Question:
How will you monitor async tasks?

Answer:

Logging
Custom thread names
Spring Actuator
Metrics tools

-----------------------------------------------

Question:
User places order. What tasks can be async?

Answer:

Email confirmation
SMS notification
Inventory update (optional)
Analytics logging

What NOT async:

Payment processing
Order creation

---------------------------------------------------

Question:
Can you use @Async between microservices?

Answer:
❌ No
✔ Only inside same application

Use:

REST / Kafka / RabbitMQ

-------------------------------------------------
Question:
How to configure custom thread pool?

Expected Answer:

ThreadPoolTaskExecutor
Core pool size
Max pool size
Queue capacity
