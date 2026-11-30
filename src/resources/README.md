# Milkshake Order

Java console application for ordering a customised milkshake.

- **Product:** Milkshake
- **Java version:** 17
- **Launcher:** `src/Main.java`

> **Work in progress.** The sections "Team plan" and "How to start" are for the team only. Delete them before submission and complete the README checklist at the end.

## Team plan

| Part | Owner | Status |
|---|---|---|
| Project skeleton | 20550 | Done |
| Milkshake flavours | 20550 | Done |
| Factory Method (creational pattern) | 20550 | Done |
| Decorator toppings (structural pattern) | 20550 | Done |
| Exclusive topping rules | 20550 | To do |
| Order | Friend | To do |
| Command with undo (behavioural pattern) | Friend | To do |
| Payment | Friend | To do |
| Console menu and notifications | Friend | To do |
| Class diagram, README, testing, contribution report | Both | To do |

## What is done

### Flavours
`Milkshake` is the interface that everything uses:

```java
String getDescription();
int getPrice();          // in so'm
```

`BaseMilkshake` holds the private name and price of a plain shake. The flavours extend it.

| Flavour | Price |
|---|---|
| Chocolate | 30000 so'm |
| Vanilla | 28000 so'm |
| Strawberry | 32000 so'm |

### Factory Method
`MilkshakeCreator` is abstract. Each flavour has its own creator: `ChocolateCreator`, `VanillaCreator`, `StrawberryCreator`.

```java
MilkshakeCreator creator = new ChocolateCreator();
Milkshake shake = creator.prepareMilkshake();   // also prints "You selected: ..."
```

### Decorator
A topping wraps a milkshake and adds its own name and price. `ToppingDecorator` is the abstract parent.

| Topping | Class | Price |
|---|---|---|
| Whipped cream | `WhippedCream` | 5000 so'm |
| Oreo | `Oreo` | 6000 so'm |
| Caramel syrup | `CaramelSyrup` | 4000 so'm |

```java
shake = new Oreo(shake);   // same variable, new description and price
```

## What friend needs to do

Work in this order, with one branch per step.

### 1. Order (`feature/order`)
- `Order` keeps the current `Milkshake` in a private field.
- It has a getter and a setter, and the setter rejects `null`.
- **Done when:** an order can return its description and total price.

### 2. Command with undo (`feature/command-undo`)
- `Command` interface: `execute()` and `undo()`.
- `AddToppingCommand`: saves the previous `Milkshake`, then adds a topping. `undo()` puts the previous one back.
- `CommandHistory`: runs commands and undoes the last one.
- **Done when:** undo restores the old description and price, and undoing with nothing to undo shows a message instead of crashing.

### 3. Payment (`feature/payment`)
- `Payment` interface with `CashPayment` and `CardPayment`.
- This only imitates payment. Do not store real card numbers.
- **Done when:** both types can pay for an order through a `Payment` variable.

### 4. Console menu (`feature/console-menu`)
- `ConsoleMenu`: choose a flavour, add toppings, undo, pay, then place or cancel the order.
- Use the creators and commands. Do not call `new ChocolateMilkshake()` in the menu.
- Show the updated description and price after every change.
- Replace the demo code in `Main` with a call to `ConsoleMenu`.
- **Done when:** letters, empty lines and numbers outside the menu never crash the program, and all text is polite and correct English.

### Also
- Draw the order, command and payment half of the class diagram.
- Write the features, Command and "how to run" sections of this README.
- Take Git log screenshots named with your own ID, and save your AI chat log if you use AI.

## Agree together
- **Exclusive toppings:** which toppings cannot be combined, and which method checks it. Agree before starting `AddToppingCommand`.
- **File ownership:** 20550 edits flavours, creators and toppings. Friend edits order, commands, payment, menu and `Main`. Ask before editing each other's files.

## How to start

```
git clone https://github.com/ruzibaevo6/MilkshakeOrder.git
cd MilkshakeOrder
git config user.name "Your Name"
git config user.email "your-github-email"
git switch -c feature/order
```

Use your own Git name and email, because the log must show both of us. Make small commits with clear messages, such as "Add order class". Open a pull request when a step works, then start the next branch from an updated `main`:

```
git switch main
git pull
git switch -c feature/command-undo
```

## Dates

| Date | Goal |
|---|---|
| 5 December | All code finished |
| 6 December | Test together |
| 7-8 December | Class diagram, README, screenshots and report |
| 9 December | Submit |

## README checklist before submission
- [ ] Main features
- [ ] Creational pattern and why
- [ ] Structural pattern and why
- [ ] Behavioural pattern and why
- [ ] Git usernames with student IDs
- [ ] Notes and assumptions
- [ ] Team-only sections deleted
