# Design Notes – LearnTrack

## Why ArrayList Instead of Array?
- Arrays have fixed size and cannot grow dynamically
- ArrayList allows dynamic resizing
- Easier to add, remove, and iterate over objects
- Suitable for in-memory data storage in this project

## Where Static Members Were Used and Why?
- IdGenerator uses static counters to generate unique IDs
- Static ensures a single shared counter across the application
- Appropriate for utility-like behavior without object creation

## Where Inheritance Was Used?
- Person is the base class
- Student extends Person
- This avoids duplication of common fields like name and email
- Allows polymorphic behavior via method overriding

## Separation of Concerns
- Entity classes only hold data
- Repository handles storage
- Service layer contains business logic
- Main class handles user input and menu flow

This structure improves readability, maintainability, and scalability.