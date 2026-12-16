# ADR 0002: Represent the Address as a Separate Entity

- **Status:** Implemented
- **Date:** 2026-12-15

## Context

Every user, whether **Customer** or **Restaurant Owner**, has an address, which the development team must decide how to represent.

An address is made up of several fields (**street, number, city, and postal code**) that only make sense together and are distinct from the user's identity and credentials. At this stage, each user has a single address.

## Alternatives Considered

1. **Single text column** in the `users` table, holding the full address.
2. **Separate columns** in the `users` table, declared directly in `UserEntity`.
3. **`@Embeddable` object**: a separate Java class whose fields are stored in the `users` table.
4. **`AddressEntity` entity** stored in a separate table and referenced through a foreign key.

## Decision

Use a **separate entity** (`AddressEntity`, table `address`), referenced by `UserEntity` through a unidirectional `@OneToOne` association with the `address_id` foreign key and `CascadeType.ALL`.

- **A single text column was rejected** because it would prevent validating or querying individual fields, such as city or postal code.
- **Separate columns in `users` were rejected** because they would mix address data with identity and credential data in the same class.
- **An `@Embeddable` object was rejected** because, although it separates the classes and avoids a join, the address would still have no identity or table of its own, so other entities could not reference it and a user could not have more than one without remodeling.
- **`CascadeType.ALL` was chosen** because the address is managed through its user: saving or deleting a user also saves or deletes the address.

## Consequences

- **Clear separation of responsibilities:** Address fields can change without altering `UserEntity` or the `users` table.
- **Additional join:** Reading a user together with the address involves two tables. `@OneToOne` associations are also loaded eagerly by default, so the address is fetched even when it is not needed.
- **Replaced addresses are not removed automatically:** Without `orphanRemoval`, assigning a new address to a user leaves the old row in `address`. Updates should modify the existing address instead.
- **Future extensibility:** If a future phase introduces restaurants with their own address, they can reference `AddressEntity`. If users need multiple addresses, the association can evolve to `@OneToMany` by moving the foreign key to `address`.
