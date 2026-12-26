[Back](../README.md)

# Project structure

All packages live under `com.gmail.llemaxiss.app`.

`_common` - shared infrastructure (the core of the project)

Framework logic that everything else depends on.

| Package/class                     | Description                                                                                                                                                                                    |
|-----------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `entity/CommonEntityId`           | Base entity: `id` (UUID, generated), equals/hashCode by id                                                                                                                                     |
| `entity/CommonEntity`             | Extends CommonEntityId: audit fields (`createTs/createdBy/updateTs/updatedBy/deleteTs/deletedBy`), `@Version` (optimistic locking), attaches the soft-delete filter                            |
| `repository/CommonRepository`     | Base repository (`JpaRepository<E, UUID>`), `@NoRepositoryBean`                                                                                                                                |
| `repository/CommonRepositoryImpl` | **Important:** standard `delete()` is overridden to soft-delete (sets `deleteTs`/`deletedBy`). Batch-delete methods throw `UnsupportedOperationException` - hard delete is forbidden by design |
| `service/CommonService`           | Abstract service base: provides protected `EntityManager em`                                                                                                                                   |
| `mapper/CommonMapper`             | Static helpers mapping common entity fields into models                                                                                                                                        |
| `component/AppProperty`           | Configuration + global constants: `API_URL_PART = "/api/v1"`, `TABLE_PREFIX = "school_"`, `SPRING_ROLE_PREFIX = "ROLE_"`, jwt secret/expiration from `app.*` properties                        |
| `enums/ErrorCode` + `exception/*` | Unified error handling (see below)                                                                                                                                                             |
| `enums/common/*`                  | `CommonEnum<T>`/`CommonStringEnum` interfaces + Jackson deserializer for enums by id                                                                                                           |
| `hibernateFilter/*`               | Hibernate filter mechanism (see dedicated section)                                                                                                                                             |
| `security/*`                      | JWT authentication and Spring Security (see dedicated section)                                                                                                                                 |
| `config/OpenApiConfig`            | Swagger security scheme (`bearerAuth`)                                                                                                                                                         |

Standard domain layout:
- `controller/`,
- `entity/`,
- `enums/`,
- `manager/` (interface + `*ManagerImpl`, only when a scenario over several entities is needed).
- `mapper/`,
- `model/request/`,
- `model/response/`,
- `repository/`,
- `service/` (interface + `*ServiceImpl`).

## Service and manager

A **service** (`XService`) is a unit of work over a single entity: its own repository, its own
checks and rules. It lives in `service/`.

A **manager** (`XManager`) is a collection of services: a scenario that touches several entities,
or a place where services that would otherwise depend on each other in a cycle can be safely
connected. A manager has no entity or repository of its own and works only through services.
It lives in `manager/`; the name has no `Service` suffix, although it is a Spring bean (`@Service`)
all the same.

Rules:

- A manager depends on services, a service never depends on a manager.
- Services of different entities must not depend on each other in a cycle. If service A already
  calls service B, a call back from B to A is a scenario for a manager.
- The data of an entity is changed only by its own service. A manager does not use repositories.
- The controller calls the manager wherever the whole scenario is needed. Calling a service
  directly, bypassing the manager, skips part of the scenario.
