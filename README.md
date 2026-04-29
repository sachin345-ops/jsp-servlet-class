# JSP Servlet CRUD (Dynamic Project)

Basic JSP/Servlet CRUD project structure for IntelliJ IDEA.

## Project Structure

```text
jsp-servlet-class/
  src/java/com/example/crud/
    controller/UserServlet.java
    dao/UserDao.java
    model/User.java
    util/DBConnection.java
  webapp/
    index.jsp
    views/
      user-list.jsp
      user-form.jsp
    lib/   (put mysql connector jar here if needed)
  database/
    schema.sql
```

## Requirements

- JDK 17+ (or your installed JDK)
- Apache Tomcat 10+
- MySQL 8+
- MySQL Connector/J jar

## Database Setup

Run this script in MySQL:

- `database/schema.sql`
- `database/seed.sql` (optional sample rows)

## Update DB Credentials

Edit:

- `src/java/com/example/crud/util/DBConnection.java`

Set your values for:

- DB URL
- username
- password

## IntelliJ IDEA Setup

1. Open this folder in IntelliJ.
2. Mark `src/java` as **Sources Root**.
3. Mark `webapp` as **Web Resource Directory**.
4. Add MySQL connector jar:
   - either in module dependencies, or
   - keep jar in `webapp/lib`.
5. Add Tomcat run configuration and deploy exploded artifact.
6. Run Tomcat and open:
   - `http://localhost:8080/<your-app-context>/`

## App Routes

- Home: `/`
- User list: `/user/list`
- New form: `/user/new`
- Insert: `/user/insert`
- Edit form: `/user/edit?id=1`
- Update: `/user/update`
- Delete: `/user/delete?id=1`

## Notes

- This project currently uses `@WebServlet` annotation.
- `web.xml` is intentionally not included now.
# jsp-servlet-class