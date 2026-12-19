# CS 320 Portfolio: Software Testing, Automation, and Quality Assurance

**Terrell Willis | CS 320**

## What's in this repository

| File | From | What it shows |
|---|---|---|
| `Contact.java` | Project One | Contact object with validated fields (ID, first name, last name, phone, address) |
| `ContactService.java` | Project One | In-memory service to add, delete, and update contacts |
| `ContactTest.java` | Project One | JUnit 5 tests for every field rule in `Contact` |
| `ContactServiceTest.java` | Project One | JUnit 5 tests for add, delete, and update behavior |
| `Project Two Summary and Reflections Report.docx` | Project Two | Summary of my testing approach and reflection on testing techniques |

## Reflection

### How can I ensure that my code, program, or software is functional and secure?

I make sure code works by writing tests that try to break it, not just tests that confirm the happy path. In `ContactTest` I wrote one test per rule, with every other value kept valid so only the rule being tested can cause a failure. I tested nulls, values that are too long, and phone numbers that are too short or contain letters. I also included maximum-length values that should be accepted, since boundary tests catch off-by-one mistakes like writing `>= 10` instead of `> 10`. Across Contact, Task, and Appointment, all 74 tests passed with 100% line, method, and branch coverage on the six core classes. Coverage can't prove an assertion is correct, but because every validation is an `if` statement, 100% branch coverage means both the accepted and rejected paths ran.

On the security side, validating input at the object level is a basic defense. `Contact` rejects bad data in its constructor and setters, so the service can rely on it and invalid data never gets stored. The contact ID is `final` with no setter, so it can't be changed after creation, and a test confirms that. Full security testing was outside the scope of these projects, and I would need it for an app with many users or sensitive data.

### How do I interpret user needs and incorporate them into a program?

I treat each sentence of the requirements as something I have to be able to point to in the code and in a test. For example, "phone must be exactly 10 digits" became the regex `\d{10}` in `Contact` and separate tests for too short, too long, non-digit, and null. "Contact ID cannot be updated" became a field with a getter but no setter. I also tried not to build or test things the customer never asked for. For instance, `AppointmentServiceTest` covers only add and delete because those were the only service requirements. When a requirement is ambiguous, I would ask the customer rather than guess.

### How do I approach designing software?

I start with the requirements, then keep each rule in one place. In `Contact`, the constructor calls the setters, so one validation rule serves both creation and updates. I keep the service simple: a `HashMap` keyed by ID gives constant-time lookups and needs no database for this scope, and a private helper finds a contact or throws if it doesn't exist. I design with testing in mind too. Each test gets a fresh service through `@BeforeEach`, so tests are independent, and I avoid hardcoded dates in the Appointment tests because they would start failing once the date passed. Taking shortcuts creates technical debt, so I try to write tests alongside the code and refactor early.

## AI Usage Acknowledgment

I used Claude (Anthropic, 2026) to help draft and organize my Project Two report and this README from my own Project One code, test results, and coverage report. I reviewed and revised the content before submitting it.

Anthropic. (2026). *Claude (Sonnet 5.5)* [Large language model]. https://claude.ai
