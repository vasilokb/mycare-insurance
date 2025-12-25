# User-data

**User-data** - основной микросервис, который управляет пользовательскими данными. Ниже представлена информация, необходимая для понимания структуры и работы проекта.

## Структура проекта

Проект состоит из нескольких модулей:

### 1. Модуль `api`

В этом модуле находятся DTO (Data Transfer Objects) и интерфейсы контроллеров. Использование вынесенных DTO помогает решить проблему циклической зависимости, а общие интерфейсы контроллеров обеспечивают доступ к другим микросервисам.

### 2. Модуль `db`

Этот модуль отвечает за базу данных и содержит скрипт миграции Liquibase. Вот как им пользоваться:

1. Создайте новый файл и напишите скрипт:

   ```yaml
   databaseChangeLog:
     - changeSet:
         id: add-something
         author: Your Name
         changes:
           - addColumn:
               tableName: table
               columns:
                 - column:
                     name: name_id
                     type: UUID
   ```

   Готово! Теперь хэш-сумма Liquibase при следующем запуске будет пересчитана, и добавится поле или констрейнты.

2. В модуле `db` также есть папка `sql`, где находятся скрипты, которые можно инжектировать в YAML с помощью следующего кода:

   ```yaml
   - sqlFile:
       path: path/to/your/sql/file.sql
   ```

3. После внесенных изменений необходимо записать их в `changelog-master`:

   ```yaml
   - changeSet:
       id: add-something
       author: Your Name
   - include:
       file: db/changelog/v1.0/10-add-something.yaml
   ```

### 3. Модуль `domain`

В этом модуле находятся сущности и репозитории. Важная аннотация:

```jsunicoderegexp
@JdbcTypeCode(SqlTypes.NAMED_ENUM)
```

Без нее ENUM'ы могут не мапиться.

### 4. Модуль `impl`

Это основной модуль, в котором реализована бизнес-логика и контроллеры. Здесь есть интересный паттерн **Chains of Responsibility**. Ключевая аннотация:

```jsunicoderegexp
@Order(1)
```

Она принимает значения от `Integer.MIN_VALUE` до `Integer.MAX_VALUE`. Чем меньше значение, тем выше приоритет в рамках одной цепочки. Рамки одной цепочки определяются интерфейсом.

```java

public interface AddressCreateChainPart {
    /**
     * Обрабатывает данные для создания адреса на текущем шаге цепочки
     *
     * @param previousData Данные, полученные на предыдущем шаге цепочки
     * @return Обновленные данные для следующего шага цепочки
     */
    AddressCreateProcessDto process(AddressCreateProcessDto previousData);
}
```

Затем этот интерфейс добавляется в сервисный класс:

```java
private final List<AddressCreateChainPart> addressCreateProcessChain;
```

Это список бинов. Прогоняем его по циклу, вызывая метод:

```java
public void addAddressForIndividual(UUID individualId, AddressToCreateDto addressToCreateDto) {
    AddressCreateProcessDto dtoForCreateProcess = AddressCreateProcessDto.builder()
        .addressId(individualId)
        .addressToCreateDto(addressToCreateDto)
        .build();

    for (var chainPart : addressCreateProcessChain) {
        dtoForCreateProcess = chainPart.process(dtoForCreateProcess);
    }
}
```

Итого - у нас собран ответ по цепочке!

Для гетов порядок изменяется:

```code
for (AddressSearchChainPart part : addressSearchChain) {
    processDto = part.process(processDto);
}

return IndividualAddressesResponseDto.builder()
    .individualId(processDto.getIndividualId())
    .address(processDto.getAddressDto())
    .build();
```

Сначала пробегаемся по циклу, затем собираем результат.

---