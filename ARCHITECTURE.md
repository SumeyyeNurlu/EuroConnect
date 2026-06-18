# EuroConnect Data Model


```mermaid
erDiagram
    USERS ||--o{ ACCOUNTS : "have"
    ACCOUNTS ||--o{ TRANSACTIONS : "senderAccount"
    ACCOUNTS ||--o{ TRANSACTIONS : "reciverAccount"

    USERS {
        Long id PK
        String firstName
        String lastName
        String email UK
        LocalDateTime createdAt
    }

    ACCOUNTS {
        Long id PK
        Long userId FK
        String iban UK
        BigDecimal balance
        String currency
        LocalDateTime createdAt
    }

    TRANSACTIONS {
        Long id PK
        Long senderAccountId FK
        Long receiverAccountId FK
        BigDecimal amount
        String status
        LocalDateTime timestamp
    }