FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY src ./src

RUN find src -name "*.java" ! -path "*/test/*" > sources.txt && javac -d . @sources.txt
# שלב 5: חשיפת הפורט
EXPOSE 8080

# שלב 6: הרצת השרת (שימוש בשם ה-Package המלא)
CMD ["java", "server.GameServer"]