# SplitSmart: Project Plan

A full-stack expense-sharing app. Friends create groups, log shared expenses, and the app works out who owes whom, keeping the number of settlement payments as small as possible.

**Goal:** learn Spring Boot, REST APIs, Hibernate/JPA and SQL hands-on, reuse existing Flutter, Java and DSA skills, and end up with a resume-worthy project.

---

## Tech Stack

| Layer | Tech |
|---|---|
| Mobile | Flutter, `dio`, one state-management option (Provider / Riverpod / Bloc), `flutter_secure_storage` |
| Backend | Spring Boot 3, Spring Web, Spring Data JPA (Hibernate), Spring Security + JWT, Bean Validation |
| Database | MySQL or PostgreSQL |
| Docs/Testing | springdoc-openapi (Swagger UI), JUnit 5, Mockito, Postman |
| DevOps | Docker, Docker Compose, deploy to Render or Railway |

## Repo Structure (two repos)

| Repo | Contents | Phases |
|---|---|---|
| `splitsmart-api` | Spring Boot backend, Dockerfile, docker-compose, API docs | 1, 2, 3, 5 (backend parts) |
| `splitsmart-app` | Flutter mobile app | 4, 5 (app parts) |

```
splitsmart-api/
├── src/main/java/...   # Spring Boot code (layers below)
├── src/test/java/...
├── docs/               # architecture diagram, Postman collection
├── Dockerfile
├── docker-compose.yml
└── README.md

splitsmart-app/
├── lib/                # data / domain / presentation layers
├── test/
├── screenshots/
└── README.md
```

**Cross-repo rules:**
- The two repos share only the API contract (the endpoint list below). Treat Swagger in `splitsmart-api` as the source of truth.
- The app reads its API base URL from config (for example `--dart-define=API_BASE_URL=...`) so it can switch between local and deployed backends.
- Each README links to the other repo, and both show the same architecture diagram.
- Copy this plan into both repos as `PROJECT_PLAN.md`.

---

## Data Model

```
User ──< GroupMember >── Group
Group ──< Expense
Expense ──< ExpenseSplit >── User
Settlement (fromUser, toUser, amount, group)
```

| Entity | Key fields |
|---|---|
| User | id, name, email (unique), passwordHash, createdAt |
| Group | id, name, createdBy, createdAt |
| GroupMember | id, group, user, role (ADMIN/MEMBER), joinedAt |
| Expense | id, group, paidBy (User), description, amount, splitType (EQUAL/EXACT/PERCENT), createdAt |
| ExpenseSplit | id, expense, user, amountOwed |
| Settlement | id, group, fromUser, toUser, amount, createdAt |

Use `BigDecimal` for all money fields, never `double`.

**Hibernate concepts to learn here:** `@OneToMany`, `@ManyToOne`, a many-to-many relationship through a join entity, `FetchType.LAZY` vs `EAGER`, the N+1 problem (fix it with `JOIN FETCH` or `@EntityGraph`), `@Transactional`, cascade types, and auditing (`@CreatedDate`).

---

## REST API (initial list)

**Auth**
- `POST /api/auth/register`
- `POST /api/auth/login` → returns JWT

**Users**
- `GET /api/users/me`

**Groups**
- `POST /api/groups`
- `GET /api/groups` (the current user's groups)
- `GET /api/groups/{id}`
- `POST /api/groups/{id}/members`
- `DELETE /api/groups/{id}/members/{userId}`

**Expenses**
- `POST /api/groups/{id}/expenses`
- `GET /api/groups/{id}/expenses?page=0&size=20`
- `PUT /api/expenses/{id}`
- `DELETE /api/expenses/{id}`

**Balances & Settlements**
- `GET /api/groups/{id}/balances`: each member's net balance
- `GET /api/groups/{id}/settle-up`: minimized list of suggested payments
- `POST /api/groups/{id}/settlements`: record a payment

---

## Core Algorithm: Debt Simplification

1. For each member, compute `net = totalPaid - totalOwed` (adjusted for recorded settlements).
2. Put creditors (net > 0) in a max-heap and debtors (net < 0, by absolute value) in another max-heap.
3. Loop while both heaps are non-empty:
   - Pop the largest creditor `C` and the largest debtor `D`.
   - `amount = min(C.net, |D.net|)`
   - Record "D pays C `amount`".
   - Push back whichever side still has a non-zero remainder.
4. Return the list of transactions.

Time complexity: O(n log n). Write thorough unit tests for it, including edge cases: everyone even, one payer, rounding with BigDecimal.

---

## Backend Architecture

```
controller/   → REST endpoints, request/response DTOs
service/      → business logic, @Transactional
repository/   → Spring Data JPA interfaces
entity/       → JPA entities
dto/          → request/response objects (never expose entities directly)
security/     → JWT filter, SecurityConfig, UserDetailsService
exception/    → custom exceptions + @RestControllerAdvice global handler
```

---

## Phases

### Phase 1: Backend basics (1–2 weeks)
- [ ] Create the project with Spring Initializr (Web, JPA, MySQL/Postgres driver, Validation, Lombok)
- [ ] Connect to the database and configure `application.yml`
- [ ] User and Group entities with CRUD endpoints
- [ ] DTOs, `@Valid` validation, global exception handler
- [ ] Swagger UI working; test every endpoint in Postman

### Phase 2: Core logic (1–2 weeks)
- [ ] GroupMember, Expense, ExpenseSplit entities
- [ ] Add expense with EQUAL / EXACT / PERCENT splits
- [ ] Balances endpoint
- [ ] Settle-up algorithm with unit tests
- [ ] Record settlements

### Phase 3: Auth & security (1 week)
- [ ] Register and login with BCrypt-hashed passwords
- [ ] JWT generation and a validation filter
- [ ] Authorization: users can only access groups they belong to

### Phase 4: Flutter app (2 weeks)
- [ ] Screens: Login/Register, Group List, Group Detail (expenses + balances), Add Expense, Settle Up
- [ ] `dio` client with an auth interceptor; token kept in `flutter_secure_storage`
- [ ] Loading, error and empty states
- [ ] Clean architecture: data / domain / presentation layers

### Phase 5: Polish & deploy
- [ ] Pagination and sorting on the expense list
- [ ] Integration tests (`@SpringBootTest`, Testcontainers optional)
- [ ] Dockerfile plus `docker-compose.yml` (API + DB)
- [ ] Deploy the API publicly; point the app at it
- [ ] README with screenshots, architecture diagram, API list, setup steps, APK/demo link

### Stretch goals
- Expense categories with spending charts
- CSV export
- Push notifications (FCM) when someone adds an expense
- Offline caching in the app
- Multi-currency support

---

## Resume Bullets (target)

- Built a full-stack expense-sharing app with **Flutter** and **Spring Boot**, exposing 20+ secured **REST APIs** with **JWT** authentication.
- Designed a relational schema in **MySQL** with **Hibernate/JPA**, and optimized queries to remove N+1 issues.
- Implemented a **heap-based greedy algorithm** that minimizes settlement transactions among group members.
- Containerized with **Docker** and deployed to the cloud; wrote unit and integration tests with **JUnit and Mockito**.

---

## Working Tips

1. Push to GitHub from day one and commit small and often.
2. Finish the backend and test it in Postman before starting the Flutter app.
3. Keep the README up to date as you go.
4. Next step when resuming:
   - In `splitsmart-api`: **Phase 1, generating the Spring Boot project and setting up the package structure.**
   - In `splitsmart-app`: wait until Phase 1–3 endpoints work in Postman, then start Phase 4. (Creating the Flutter project skeleton early is fine.)
