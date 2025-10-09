# 🗄️ Shift Backend

REST API Back-End сервер для обработки запросов, написанный на стеке Spring + Kotlin в связке с PostgreSQL базой данных в соответствии со [спецификацией](https://drive.google.com/file/d/1dgcEJSDO5MFrhNctCzJ9W6VYtA5KUgQ_/view)

## 📝 API Документация

Располагается здесь: [api-doc.md](api-doc/api-doc.md)

## 🚀 Запуск

Приведу несколько вариантов запуска:

### 🐳 Docker Compose

Вся нужная конфигурация уже настроена и из репозитория достаточно просто запустить:

```bash
    docker compose up -d
```

### 🛠️ Локально

> Требуется OpenJDK не ниже 21 и установленный Gradle сборщик, если хотите запустить локально)

Сначала запускаем PostgreSQL Docker container:

```bash
    sudo docker run -d \                                                                                                                                                                                     ─╯
      --name postgres_container \
      -e POSTGRES_USER=isnov \
      -e POSTGRES_PASSWORD=isnov \
      -e POSTGRES_DB=mydb \
      -v pgdata:/var/lib/postgresql/data \
      -p 5432:5432 \
      postgres
```

> Важно, чтобы все переменные среды оставались такими же, как указано в мануале, иначе надо перенастраивать их вручную как в самом запуске PostgreSQL, так и в конфигурации Spring, а именно здесь: [application.properties](src/main/resources/application.properties), [application-prod.properties](src/main/resources/application-prod.properties)

Далее из репозитория собираем в независимый `Jar` файл и запускаем:

```bash
    ./gradlew bootJar
    java -jar ./build/libs/shift_backend-0.0.1-SNAPSHOT.jar
```

Или же просто запускаем одновременно со сборкой:

```bash
    ./gradlew bootRun
```

## 🕵️ Тестирование

Тестирование производится с помощью H2 базы данных в `inmemory` режиме:

```bash
    ./gradlew clean build
```