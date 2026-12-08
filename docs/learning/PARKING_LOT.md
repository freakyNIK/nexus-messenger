# Learning parking lot

Concepts deliberately deferred to maintain momentum. Revisit in context, or earlier at the maintainer's request. Do not mark understood until confirmed.

| Concept | Current context | Revisit when |
| --- | --- | --- |
| ResponseEntity<LoginResponse> | LoginController.login return type; HTTP status, headers, body and generic response type | REST API response design |
| CacheControl.noStore() | LoginController login success/error responses | HTTP caching and authentication/token security |
| .body() and fluent method chaining | Constructing a ResponseEntity and supplying LoginResponse | HTTP response construction / Java fluent APIs |

The maintainer requested parking the controller return expression rather than interrupting the current walkthrough. For now it is sufficient to know that successful credential verification returns the user's public ID and username.
