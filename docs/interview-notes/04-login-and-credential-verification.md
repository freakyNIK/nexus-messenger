# Lesson 4 — Credential verification

Registration creates a salted BCrypt hash; login calls matches(raw, storedHash), which uses the salt and cost encoded in that hash. A second independent encode call is not appropriate because its random salt differs.

The unique username index supports the parameterized SELECT. Fetch the credential and release the JDBC connection before CPU-heavy password verification. Do not store or return the supplied password or hash in an API response.

Unknown account and wrong password return the same status and body. A dummy BCrypt check for a valid-shaped unknown account reduces obvious timing differences, but does not guarantee indistinguishable timing; registration already reveals availability. Rate limiting is needed before external exposure.

Authentication establishes identity. Authorization decides what that identity may do. This increment verifies a credential only; no session or bearer token is created. Next we will compare server-side opaque sessions and signed short-lived access tokens plus rotating refresh credentials.

Practice: why not hold a DB transaction open while hashing? How does a slow password hash affect throughput? What is the distinction between authentication and authorization?
