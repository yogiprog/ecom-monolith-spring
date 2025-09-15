# Models (Entities & Fields)

## 1. User
- id (Long, PK)
- username (String, unique, required)
- email (String, unique, required)
- password (String, required)
- role (Enum: CUSTOMER, ADMIN, SELLER)

🔗 Relations:
- One-to-Many → Address
- One-to-Many → Order
- One-to-One → Cart
- One-to-Many → Review

---

## 2. Address
- id (Long, PK)
- street (String)
- city (String)
- state (String)
- zip_code (String)
- country (String)

🔗 Relations:
- Many-to-One → User

---

## 3. Category
- id (Long, PK)
- name (String, required)
- description (String)

🔗 Relations:
- One-to-Many → Product

---

## 4. Product
- id (Long, PK)
- name (String, required)
- description (String)
- price (Decimal, required)
- stock_quantity (Integer, required)

🔗 Relations:
- Many-to-One → Category
- Many-to-Many → Order (via OrderItem)
- Many-to-Many → Cart (via CartItem)
- One-to-Many → Review

---

## 5. Order
- id (Long, PK)
- order_date (Timestamp)
- status (Enum: PENDING, SHIPPED, DELIVERED, CANCELLED)
- total_amount (Decimal)

🔗 Relations:
- Many-to-One → User
- One-to-Many → OrderItem
- One-to-One → Payment

---

## 6. OrderItem (Bridge: Order ↔ Product)
- id (Long, PK)
- quantity (Integer)
- price (Decimal)

🔗 Relations:
- Many-to-One → Order
- Many-to-One → Product

---

## 7. Cart
- id (Long, PK)

🔗 Relations:
- One-to-One → User
- One-to-Many → CartItem

---

## 8. CartItem (Bridge: Cart ↔ Product)
- id (Long, PK)
- quantity (Integer)

🔗 Relations:
- Many-to-One → Cart
- Many-to-One → Product

---

## 9. Payment
- id (Long, PK)
- payment_date (Timestamp)
- amount (Decimal)
- payment_method (Enum: CARD, UPI, NETBANKING)
- status (Enum: SUCCESS, FAILED, PENDING)

🔗 Relations:
- One-to-One → Order

---

## 10. Review
- id (Long, PK)
- rating (Integer, 1–5)
- comment (String)
- created_at (Timestamp)

🔗 Relations:
- Many-to-One → User
- Many-to-One → Product
