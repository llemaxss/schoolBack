[Назад](../README.md)

# Структура проекта

Все пакеты лежат под `com.gmail.llemaxiss.app`.

`_common` - общая инфраструктура (главная папка проекта)

Здесь лежит framework-логика, от которой зависит весь остальной код.

| Пакет/класс                       | Описание                                                                                                                                                                                           |
|-----------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `entity/CommonEntityId`           | Базовая сущность: `id` (UUID, автогенерация), equals/hashCode по id                                                                                                                                |
| `entity/CommonEntity`             | Расширяет CommonEntityId: аудит-поля (`createTs/createdBy/updateTs/updatedBy/deleteTs/deletedBy`), `@Version` (оптимистичная блокировка), подключает soft-delete фильтр                            |
| `repository/CommonRepository`     | Базовый репозиторий (`JpaRepository<E, UUID>`), `@NoRepositoryBean`                                                                                                                                |
| `repository/CommonRepositoryImpl` | **Важно:** стандартный `delete()` переопределён в soft-delete (ставит `deleteTs`/`deletedBy`). Batch-delete методы бросают `UnsupportedOperationException` - хард-удаление запрещено принципиально |
| `service/CommonService`           | Абстрактный базис сервисов: даёт защищённый `EntityManager em`                                                                                                                                     |
| `mapper/CommonMapper`             | Статические helpers для маппинга общих полей сущности в модели                                                                                                                                     |
| `component/AppProperty`           | Конфигурация + глобальные константы: `API_URL_PART = "/api/v1"`, `TABLE_PREFIX = "school_"`, `SPRING_ROLE_PREFIX = "ROLE_"`, jwt-secret/jwt-expiration из `app.*` свойств                          |
| `enums/ErrorCode` + `exception/*` | Единая обработка ошибок (см. ниже)                                                                                                                                                                 |
| `enums/common/*`                  | Интерфейсы `CommonEnum<T>`/`CommonStringEnum` + Jackson-десериализатор enum'ов по id                                                                                                               |
| `hibernateFilter/*`               | Механизм Hibernate-фильтров (см. отдельный раздел)                                                                                                                                                 |
| `security/*`                      | JWT-аутентификация и Spring Security (см. отдельный раздел)                                                                                                                                        |
| `config/OpenApiConfig`            | Swagger security scheme (`bearerAuth`)                                                                                                                                                             |

Стандартная структура домена:
- `controller/`,
- `entity/`,
- `enums/`,
- `manager/` (interface + `*ManagerImpl`, только если нужен сценарий над несколькими сущностями),
- `mapper/`,
- `model/request/`,
- `model/response/`,
- `repository/`,
- `service/` (interface + `*ServiceImpl`).

## Сервис и менеджер

**Сервис** (`XService`) - единица работы над одной сущностью: свой репозиторий, свои проверки
и правила. Лежит в `service/`.

**Менеджер** (`XManager`) - сборник сервисов: сценарий, затрагивающий несколько сущностей,
или место, где можно безопасно связать сервисы, которые иначе зависели бы друг от друга
по кругу. У менеджера нет своей сущности и репозитория, он работает только через сервисы.

Правила:

- Менеджер зависит от сервисов, сервис от менеджера - никогда.
- Сервисы разных сущностей не должны зависеть друг от друга по кругу. Если сервис A уже вызывает
  сервис B, то обратный вызов из B в A - это сценарий для менеджера.
- Данные сущности меняет только её собственный сервис. Менеджер не обращается к репозиториям.
- Контроллер вызывает менеджер там, где нужен весь сценарий. Прямой вызов сервиса в обход
  менеджера пропустит часть шагов сценария.
