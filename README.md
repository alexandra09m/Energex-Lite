# Energex-Lite

A Java-based energy market data aggregator and simulation engine built using Object-Oriented Programming principles and design patterns. The system simulates real-time 15-minute interval data ingestion, polymorphic domain validation, retroactive data patching, and tier-based querying across 6 energy market data streams (DAM Prices, DAM Price Predictions, Grid Load, Grid Load Predictions, Imbalance Prices, and Imbalance Volumes).

## Architecture & Design Decisions

### Domain Modeling (`marketdata`)
- **Polymorphic Data Points (`Point` & subclasses)**: All 6 market data types share a 15-minute daily interval structure (`intervalIndex`), support empty/reset states, and require domain-specific validation before persistence. An abstract `Point` class encapsulates shared state and behavior, while concrete subclasses override validation and serialization logic—eliminating `switch` statements and `instanceof` checks.
- **Factory Pattern (`PointFactory`)**: Centralizes the instantiation of `Point` subclasses based on incoming data types, decoupling input parsing from domain object creation and making the system easy to extend with new market streams.
- **Type Safety (`DataType`)**: Models the fixed set of supported energy market streams as an `enum`.

### Storage & Template Initialization (`repository`, `templateloader`)
- **In-Memory Repository (`MarketDataRepository`)**: Stores daily documents in a `Map<DataType, TreeMap<LocalDate, DailyDocument>>` structure. Using a `TreeMap` keeps daily records sorted chronologically, enabling efficient backward traversal for `LATEST` queries. All inner maps are pre-initialized on startup to avoid null checks on first access.
- **Single Responsibility (`TemplateLoader`)**: Separates template parsing and daily document initialization from storage management—`MarketDataRepository` decides *when* a daily document is needed, while `TemplateLoader` handles *how* it is constructed.

### Command Execution (`commands`)
- **Command Pattern (`Command` interface)**: Unifies command handling (`StartImport`, `StopImport`, `Import`, `Patch`, `Get`) behind a single execution contract, allowing the main event loop to process commands uniformly without knowing their internal behavior.
- **Factory Pattern (`CommandFactory`)**: Isolates command instantiation from the main simulation loop, mapping command identifiers to their respective implementations.

### Output Serialization & Time Simulation (`outputformat`, `simulationclock`)
- **Structured JSON Responses (`BaseOutput` & subclasses)**: Extracts shared response metadata (`command`, `timestamp`, `status`) into an abstract `BaseOutput` class, while concrete subclasses (`SuccessOutput`, `ErrorOutput`, `GetWarningOutput`, `IngestWarningOutput`) define only their payload-specific fields for Jackson serialization.
- **Simulation Clock (`SimulationClock`)**: Encapsulates global simulation time (1 tick = 1 simulated minute), elapsed ticks, and ingestion state independently from individual commands.

## Tech Stack & Building

- **Language**: Java 17+
- **Build Tool**: Maven
- **Libraries**: Jackson (JSON serialization/deserialization), JUnit 5

```bash
# Compile the project
mvn clean compile

# Run tests and Checkstyle validation
mvn test
