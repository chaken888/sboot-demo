# Agents

## Build & Run
- `mvn spring-boot:run` or run `SbootDemoApplication.main()`
- Server starts on port **8083**

## Key Config
- ES connection via env vars: `ELASTICSEARCH_HOST`, `ELASTICSEARCH_PORT`, `ELASTICSEARCH_SCHEMA`
- Defaults: host=172.22.3.169, port=29200, scheme=http
- Local dev config files (`application-dev.yml`, `application-remote.yml`) are gitignored

## Framework Quirks
- `@EsMapperScan("com.chaken.es.mapper")` enables Easy-ES mapper scanning (non-standard annotation)
- Uses both `com.alibaba.fastjson` and `com.alibaba.fastjson2` (legacy + modern)
- Elasticsearch handled via Easy-ES wrapper over `elasticsearch-rest-high-level-client` 7.17.25

## Tech Stack
- Spring Boot 2.6.10, Java 8
- Easy-ES 2.1.0, Caffeine 2.9.2, Hazelcast 5.3.6