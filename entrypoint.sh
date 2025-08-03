#!/bin/bash

app_env=${1:-development}

# Development environment commands
dev_commands() {
    echo "Running development environment commands..."
    mvn spring-boot:run -s settings.xml
}

# Production environment commands
prod_commands() {
    echo "Running production environment commands..."
    mvn clean install -s settings.xml
    mvn spring-boot:run -s settings.xml
}

# prod_commands
# Check environment variables to determine the running environment
if [ "$app_env" = "production" ] || [ "$app_env" = "prod" ] ; then
    echo "Production environment detected"
    prod_commands
else
    echo "Development environment detected"
    dev_commands
fi
