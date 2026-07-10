# E-Commerce Design Patterns & SOLID Demo

A Spring Boot project demonstrating all **23 Gang of Four design patterns** and all **5 SOLID principles**, built around a small e-commerce domain (`Product`, `Order`) backed by real MySQL + JPA.

Every pattern lives in its own package, with a REST endpoint that lets you trigger it and see the result live. No pattern is theoretical — every one of them is wired into a working HTTP call.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 4.1 |
| ORM | Spring Data JPA + Hibernate |
| Database | MySQL 8 |
| Build tool | Maven (`mvnw.cmd`) |
| API testing | Thunder Client (VS Code) |

---

## Project Structure

```
com.example.ecommerce/
├── model/                          Product, Order (JPA entities)
├── repository/                     ProductRepository, OrderRepository
├── patterns/
│   ├── creational/                 5 patterns
│   ├── structural/                 7 patterns
│   └── behavioral/                 11 patterns
├── solid/                          5 principles (srp, ocp, lsp, isp, dip)
└── controller/
    ├── CreationalController.java   /api/creational/*
    ├── StructuralController.java   /api/structural/*
    ├── BehavioralController.java   /api/behavioral/*
    └── SolidController.java        /api/solid/*
```

### Package Map

```mermaid
graph TD
    A[com.example.ecommerce] --> M[model: Product, Order]
    A --> R[repository: JPA]
    A --> P[patterns]
    A --> S[solid]
    A --> C[controller]

    P --> P1[creational: 5 patterns]
    P --> P2[structural: 7 patterns]
    P --> P3[behavioral: 11 patterns]

    S --> S1[SRP]
    S --> S2[OCP]
    S --> S3[LSP]
    S --> S4[ISP]
    S --> S5[DIP]

    C --> C1[CreationalController]
    C --> C2[StructuralController]
    C --> C3[BehavioralController]
    C --> C4[SolidController]

    C1 -.uses.-> P1
    C2 -.uses.-> P2
    C3 -.uses.-> P3
    C4 -.uses.-> S
```

### Request Flow (Sequence Diagram)

This is the mental model for **every** endpoint in this project — a controller never contains business logic itself, it delegates to a pattern/SOLID class and returns the result.

```mermaid
sequenceDiagram
    participant Client as Client (Thunder Client / console.html)
    participant Ctrl as Controller
    participant Pattern as Pattern / SOLID class
    participant DB as MySQL (if applicable)

    Client->>Ctrl: GET /api/.../endpoint?params
    Ctrl->>Pattern: delegate to pattern logic
    opt Pattern needs persistence
        Pattern->>DB: query / save via Repository
        DB-->>Pattern: result
    end
    Pattern-->>Ctrl: return computed result
    Ctrl-->>Client: 200 OK + response body
```

---

## Creational Patterns (5)

| Pattern | Real-world use case | Location | Endpoint |
|---|---|---|---|
| Singleton | Shared inventory counter across the whole app | `patterns/creational/singleton/InventoryCounter.java` | `GET /api/creational/singleton` |
| Factory Method | Choosing a payment method (Credit Card / Crypto) by name | `patterns/creational/factorymethod/` | `GET /api/creational/factory-method?type=CRYPTO&amount=100` |
| Abstract Factory | Producing a matching shipping method + packaging family (Local / International) | `patterns/creational/abstractfactory/` | `GET /api/creational/abstract-factory?region=LOCAL` |
| Builder | Fluent, step-by-step order construction (customer, products, gift wrap, coupon) | `patterns/creational/builder/` | `GET /api/creational/builder` |
| Prototype | Cloning a product to create a discounted variant without rebuilding it | `patterns/creational/prototype/ProductPrototype.java` | `GET /api/creational/prototype` |

### Factory Method vs. Abstract Factory

```mermaid
classDiagram
    class PaymentMethod {
        <<interface>>
        +process(double) String
    }
    class CreditCardPayment
    class CryptoPayment
    class PaymentFactory {
        +create(String type) PaymentMethod
    }
    PaymentMethod <|.. CreditCardPayment
    PaymentMethod <|.. CryptoPayment
    PaymentFactory ..> PaymentMethod : creates

    class ShippingProviderFactory {
        <<interface>>
        +createShippingMethod() ShippingMethod
        +createPackaging() Packaging
    }
    class LocalShippingFactory
    class InternationalShippingFactory
    ShippingProviderFactory <|.. LocalShippingFactory
    ShippingProviderFactory <|.. InternationalShippingFactory
```

---

## Structural Patterns (7)

| Pattern | Real-world use case | Location | Endpoint |
|---|---|---|---|
| Adapter | Wrapping an incompatible legacy payment gateway to match our modern interface | `patterns/structural/adapter/` | `GET /api/structural/adapter` |
| Bridge | Notification TYPE (Order/Promo) and delivery CHANNEL (Email/SMS) varying independently | `patterns/structural/bridge/` | `GET /api/structural/bridge` |
| Composite | Product bundles that can contain other bundles, priced recursively | `patterns/structural/composite/` | `GET /api/structural/composite` |
| Decorator | Stacking optional order features (gift wrap, express shipping) without subclassing | `patterns/structural/decorator/` | `GET /api/structural/decorator` |
| Facade | One `checkout()` call hiding inventory + payment + shipping coordination | `patterns/structural/facade/CheckoutFacade.java` | `GET /api/structural/facade?product=Laptop&amount=1000` |
| Flyweight | Caching shared category icon metadata instead of recreating it per product | `patterns/structural/flyweight/` | `GET /api/structural/flyweight` |
| Proxy | A caching layer in front of the real product database lookup | `patterns/structural/proxy/` | `GET /api/structural/proxy?id=1` |

### Decorator (Order feature stacking)

```mermaid
classDiagram
    class Order {
        <<interface>>
        +getCost() double
        +getDescription() String
    }
    class BasicOrder
    class OrderDecorator {
        <<abstract>>
        #wrappedOrder Order
    }
    class GiftWrapDecorator
    class ExpressShippingDecorator

    Order <|.. BasicOrder
    Order <|.. OrderDecorator
    OrderDecorator <|-- GiftWrapDecorator
    OrderDecorator <|-- ExpressShippingDecorator
    OrderDecorator o-- Order : wraps
```

### Proxy (Caching layer)

```mermaid
classDiagram
    class ProductLookup {
        <<interface>>
        +findProductById(Long) String
    }
    class RealProductLookup
    class CachingProductLookupProxy {
        -cache Map~Long, String~
    }
    ProductLookup <|.. RealProductLookup
    ProductLookup <|.. CachingProductLookupProxy
    CachingProductLookupProxy o-- RealProductLookup : delegates on cache miss
```

---

## Behavioral Patterns (11)

| Pattern | Real-world use case | Location | Endpoint |
|---|---|---|---|
| Chain of Responsibility | Discount approval escalating Manager → Director → CEO based on amount | `patterns/behavioral/chainofresponsibility/` | `GET /api/behavioral/chain?amount=300` |
| Command | Order actions (place/cancel) as undoable objects with history | `patterns/behavioral/command/` | `GET /api/behavioral/command` |
| Interpreter | Evaluating coupon rules ("10% off", "$20 off") as a tiny expression language | `patterns/behavioral/interpreter/` | `GET /api/behavioral/interpreter?total=200&percentOff=10` |
| Iterator | Looping through order history without exposing internal storage | `patterns/behavioral/iterator/OrderHistory.java` | `GET /api/behavioral/iterator` |
| Mediator | Cart, Payment, and Shipping components coordinating through one central mediator | `patterns/behavioral/mediator/` | `GET /api/behavioral/mediator` |
| Memento | Snapshotting and restoring an order's state (undo a status change) | `patterns/behavioral/memento/` | `GET /api/behavioral/memento` |
| Observer | Notifying Email + SMS observers when an order's status changes | `patterns/behavioral/observer/` | `GET /api/behavioral/observer` |
| State | Order lifecycle (Created → Paid → Shipped) with behavior owned by each state | `patterns/behavioral/state/` | `GET /api/behavioral/state` |
| Strategy | Swapping pricing algorithms (Regular vs Bulk Discount) at runtime | `patterns/behavioral/strategy/` | `GET /api/behavioral/strategy?basePrice=10&quantity=12` |
| Template Method | Fixed order-processing sequence (validate → pay → ship → notify) with varying steps per order type | `patterns/behavioral/templatemethod/` | `GET /api/behavioral/template?type=EXPRESS` |
| Visitor | Adding tax calculation across products without modifying the product class | `patterns/behavioral/visitor/` | `GET /api/behavioral/visitor` |

### Observer (Order status notifications)

```mermaid
classDiagram
    class OrderSubject {
        -observers List~OrderObserver~
        +subscribe(OrderObserver)
        +changeStatus(String, String)
    }
    class OrderObserver {
        <<interface>>
        +update(String, String)
    }
    class EmailObserver
    class SmsObserver

    OrderSubject o-- OrderObserver : notifies all
    OrderObserver <|.. EmailObserver
    OrderObserver <|.. SmsObserver
```

### State (Order lifecycle)

```mermaid
stateDiagram-v2
    [*] --> CREATED
    CREATED --> PAID : advance()
    PAID --> SHIPPED : advance()
    SHIPPED --> SHIPPED : advance() (final state)
```

### Chain of Responsibility (Discount approval)

```mermaid
graph LR
    A[Request: $300] --> B[ManagerApprovalHandler<br/>limit $100]
    B -->|too big, forward| C[DirectorApprovalHandler<br/>limit $500]
    C -->|within limit| D[Approved by Director]
```

---

## SOLID Principles (5)

| Principle | What it demonstrates | Location | Endpoint |
|---|---|---|---|
| **S** — Single Responsibility | Calculation, printing, and saving split into 3 separate classes, each with one reason to change | `solid/srp/` | `GET /api/solid/srp?subtotal=100` |
| **O** — Open/Closed | New `DiscountRule` types (Seasonal, Loyalty) added without modifying `DiscountCalculator` | `solid/ocp/` | `GET /api/solid/ocp?total=100&type=LOYALTY` |
| **L** — Liskov Substitution | `DigitalProduct` correctly does NOT implement `RefundableItem`, since forcing it would break the refund contract | `solid/lsp/` | `GET /api/solid/lsp` |
| **I** — Interface Segregation | `Orderable` and `Trackable` split so digital items aren't forced to implement tracking | `solid/isp/` | `GET /api/solid/isp` |
| **D** — Dependency Inversion | `OrderNotifier` depends on the `NotificationSender` interface, not a concrete email class | `solid/dip/` | `GET /api/solid/dip?orderId=ORD-99` |

### SOLID Overview

```mermaid
graph LR
    S[SRP] --> Ex1[Calculator / Printer / Saver — 3 separate classes]
    O[OCP] --> Ex2[DiscountRule interface + Loyalty/Seasonal/No discount]
    L[LSP] --> Ex3[DigitalProduct correctly does NOT implement RefundableItem]
    I[ISP] --> Ex4[Orderable + Trackable split — DigitalItem skips Trackable]
    D[DIP] --> Ex5[OrderNotifier depends on NotificationSender interface]
```

### Dependency Inversion (Class Diagram)

```mermaid
classDiagram
    class NotificationSender {
        <<interface>>
        +send(String) String
    }
    class EmailNotificationSender
    class OrderNotifier {
        -sender NotificationSender
        +notifyOrderPlaced(String) String
    }

    NotificationSender <|.. EmailNotificationSender
    OrderNotifier o-- NotificationSender : depends on abstraction
```

---

## Setup

**1. Create the database** (Spring Boot creates tables, but not the database itself):
```sql
CREATE DATABASE ecommerce_patterns_db;
```

**2. Configure `application.properties`:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_patterns_db
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**3. Run:**
```powershell
.\mvnw.cmd clean spring-boot:run
```

**4. (Optional) Seed a product for the Proxy demo:**
```sql
USE ecommerce_patterns_db;
INSERT INTO products (name, price, category) VALUES ('Laptop', 1000, 'Electronics');
```

---

## Testing

Use the included `patterns-console.html` dashboard (open it directly in your browser) to trigger every endpoint with one click and see live responses — no need to manually build 23+ URLs in Thunder Client.

Alternatively, test manually via Thunder Client or curl using the endpoint table above.

> **Note on CORS:** the dashboard runs from a local HTML file (`file://` origin) and calls `http://localhost:8080`, which is a cross-origin request. If your browser blocks it, add this to your main `@SpringBootApplication` class (or a `@Configuration` class):
> ```java
> @Bean
> public WebMvcConfigurer corsConfigurer() {
>     return new WebMvcConfigurer() {
>         @Override
>         public void addCorsMappings(CorsRegistry registry) {
>             registry.addMapping("/api/**").allowedOrigins("*");
>         }
>     };
> }
> ```

---

## Key Design Notes

- **Every pattern is in its own file** — one public class per `.java` file, matching Java's naming requirement.
- **Package-per-pattern** structure keeps each concept isolated and easy to find.
- **Comments explain the *why*, not just the *what*** — every non-trivial line explains the design decision behind it.
- **Endpoints are the test harness** — rather than writing separate unit tests, each pattern is exercised through an HTTP call so behavior is observable in real time.