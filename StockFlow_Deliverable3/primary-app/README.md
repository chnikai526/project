# STOCKFLOW — CPAN-228 Deliverable 2

**Group:** CodeCrafters  
**Members:** Gurveer Singh, Harkirat Singh, Vishal  
**Application:** Warehouse & E-Commerce Inventory Management System  
**Tech:** Java 21, Spring Boot 3.4.5, Spring MVC, Thymeleaf, Spring Security 6, Spring Data JPA, Bootstrap 5, H2 file-based SQL database

This project **extends the working Deliverable 1 source code**, retaining the product catalogue, sample data, product creation, warehouse pages, filters, sorting, pagination, and persistent database. Deliverable 2 adds registration, BCrypt password hashing, login/logout, three working user roles, protected routes, and an admin interface for editing/deleting products.

## Run instructions

Prerequisites: Java 21+ and Maven installed. Run the commands in the folder containing `pom.xml`.

```bash
mvn clean test
mvn spring-boot:run
```

Visit **http://localhost:8080**. To change the port, set `PORT` (e.g. `PORT=8081`). The existing H2 database is stored under `./data/stockflow.mv.db` relative to the working directory. **Back up this folder before replacing an existing project or trying destructive actions**. The provided package deliberately contains **no database copy**, and uses the same schema/data approach as Deliverable 1. If you want to retain an existing Deliverable 1 database, copy your previous `data/` folder into this project's root while the old application is stopped.

Sample catalog/warehouse records are inserted using `data.sql` only if missing. User-created records remain between application restarts. `app_users` is a new table created by JPA; existing product data is retained. **Never include `data/`, credentials, or any `.env` file in Git.**

## Important: create your own administrator and staff accounts

Public `/register` safely creates **VIEWER** accounts only. It must not allow a user to claim an elevated role. To provision the initial privileged accounts, optionally set the environment variables below **before the first application start**. Use your own unique emails and strong passwords; there are no preset/shared passwords in the source code.

### Windows PowerShell

```powershell
$env:STOCKFLOW_ADMIN_EMAIL = "your-admin@example.com"
$env:STOCKFLOW_ADMIN_PASSWORD = "ChooseAUniqueStrongPassword!"
$env:STOCKFLOW_STAFF_EMAIL = "your-staff@example.com"
$env:STOCKFLOW_STAFF_PASSWORD = "AnotherUniqueStrongPassword!"
mvn spring-boot:run
```

### macOS / Linux

```bash
export STOCKFLOW_ADMIN_EMAIL='your-admin@example.com'
export STOCKFLOW_ADMIN_PASSWORD='ChooseAUniqueStrongPassword!'
export STOCKFLOW_STAFF_EMAIL='your-staff@example.com'
export STOCKFLOW_STAFF_PASSWORD='AnotherUniqueStrongPassword!'
mvn spring-boot:run
```

These are **placeholders, not credentials included in the project**. Change both emails/passwords before launching. Passwords must be at least 12 characters for privileged bootstrap accounts. The bootstrapping process creates accounts **only if the email does not exist**, and never changes an existing password or role on subsequent restarts. Don't put real passwords in scripts committed to Git; clear shell environment after use. To add different privileged users later, choose different emails; to change an existing user's role/password, use a controlled maintenance process, not public registration. The first launch must have env vars configured if you want to demonstrate admin/staff capabilities.

## Role-based permissions

| Feature | Anonymous | VIEWER | STAFF | ADMIN |
| --- | :---: | :---: | :---: | :---: |
| Home / About / Warehouse overview / Product catalogue | Yes | Yes | Yes | Yes |
| Register as viewer | Yes | Yes | Yes | Yes |
| Add a product | No | No | Yes | Yes |
| Open `/admin` | No | No | No | Yes |
| Edit a product | No | No | No | Yes |
| Delete a product | No | No | No | Yes |

`/admin/**` is protected by `ROLE_ADMIN` and POST `/products` by `ROLE_ADMIN` or `ROLE_STAFF`. The user name/email and role are displayed in the navbar for logged-in users. Unauthorized authenticated requests receive HTTP 403, and anonymous attempts to access a protected route redirect to `/login`. The logout button submits a CSRF-protected POST form. A custom sign-in form shows useful errors when credentials are rejected.

## App pages

- `/` — overview dashboard
- `/about` — system information
- `/products` — server-side search, two filters, three sort fields, paging
- `/products/{id}` — database-backed product details
- `/warehouses` — warehouse summary and stock levels
- `/register` — create a new VIEWER account; full name/email/password validation
- `/login` — custom login, invalid login feedback, logout feedback
- `/products/new` — authenticated STAFF or ADMIN product creation, server validation
- `/admin` — ADMIN-only dashboard, product listing, user count
- `/admin/products/{id}/edit` — ADMIN-only product edit
- `POST /admin/products/{id}/delete` — ADMIN-only delete with confirmation

**Security details:** User entity implements Spring Security `UserDetails`, stored via `AppUserRepository`. Password hashes use `BCryptPasswordEncoder` and are not stored in plain text. Spring Security's CSRF protection remains enabled on all modifying forms. Registration accepts no role field, and all newly registered users get `VIEWER` on the server. Form fields are validated server-side, email must be unique, and login/logout use Spring Security's session management.

## Demo / testing checklist

1. Visit public pages and confirm sample products still load.
2. Register a viewer, log in, and verify the navigation shows their email and VIEWER role.
3. Attempt to visit `/products/new` and `/admin` as VIEWER; both should reject access.
4. Log out, then log in as configured STAFF; add a product; try `/admin` (403).
5. Log in as ADMIN; open `/admin`, edit an item and verify its updates, then delete a **new test item** and verify removal.
6. Submit invalid registration (bad email, mismatched password), duplicate email, invalid product details, and wrong login credentials. Check error messages.
7. Stop/restart app and verify saved account/product records remain. Confirm password database values are BCrypt hashes, not readable passwords.
8. Run `mvn clean test` locally and record a short demo showing registration/login/roles/admin edit/delete. Include a clear logout/login between roles.

Note: deleting a product removes its related inventory rows (but leaves category, brand, supplier and warehouse entities intact). Only delete a test product during your demonstration.

## Submission

- Commit changes incrementally to your existing group GitHub repository, preferably using individual feature branches and reviewable merges.
- Have each team member make **genuine** work contributions in their own GitHub account; never fabricate commits or authorship.
- In your team's submitted README, record **actual** ownership of features and any necessary setup directions. Avoid claiming a member completed code they didn't write.
- One group member submits the **updated repository link** and the short working demonstration video through Blackboard, following the professor's instructions.

## Deliverable 2 rubric coverage

- [x] Registration + database-backed `UserDetails` user
- [x] BCrypt passwords
- [x] ADMIN / STAFF / VIEWER roles with actual route restrictions
- [x] Custom styled login page, useful errors, logout
- [x] SecurityFilterChain: public and protected routes
- [x] Admin-only dashboard, edit and delete
- [x] User displayed when authenticated
- [x] Existing Deliverable 1 functionality retained in source
- [ ] **Local build and complete manual demonstration still required**

## Known limitations / next step

This is the Deliverable 2 security milestone, **not** a production identity system. Privileged account provisioning is environment-variable-based for classroom testing; the future service should implement safe administrator management procedures and account recovery. Deliverable 3's microservice/Docker/PostgreSQL integration is intentionally not included here.

**Repository link and contribution log:** Add your group's real URL and a truthful list of team members' implementations before submission.
