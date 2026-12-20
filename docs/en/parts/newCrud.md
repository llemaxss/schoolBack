[Back](../README.md)

# Adding a new CRUD domain

## Steps by hand

1. **Liquibase**: create a changeset (see DB section) - table named `school_<name>` with audit columns (`version`, `create_ts`, `created_by`, `update_ts`, `updated_by`, `delete_ts`, `deleted_by`).
2. **Entity**: extends `CommonEntity`, `@Table(name = TABLE_PREFIX + "...")` (always take the prefix from the constant!), add `@Filters(...)` if hibernate filters apply.
3. **Repository**: interface `XRepository extends CommonRepository<X>`.
4. **Models**: request/response under `model/`, response model extends `CommonEntityModel`.
5. **Mapper**: static class, map common fields via `CommonMapper.mapEntityFields(...)`.
6. **Service**: interface + impl `extends CommonService`, `@Transactional` on methods, errors via `throw new CommonException(ErrorCode.X, "...")`.
7. **Controller**: extends `CommonController`, `@RequestMapping(API_URL_PART + "/xs")`, Swagger annotations (`@Tag`, `@Operation`, `@SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)`).
8. **ErrorCode**: add your codes to the enum (frontend localizes by string id).
9. **Tests**: service unit tests under `src/test/.../unit/<domain>/service`.

Steps 1-7 are created as skeletons by the script.

## The `create-component.sh` script

The script in the project root creates migration and class skeletons for a new domain.
Run it from the project root (bash, Git Bash on Windows).

```bash
./create-component.sh [-m] [-c] [-e m|c|a] ComponentName
```

`ComponentName` is the domain name in CamelCase, for example `Teacher` or `UserProfile`.

| Option | Description                                                                          |
|--------|--------------------------------------------------------------------------------------|
| `-m`   | Creates a migration (table creation) and includes it into the changelog              |
| `-c`   | Creates the domain classes (entity, repository, models, mapper, service, controller) |
| `-e m` | With `-m`: the migration file is created empty, without a template                   |
| `-e c` | With `-c`: the class files are created empty, without templates                      |
| `-e a` | With `-m` and `-c`: both the migration and the classes are empty                     |

The `-e` option creates nothing by itself, it only makes empty what `-m` and `-c` create.
If neither `-m` nor `-c` is passed, nothing is created.

Examples:

```bash
# migration and classes with templates
./create-component.sh -m -c Teacher

# only classes with templates
./create-component.sh -c Teacher

# migration with a template, empty classes
./create-component.sh -m -c -e c Teacher

# everything empty
./create-component.sh -m -c -e a Teacher
```

### What is created

**Migration** (`-m`) in `src/main/resources/db/changelog/<yy>/<mm>/`:

- `<yymmdd>_<n>_create<ComponentName>Table.yml`, where `<n>` is the next sequence number
  for the current day;
- the changelog files are included automatically: `<yymm>_changelog.yml` in the month folder,
  `<yy>_changelog.yml` in the year folder and the root `changelog.yml`.

The template contains the `school_<component_name>` table with audit columns and a primary key,
and a rollback. The fields and the index are marked `FIX_ME` and are filled in manually.

**Classes** (`-c`) in `src/main/java/com/gmail/llemaxiss/app/<componentName>/`:

| File                                                                    | Template contents                                         |
|-------------------------------------------------------------------------|-----------------------------------------------------------|
| `entity/<ComponentName>.java`                                           | Entity based on `CommonEntity` with `@Table`              |
| `repository/<ComponentName>Repository.java`                             | Repository based on `CommonRepository`                    |
| `model/request/<ComponentName>CreateModel.java`                         | Empty create model                                        |
| `model/request/<ComponentName>UpdateModel.java`                         | Empty update model                                        |
| `model/response/<ComponentName>IdModel.java`                            | Model with the id only                                    |
| `model/response/<ComponentName>Model.java`                              | Response model based on `CommonEntityModel`               |
| `mapper/<ComponentName>Mapper.java`                                     | Methods `toModelFromEntity`, `toIdModelFromEntity`, `fillEntityBy...` |
| `service/<ComponentName>Service.java`, `<ComponentName>ServiceImpl.java` | Interface and implementation with the repository         |
| `controller/<ComponentName>Controller.java`                             | Controller with `URL` (`API_URL_PART` + plural name) and Swagger annotations |

### What is done manually

The script creates only a skeleton. After it:

1. Replace `FIX_ME` in the migration (columns, indexes).
2. Add fields to the entity, models and mapper methods.
3. Write the service methods and the controller endpoints.
4. Add permissions to `Permission` and `@RequirePermission` to the endpoints.
5. Add error codes to `ErrorCode`.
6. Write tests.
