DEV_TEMPLATE := ./src/main/resources/db/dev/templates/init-dev-user-template.sql
DEV_OUTPUT := ./src/main/resources/db/dev/target/init-dev-user.sql

.PHONY: generate-dev-sql clean-dev-sql build dev test openapi-lint setup-hooks

# One-time per clone: enable the repo's git hooks (pre-commit runs spotless:check)
setup-hooks:
	git config core.hooksPath .githooks

generate-dev-sql:
	@set -a; \
	.	./.env; \
	set +a; \
	mkdir -p $(dir $(DEV_OUTPUT)); \
	envsubst < $(DEV_TEMPLATE) > $(DEV_OUTPUT);

clean-dev-sql:
	@rm -f $(DEV_OUTPUT) 2>/dev/null || true
	@echo "Cleaned up generated dev SQL files"

build:
	./mvnw clean package

dev:
	./mvnw spring-boot:run

test:
	./mvnw test

openapi-lint:
	./mvnw -q package -DskipTests
	npx --yes @redocly/cli@2.87.0 lint target/openapi/openapi.yml --format=stylish
