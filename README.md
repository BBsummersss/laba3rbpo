# Приют и передача животных в семью

REST API на Java 21, Spring Boot, Spring Data JPA и PostgreSQL. Проект продолжает лабораторную работу № 2: контроллеры и URL API сохранены, хранение данных перенесено из коллекций в реляционную БД.

## Сущности и связи
- `users` — пользователи/заявители.
- `animals` — животные; необязательная ссылка на `enclosures`.
- `enclosures` — вольеры; допустимые виды хранятся в `enclosure_allowed_species`.
- `adoption_applications` — заявки; каждая связана с животным и заявителем.
- `animal_handover_records` — акт передачи, связанный с заявкой; на одну заявку допускается один акт.

В моделях настроены внешние ключи, уникальность email, проверки возраста и вместимости. Многошаговые операции выполняются в транзакциях.

## Запуск
1. Установить PostgreSQL и создать БД/пользователя. Пример команд в `database/setup.sql`.
2. Установить переменные окружения `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` (пример в `.env.example`; сам файл `.env` не коммитить).
3. Запустить приложение из IntelliJ IDEA или командой `./mvnw spring-boot:run` (если Maven Wrapper добавлен) / `mvn spring-boot:run`.
4. При первом запуске Hibernate создаст таблицы (`spring.jpa.hibernate.ddl-auto=update`). Для ограниченных прав см. `database/permissions.sql`.
5. Выполнять сценарий из `requests.http`.

Значения по умолчанию в `application.properties` предназначены только для локального старта; пароль `change_me` нужно заменить переменной окружения.

## REST API
CRUD: `/api/animals`, `/api/enclosures`, `/api/users`, `/api/adoption-applications`, `/api/animal-handover-records`.

## Бизнес-операции
1. `POST /api/operations/animals/{animalId}/place/{enclosureId}` — размещение животного с проверкой вида и вместимости.
2. `POST /api/operations/applications/{applicationId}/approve` — одобрение заявки, резервирование животного и отклонение конкурирующих заявок.
3. `POST /api/operations/applications/{applicationId}/reject` — отклонение заявки и освобождение резервирования, если разрешено состоянием.
4. `POST /api/operations/applications/{applicationId}/prepare-handover` — создание акта только для одобренной заявки.
5. `POST /api/operations/handovers/{handoverId}/confirm` — подтверждение передачи, перевод животного в статус ADOPTED и освобождение вольера.

## Проверки
`requests.http` содержит последовательность запросов CRUD и основной бизнес-сценарий. `business-operations.http` содержит пять отдельных бизнес-операций; выполнять его на тестовых данных до очистки. Для воспроизводимого сценария выполнять запросы по порядку на чистой БД.
