# ADR 0001: Represent User Types Using an Enum

- **Status:** Implemented
- **Date:** 2026-12-12

## Context

The project requires two user types, **Customer** and **Restaurant Owner**, and leaves their representation (enum, separate entity, or inheritance) to the development team, provided the decision is justified in the project report.

At this stage, both user types have **exactly the same fields and behavior**. Their differences will only emerge in future phases (e.g., associating restaurant owners with restaurants).

## Alternatives Considered

1. **`UserType` enum** stored as a string in the `users` table.
2. **`UserType` entity** stored in a separate table and referenced through a foreign key.
3. **JPA inheritance** (`User` as an abstract class, with `Customer` and `RestaurantOwner` as subclasses, using `SINGLE_TABLE` or `JOINED`).

## Decision

Use an **enum** (`CUSTOMER`, `RESTAURANT_OWNER`), mapped with `@Enumerated(EnumType.STRING)`.

- **Inheritance was rejected** because neither user type has unique attributes or behavior. It would introduce empty subclasses and additional mapping complexity without providing any benefits.
- **A separate entity was rejected** because the user types are fixed and known at compile time. A dedicated table would require joins and initial data population without providing meaningful flexibility at this stage.
- **`STRING` was chosen over `ORDINAL`** to keep database values readable and prevent inconsistencies when the enum declaration order changes.

## Consequences

- **Simpler data model:** A single table with no additional joins.
- **Adding a new user type** (e.g., `ADMINISTRATOR`) simply requires adding a new enum value.
- **Future extensibility:** If a future phase introduces attributes specific to restaurant owners (e.g., business registration number or restaurant associations), the natural evolution is to extract those attributes into a related entity (e.g., `Restaurant` with a `owner_id` foreign key) rather than introducing inheritance.
