SOLID Principles Refactoring — Java
A refactoring exercise applying all five SOLID design principles to poorly structured Java code.

S — Single Responsibility Principle
AccountService was handling deposits, withdrawals, statement formatting, and printing all at once. Split into three focused classes: AccountService (account operations only), StatementPrinter (output orchestration), and StatementFormatter (date/number/line formatting).

O — Open/Closed Principle
Employee.payAmount() used a switch on EmployeeType, requiring modification every time a new type was added. Replaced with an abstract Employee base class and concrete subclasses Engineer and Manager, each owning their own payAmount() logic. New types are added by extension, not modification.

L — Liskov Substitution Principle
ElectricCar and PetrolCar both extended Vehicle, which forced each to throw UnsupportedOperationException for methods they don't support. Removed the abstract methods from Vehicle and introduced two capability interfaces — Refuelable and Chargeable — so each class only implements what it genuinely supports. FillingStation now accepts interfaces directly, eliminating all instanceof checks.

I — Interface Segregation Principle
A single fat Animal interface forced Dog to implement fly() and Bird to implement bark(). Split into three lean interfaces — Runnable, Flyable, and Barkable — so each class only implements the capabilities it actually has.

D — Dependency Inversion Principle
BirthdayGreeter instantiated EmailSender directly inside its method and depended on the concrete Clock class. Introduced IEmailSender and IClock interfaces and injected both through the constructor. The high-level BirthdayGreeter now depends entirely on abstractions, making it fully testable and swappable without touching production code.
