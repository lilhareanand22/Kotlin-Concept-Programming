# Kotlin Delegation --- Notes and Interview Questions

## 1. What is delegation?

**Delegation** means handing responsibility for a task to another object
instead of implementing that task yourself.

In Kotlin, the `by` keyword is used for two important forms of
delegation:

1.  **Interface delegation** --- forwards interface method
    implementations to another object.
2.  **Property delegation** --- forwards property access to a delegate
    object.

The same `by` keyword is used, but these features solve different
problems.

------------------------------------------------------------------------

## 2. Interface delegation

Suppose a class needs to implement a `Payment` interface. Rather than
writing every method again, it can delegate the implementation to
another object.

``` kotlin
interface Payment {
    fun makePayment(amount: Double)
}

class UpiPayment : Payment {
    override fun makePayment(amount: Double) {
        println("Making UPI payment: $amount")
    }
}

class PaymentManager(
    private val payment: Payment
) : Payment by payment

fun main() {
    val manager = PaymentManager(UpiPayment())
    manager.makePayment(500.0)
}
```

Output:

``` text
Making UPI payment: 500.0
```

### How it works

-   `PaymentManager` declares that it implements `Payment`.
-   `by payment` tells Kotlin to forward the interface implementation to
    the supplied `payment` object.
-   Kotlin generates the forwarding methods, so `PaymentManager` does
    not need to implement `makePayment()` itself.

Syntax:

``` kotlin
class MyClass(dependency: SomeInterface) : SomeInterface by dependency
```

You can still override a delegated method when you need custom behavior:

``` kotlin
class LoggingPayment(
    private val payment: Payment
) : Payment by payment {

    override fun makePayment(amount: Double) {
        println("Starting payment")
        payment.makePayment(amount)
        println("Payment request completed")
    }
}
```

------------------------------------------------------------------------

## 3. Property delegation

A delegated property hands the work of reading and/or writing a property
to another object.

``` kotlin
val propertyName: PropertyType by delegate
```

For a read-only property (`val`), the delegate provides `getValue()`.

For a mutable property (`var`), the delegate provides both `getValue()`
and `setValue()`.

### 3.1 `lazy`

`lazy` postpones initialization until the property is accessed for the
first time. The calculated value is then cached.

``` kotlin
class UserRepository {
    val userData: String by lazy {
        println("Loading user data")
        "User data loaded"
    }
}

fun main() {
    val repository = UserRepository()

    println("Repository created")
    println(repository.userData)
    println(repository.userData)
}
```

Output:

``` text
Repository created
Loading user data
User data loaded
User data loaded
```

Key points:

-   `lazy` is used with `val`.
-   Its initializer runs on the first access.
-   The result is cached for later accesses.
-   The default mode is `LazyThreadSafetyMode.SYNCHRONIZED`.

Thread-safety modes:

  -----------------------------------------------------------------------
  Mode                                Meaning
  ----------------------------------- -----------------------------------
  `SYNCHRONIZED`                      Initialization is synchronized;
                                      this is the default.

  `PUBLICATION`                       Multiple threads may run the
                                      initializer, but one result is
                                      retained.

  `NONE`                              No thread-safety guarantees; use
                                      only when access is appropriately
                                      confined.
  -----------------------------------------------------------------------

Example:

``` kotlin
val data by lazy(LazyThreadSafetyMode.NONE) {
    loadData()
}
```

### 3.2 `Delegates.observable`

`observable` invokes a callback **after** a new value has been assigned.

``` kotlin
import kotlin.properties.Delegates

class User {
    var name: String by Delegates.observable("Guest") {
            property, oldValue, newValue ->
        println("${property.name}: $oldValue -> $newValue")
    }
}

fun main() {
    val user = User()
    user.name = "Anand"
    user.name = "Rahul"
}
```

Output:

``` text
name: Guest -> Anand
name: Anand -> Rahul
```

Key points:

-   It works with `var`.
-   The callback receives the property metadata, old value, and new
    value.
-   The new value has already been assigned when the callback runs.
-   It observes changes; it does not reject them.

### 3.3 `Delegates.vetoable`

`vetoable` invokes a callback **before** a new value is assigned. The
callback returns `true` to accept the change or `false` to reject it.

``` kotlin
import kotlin.properties.Delegates

class Employee {
    var age: Int by Delegates.vetoable(25) {
            property, oldValue, newValue ->
        println("${property.name}: $oldValue -> $newValue")
        newValue >= 18
    }
}

fun main() {
    val employee = Employee()

    employee.age = 30
    println(employee.age) // 30

    employee.age = 15
    println(employee.age) // 30; change was rejected
}
```

Key points:

-   It works with `var`.
-   The callback runs before the assignment.
-   Return `true` to accept the new value.
-   Return `false` to keep the old value.

### 3.4 `Delegates.notNull`

`notNull()` is useful when a non-null property must be assigned after
object construction.

``` kotlin
import kotlin.properties.Delegates

class User {
    var name: String by Delegates.notNull()
}

fun main() {
    val user = User()
    user.name = "Anand"
    println(user.name)
}
```

Reading `name` before assigning it throws an `IllegalStateException`.

Key points:

-   It is used with `var`.
-   It supports non-null types, including primitive types such as `Int`.
-   It does not provide a default value.
-   It is not a replacement for `lateinit` in every situation.

Comparison:

  -----------------------------------------------------------------------
  `lateinit var`                      `Delegates.notNull()`
  ----------------------------------- -----------------------------------
  Supports non-null reference types   Supports non-null types, including
                                      primitive types

  Cannot be used with primitive       Can be used with `Int`, `Boolean`,
  properties such as `Int`            etc.

  Uses Kotlin's `lateinit` feature    Uses a standard-library property
                                      delegate

  Can be checked with                 No equivalent `isInitialized`
  `::property.isInitialized` in       property check
  supported contexts                  
  -----------------------------------------------------------------------

### 3.5 Map delegation

A property can read and write its value through a map entry whose key
matches the property name.

``` kotlin
class User(private val data: Map<String, Any>) {
    val name: String by data
    val age: Int by data
    val city: String by data
}

fun main() {
    val user = User(
        mapOf(
            "name" to "Anand",
            "age" to 30,
            "city" to "Pune"
        )
    )

    println(user.name)
    println(user.age)
    println(user.city)
}
```

For mutable delegated properties, use a `MutableMap`:

``` kotlin
class MutableUser(private val data: MutableMap<String, Any>) {
    var name: String by data
}
```

Changing `name` updates the corresponding map entry. A missing key or
incompatible value type can cause an exception when the property is
accessed.

------------------------------------------------------------------------

## 4. Custom property delegation

Kotlin property delegates commonly implement operator functions named
`getValue()` and `setValue()`.

``` kotlin
import kotlin.reflect.KProperty

class NameDelegate {
    private var value: String = "Guest"

    operator fun getValue(
        thisRef: Any?,
        property: KProperty<*>
    ): String {
        println("Getting ${property.name}")
        return value
    }

    operator fun setValue(
        thisRef: Any?,
        property: KProperty<*>,
        newValue: String
    ) {
        println("Setting ${property.name}")
        value = newValue
    }
}

class User {
    var name: String by NameDelegate()
}

fun main() {
    val user = User()

    println(user.name)
    user.name = "Anand"
    println(user.name)
}
```

### What do the parameters mean?

  -----------------------------------------------------------------------
  Parameter                           Meaning
  ----------------------------------- -----------------------------------
  `thisRef`                           The object that owns the delegated
                                      property; it can be nullable
                                      depending on the delegate's
                                      intended use.

  `property`                          Metadata about the delegated
                                      property, including its name.

  `newValue`                          The value being assigned; used by
                                      `setValue()`.
  -----------------------------------------------------------------------

A read-only custom delegate needs `getValue()`. A mutable custom
delegate needs both `getValue()` and `setValue()`.

Kotlin also supports `provideDelegate()`, which can customize or
validate the delegate when the property is first established.

------------------------------------------------------------------------

## 5. Interface delegation vs. property delegation

  -----------------------------------------------------------------------
  Interface delegation                Property delegation
  ----------------------------------- -----------------------------------
  Delegates interface implementation  Delegates property access

  Forwards interface method calls     Uses `getValue()` and optionally
                                      `setValue()`

  Reduces repetitive interface        Reuses property initialization,
  implementation                      storage, or validation logic

  Example: `Payment by payment`       Example: `val data by lazy { ... }`
  -----------------------------------------------------------------------

Both use `by`, but they are distinct language features.

------------------------------------------------------------------------

## 6. Common Android examples

### Lazy initialization

``` kotlin
class RepositoryProvider {
    val repository by lazy {
        UserRepository()
    }
}
```

Use this when an object is expensive to create and does not need to be
initialized immediately.

### ViewModel property delegate

``` kotlin
class HomeActivity : AppCompatActivity() {
    private val viewModel: HomeViewModel by viewModels()
}
```

`by viewModels()` is an AndroidX property delegate. It obtains the
ViewModel using the Activity's lifecycle and ViewModel store. It is not
Kotlin's `lazy()` delegate, even though both use property delegation
syntax.

### Activity-scoped ViewModel in a Fragment

``` kotlin
class HomeFragment : Fragment() {
    private val viewModel: HomeViewModel by activityViewModels()
}
```

This obtains a ViewModel scoped to the hosting Activity, allowing
participating fragments to share it.

------------------------------------------------------------------------

# 7. Ten Kotlin Delegation Interview Questions and Answers

## Q1. What is delegation in Kotlin?

**Answer:** Delegation is a design pattern in which an object hands
responsibility for a task to another object. Kotlin supports interface
delegation and property delegation through the `by` keyword.

**Keywords:** Responsibility, reuse, `by`, forwarding, composition.

## Q2. What is the difference between interface delegation and property delegation?

**Answer:** Interface delegation forwards interface method
implementations to another object. Property delegation forwards property
reads and writes to a delegate through functions such as `getValue()`
and `setValue()`.

**Keywords:** Interface, property, method forwarding, getter, setter.

## Q3. What is the `lazy` delegate? How does it work?

**Answer:** `lazy` postpones property initialization until the first
access. It executes the initializer once per lazy instance, stores the
result, and returns that cached result on subsequent accesses.

**Keywords:** Deferred initialization, first access, caching, `val`,
thread safety.

## Q4. What are the thread-safety modes of `lazy`?

**Answer:**

-   `SYNCHRONIZED`: Synchronizes initialization; this is the default.
-   `PUBLICATION`: Allows multiple initializer executions under
    concurrent access, but retains one result.
-   `NONE`: Provides no thread-safety guarantee.

**Keywords:** Synchronization, concurrency, publication, performance,
safety.

## Q5. What is the difference between `observable` and `vetoable`?

**Answer:** `observable` runs its callback after the property value
changes. `vetoable` runs its callback before the assignment and accepts
the change only if the callback returns `true`.

**Keywords:** Callback, before, after, validation, reject.

## Q6. Can we use `lazy` with `var`?

**Answer:** The standard `lazy()` delegate is designed for read-only
`val` properties. It does not provide a setter for `var`. For mutable
properties, use another delegate or implement a custom delegate with
`getValue()` and `setValue()`.

**Keywords:** `val`, read-only, initialization, setter, custom delegate.

## Q7. What is the difference between `lateinit` and `Delegates.notNull()`?

**Answer:** Both support delayed assignment of a non-null property.
`lateinit` is restricted to non-null reference types and has an
`isInitialized` check in supported contexts. `Delegates.notNull()` can
also be used with primitive types, but does not expose the same
initialization check.

**Keywords:** Initialization, non-null, reference, primitive,
`IllegalStateException`.

## Q8. What are `getValue()` and `setValue()` in custom property delegation?

**Answer:** `getValue()` handles reading a delegated property.
`setValue()` handles assigning a delegated property. A `val` requires a
getter delegate; a `var` requires both getter and setter support.

**Keywords:** Operator, getter, setter, `KProperty`, custom delegate.

## Q9. What is map delegation in Kotlin?

**Answer:** Map delegation allows properties to retrieve or update
values using their property names as map keys. It is useful for dynamic
or map-backed data.

**Keywords:** Map, key, value, dynamic data, `MutableMap`.

## Q10. How is delegation useful in Android development?

**Answer:** Delegation reduces boilerplate and separates
responsibilities. Examples include `by viewModels()` for lifecycle-aware
ViewModel access, `by activityViewModels()` for Activity-scoped
ViewModels, and `by lazy` for deferred initialization.

**Keywords:** ViewModel, lifecycle, lazy initialization, reusability,
separation of concerns.

------------------------------------------------------------------------

## 8. Quick revision sheet

  Concept                Remember this
  ---------------------- ------------------------------------
  Interface delegation   Forward interface implementation
  Property delegation    Delegate property access
  `lazy`                 Initialize on first access
  `observable`           Notify after assignment
  `vetoable`             Accept or reject before assignment
  `notNull`              Delayed non-null assignment
  Map delegation         Property name maps to map key
  `getValue()`           Read a delegated property
  `setValue()`           Write a delegated property
  `provideDelegate()`    Customize delegate binding

## 9. Recommended practice

1.  Create a custom `LoggerDelegate` that logs every property read and
    write.
2.  Create a `PositiveNumberDelegate` that rejects negative values.
3.  Create a `lazy` repository and verify that initialization happens
    only once.
4.  Implement interface delegation with `Payment` and two payment
    methods.
5.  Explain `by viewModels()` in an Android interview.

**Official Kotlin documentation:**
https://kotlinlang.org/docs/delegated-properties.html

**Practice tip:** Try answering all ten interview questions aloud
without reading the answers. Then compare your explanation with the
model answers and improve the parts you missed.
