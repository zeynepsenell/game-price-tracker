# Game Price Tracker

An automated Spring Boot application that monitors (for now only) Xbox game prices via MS API and sends price drop notifications directly to Telegram.

# Environment Variables
The application requires the following environment variables to run :

| Variable | Description | Requirement |
| :--- | :--- | :--- |
| `TELEGRAM_BOT_TOKEN` | HTTP API Token provided by BotFather | **Required** |
| `TELEGRAM_CHAT_ID` | Your personal or group chat ID | **Required** |

# Run Project
Start the local PostgreSQL database using docker compose:

`docker-compose up -d`

And run the project: 

`./gradlew bootRun`

