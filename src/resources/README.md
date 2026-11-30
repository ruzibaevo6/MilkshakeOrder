# Milkshake Order

Java console application for ordering a customised milkshake.

> **Work in progress.** Everything under "TEAM ONLY" must be deleted before submission.

## Product

The chosen product is a **milkshake**. A customer chooses one flavour and customises it with toppings. Prices are in Uzbek so'm.

- **Java version:** 17
- **Launcher:** `src/Main.java`

| Flavour | Class | Price |
|---|---|---|
| Chocolate | `ChocolateMilkshake` | 30000 so'm |
| Vanilla | `VanillaMilkshake` | 28000 so'm |
| Strawberry | `StrawberryMilkshake` | 32000 so'm |

| Topping | Class | Price | Type |
|---|---|---|---|
| Whipped cream | `WhippedCream` | 5000 so'm | Topping |
| Oreo | `Oreo` | 6000 so'm | Topping |
| Caramel syrup | `CaramelSyrup` | 4000 so'm | Sauce |
| Chocolate syrup | `ChocolateSyrup` | 4500 so'm | Sauce |

## Main features

*To be completed when the order, command, payment and menu are finished.*

## Design patterns

### Creational: Factory Method

**Where:** `MilkshakeCreator` is the abstract creator and declares `createMilkshake()`. `ChocolateCreator`, `VanillaCreator` and `StrawberryCreator` override it, and each returns its own flavour.

**Why:** the code that starts an order should not depend on a particular flavour class. `prepareMilkshake()` uses the result only through the `Milkshake` interface, so it works the same way for every flavour. To add a flavour, we write one milkshake class and one creator, and then add the creator to the list of choices. The existing flavours and creators do not change.

### Structural: Decorator

**Where:** `ToppingDecorator` implements `Milkshake` and also holds another `Milkshake`. `WhippedCream` and `Oreo` extend it directly. `CaramelSyrup` and `ChocolateSyrup` extend it through `SauceDecorator`.

**Why:** customers can combine toppings freely. With inheritance alone, every combination would need its own class, such as `ChocolateMilkshakeWithOreoAndCream`. A decorator instead wraps a milkshake while the program is running and adds its own name and price to the result of the milkshake inside it. A decorated milkshake is still a `Milkshake`, so the rest of the program treats it in the same way as a plain one.

**Mutually exclusive sauces:** `hasSauce()` is passed from each topping to the milkshake inside it, so a sauce is found even under other toppings. `SauceDecorator` uses it to reject a second sauce.

### Behavioural: Command

*To be completed when the pattern is implemented.*

## Team and Git usernames

| Student ID | Git username(s) in the log |
|---|---|
| 20550 | `Bekhruz Ruziboev` (commits), `ruzibaevo6` (pull request merges on GitHub) |
| *friend's ID* | *friend's Git username* |

## Notes and assumptions

- A milkshake can have only one sauce: caramel syrup or chocolate syrup.
- Other toppings can be combined, and the same one can be added more than once.

---

# TEAM ONLY - delete before submission

## Team plan

| Part | Owner | Status |
|---|---|---|
| Project skeleton | 20550 | Done |
| Milkshake flavours | 20550 | Done |
| Factory Method (creational pattern) | 20550 | Done |
| Decorator toppings (structural pattern) | 20550 | Done |
| Exclusive sauces | 20550 | Done |
| Order | Friend | To do |
| Command with undo (behavioural pattern) | Friend | To do |
| Payment | Friend | To do |
| Console menu and notifications | Friend | To do |
| Class diagram, README, testing, contribution report | Both | To do |

## How to use the finished code

```java
MilkshakeCreator creator = new ChocolateCreator();
Milkshake shake = creator.prepareMilkshake();   // also prints "You selected: ..."
shake = new Oreo(shake);                        // same variable, new description and price

if (shake.hasSauce()) {                         // check before adding a sauce
    System.out.println("Sorry, a milkshake can have only one sauce.");
} else {
    shake = new CaramelSyrup(shake);
}
```

Adding a second sauce without this check throws an `IllegalArgumentException`.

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
- **Exclusive sauces:** the menu must call `hasSauce()` before it adds a sauce, as shown above.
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
- [x] Creational pattern and why
- [x] Structural pattern and why
- [ ] Behavioural pattern and why
- [ ] Git usernames with student IDs
- [ ] Notes and assumptions
- [ ] Team-only sections deleted
