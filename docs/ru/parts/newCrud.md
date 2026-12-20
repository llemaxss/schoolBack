[Назад](../README.md)

# Создание нового CRUD-домена

## Шаги вручную

1. **Liquibase**: создать changeset - таблица обязательно с именем `school_<name>` и аудит-колонками (`version`, `create_ts`, `created_by`, `update_ts`, `updated_by`, `delete_ts`, `deleted_by`).
2. **Entity**: extends `CommonEntity`, `@Table(name = TABLE_PREFIX + "...")` (префикс брать только из константы!), при необходимости `@Filters(...)` для хибейрнейт-фильтров.
3. **Repository**: interface `XRepository extends CommonRepository<X>`.
4. **Models**: request/response в `model/`, response-модель extends `CommonEntityModel`.
5. **Mapper**: статический класс, общие поля маппить через `CommonMapper.mapEntityFields(...)`.
6. **Service**: interface + impl `extends CommonService`, `@Transactional` на методах, ошибки - `throw new CommonException(ErrorCode.X, "...")`.
7. **Controller**: extends `CommonController`, `@RequestMapping(API_URL_PART + "/xs")`, аннотации Swagger (`@Tag`, `@Operation`, `@SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)`).
8. **ErrorCode**: добавить свои коды в enum (фронт локализует по строковому id).
9. **Тесты**: unit-тест сервиса в `src/test/.../unit/<domain>/service`.

Шаги 1-7 в виде заготовок создаёт скрипт.

## Скрипт `create-component.sh`

Скрипт в корне проекта создаёт заготовки миграции и классов для нового домена.
Запускается из корня проекта (bash, на Windows - Git Bash).

```bash
./create-component.sh [-m] [-c] [-e m|c|a] ComponentName
```

`ComponentName` - имя домена в CamelCase, например `Teacher` или `UserProfile`.

| Параметр | Описание                                                                        |
|----------|---------------------------------------------------------------------------------|
| `-m`     | Создаёт миграцию (создание таблицы) и подключает её в changelog                 |
| `-c`     | Создаёт классы домена (entity, repository, models, mapper, service, controller) |
| `-e m`   | Вместе с `-m`: файл миграции создаётся пустым, без заготовки                    |
| `-e c`   | Вместе с `-c`: файлы классов создаются пустыми, без заготовок                   |
| `-e a`   | Вместе с `-m` и `-c`: пустыми создаются и миграция, и классы                    |

Параметр `-e` сам ничего не создаёт, он только делает пустыми то, что создают `-m` и `-c`.
Если не указать ни `-m`, ни `-c`, ничего создано не будет.

Примеры:

```bash
# миграция и классы с заготовками
./create-component.sh -m -c Teacher

# только классы с заготовками
./create-component.sh -c Teacher

# миграция с заготовкой, классы пустые
./create-component.sh -m -c -e c Teacher

# всё пустое
./create-component.sh -m -c -e a Teacher
```

### Что создаётся

**Миграция** (`-m`) в `src/main/resources/db/changelog/<yy>/<mm>/`:

- `<yymmdd>_<n>_create<ComponentName>Table.yml`, где `<n>` - следующий порядковый номер
  за сегодняшний день;
- файлы changelog подключаются автоматически: `<yymm>_changelog.yml` в папке месяца,
  `<yy>_changelog.yml` в папке года и корневой `changelog.yml`.

В заготовке есть таблица `school_<component_name>` с аудит-колонками и первичным ключом,
а также rollback. Поля и индекс помечены `FIX_ME` и заполняются вручную.

**Классы** (`-c`) в `src/main/java/com/gmail/llemaxiss/app/<componentName>/`:

| Файл                                                                     | Содержимое заготовки                                                                   |
|--------------------------------------------------------------------------|----------------------------------------------------------------------------------------|
| `entity/<ComponentName>.java`                                            | Сущность на основе `CommonEntity` с `@Table`                                           |
| `repository/<ComponentName>Repository.java`                              | Репозиторий на основе `CommonRepository`                                               |
| `model/request/<ComponentName>CreateModel.java`                          | Пустая модель создания                                                                 |
| `model/request/<ComponentName>UpdateModel.java`                          | Пустая модель обновления                                                               |
| `model/response/<ComponentName>IdModel.java`                             | Модель только с id                                                                     |
| `model/response/<ComponentName>Model.java`                               | Модель ответа на основе `CommonEntityModel`                                            |
| `mapper/<ComponentName>Mapper.java`                                      | Методы `toModelFromEntity`, `toIdModelFromEntity`, `fillEntityBy...`                   |
| `service/<ComponentName>Service.java`, `<ComponentName>ServiceImpl.java` | Интерфейс и реализация с репозиторием                                                  |
| `controller/<ComponentName>Controller.java`                              | Контроллер с `URL` (`API_URL_PART` + имя во множественном числе) и Swagger-аннотациями |

### Что делается вручную

Скрипт создаёт только скелет. После него нужно:

1. Заменить `FIX_ME` в миграции (колонки, индексы).
2. Добавить поля в entity, модели и методы маппера.
3. Написать методы сервиса и эндпоинты контроллера.
4. Добавить права в `Permission` и `@RequirePermission` на эндпоинты.
5. Добавить коды ошибок в `ErrorCode`.
6. Написать тесты.
