# Milkshake Order

## Product

We chose Milkshake Order as our coursework topic. It is a Java console application for ordering a customised milkshake for different tastes. The customer can choose a base flavour, then adds toppings one by one. After the change, the program shows the updated description and price. Also, the last topping can be undone and the price also changes. When the milkshake is ready, the customer can pay by cash or by card or cancel the order. In the cash system, the user needs to write the amount of the money to pay just to make sure the amount is correct, while in the card system, we made default 100,000 soums available in the card.

There are 3 flavours available: chocolate (30,000 soums), vanilla (28,000 soums), strawberry (32,000 soums).

When it comes to toppings there are 4 options: whipped cream (5,000 soums), Oreo (6,000 soums), caramel syrup and chocolate syrup which are the sauces (4,000 and 4,500 soums respectively)

## Main features


We have added many features for the program to create variety for the customers. I will give them in order and highlight what the program does.

1. Choose a flavour: chocolate, vanilla or strawberry. This can be chosen from a menu, and the program creates the milkshake and saves it in the order together with its price.

2. Add toppings: whipped cream, Oreo, caramel syrup and chocolate syrup. The customer can add them one by one, and whipped cream and Oreo can be added more than once. Each topping adds its own name and price to the milkshake.

3. One sauce only: caramel syrup and chocolate syrup are sauces, and a milkshake can have only one of them. If the customer tries to add a second sauce, the program tells them that only one sauce is allowed and the order does not change.

4. Updated price: after every change, the program shows the full description of the milkshake and the new price, so the customer always knows how much they will pay.

5. Undo: the customer can remove the last topping, and the price goes back to what it was before. Undo can be used again and again until only the base flavour is left. Every added topping is saved as a command in a stack, so the last one added is the first one removed. If there is nothing to undo, the program says so.

6. Cash payment: the customer writes the amount of cash they give. If it is enough, the program shows the change; if it is not enough, it shows how much more money is needed.

7. Card payment: this is a demo card with 100,000 soums by default. If the balance is enough, the program shows the remaining balance; if not, the card is declined and the customer can choose another payment method.

8. Cancel the order: the customer can cancel when choosing the flavour, before paying, or on the payment menu.

9. Several orders: after one order is finished, the customer can start a new one without restarting the program.

10. Safe input: if the customer types letters, leaves the line empty or types a number that is not in the menu, the program does not crash. It asks again and shows which numbers are allowed.

## How to run

The program needs Java 17 or newer. It does not use any external libraries, so
nothing else has to be installed.

IntelliJ IDEA is recommended IDE, since we used it during the creation of the program 

1. Open the `MilkshakeOrder` folder in IntelliJ IDEA.
2. If IntelliJ asks for a JDK, choose Java 17.
3. Open `src/Main.java` and click the green Run button next to `main`.
4. The menu appears in the Run window at the bottom. Type the number of your
   choice and press Enter.


Using the program

Every menu shows the numbers and you should type back number and press Enter.
For yes/no questions, just type 'y' or 'n'
'0' always meands finish or cancel.

## Design patterns

We used three design patterns: one creational, one structural and one behavioural.

### Creational: Factory Method

**Classes:** `MilkshakeCreator` (abstract), `ChocolateCreator`, `VanillaCreator`,
`StrawberryCreator`.

`MilkshakeCreator` has an abstract method `createMilkshake()`, and each flavour has
its own creator that decides which milkshake object is made. The method
`prepareMilkshake()` calls `createMilkshake()` and works with any flavour, because
it only uses the `Milkshake` interface.

    MilkshakeCreator creator = new ChocolateCreator();
    Milkshake shake = creator.prepareMilkshake();

**Why:** the menu does not create milkshakes with `new ChocolateMilkshake()`. It
only chooses a creator, so the menu does not depend on the concrete flavour classes.
To add a new flavour, for example banana, we only need to add `BananaMilkshake` and
`BananaCreator`, and the rest of the code does not change.

### Structural: Decorator

**Classes:** `ToppingDecorator` (abstract), `WhippedCream`, `Oreo`,
`SauceDecorator` (abstract), `CaramelSyrup`, `ChocolateSyrup`.

A topping is a `Milkshake` and also has a `Milkshake` inside it. When a topping is
added, it wraps the current milkshake and adds its own name and price to the
description and price of the milkshake inside.

    shake = new WhippedCream(shake);   // 30,000 + 5,000 = 35,000 soums
    shake = new Oreo(shake);           // 35,000 + 6,000 = 41,000 soums

The one-sauce rule is also done with the decorator. `SauceDecorator` checks
`hasSauce()` on the milkshake inside it and refuses a second sauce, even if another
topping is between them.

**Why:** with 3 flavours and 4 toppings there are too many combinations to make a
class for each one. With Decorator, toppings can be added in any order and any
number at runtime, and a new topping is just one new small class.

## Behavioural: Command

**Classes:** `Command` (interface), `AddToppingCommand`, `CommandHistory`.

Adding a topping is an object, `AddToppingCommand`, with two methods: `execute()`
and `undo()`. Before adding the topping, the command saves the previous milkshake,
so `undo()` can put it back. `CommandHistory` runs the commands and keeps them in a
stack, so undo always removes the last topping first. If a topping is refused, for
example a second sauce, the command is not saved in the history.

**Why:** we needed an undo feature. With Command, every action knows how to undo
itself, and the menu only calls `history.undoLast()` without knowing which topping
was added. New actions with undo can be added later without changing the menu
logic.

## OOP principles

### Encapsulation

As we discussed in the classes, the data of each class is private and can only be changed through its methods.

- `BaseMilkshake` keeps `name` and `basePrice` as `private final` fields, and the
  constructor checks them: an empty name or a price of 0 or less is not accepted.
- `ToppingDecorator` keeps the wrapped milkshake, the topping name and the topping
  price private.
- `Order` keeps the milkshake private, and `setMilkshake()` does not accept `null`.
- `CardPayment` keeps `balance` private, so it can only change through `pay()`.

### Inheritance

Common code is written once in a parent class and reused by the child classes.

- `ChocolateMilkshake`, `VanillaMilkshake` and `StrawberryMilkshake` extend
  `BaseMilkshake` and only pass their name and price to it.
- `WhippedCream`, `Oreo` and `SauceDecorator` extend `ToppingDecorator`, and
  `CaramelSyrup` and `ChocolateSyrup` extend `SauceDecorator`.
- The three creators extend `MilkshakeCreator`.

### Abstraction

The program works with general types and hides the details of each class.

- Interfaces: `Milkshake`, `Command` and `Payment` say what an object can do, but
  not how.
- Abstract classes: `BaseMilkshake`, `ToppingDecorator`, `SauceDecorator` and
  `MilkshakeCreator` cannot be created directly. They hold the shared logic, and
  the child classes fill in the details.

### Polymorphism

One variable can hold objects of different types, and the right method runs for
each one.

- In `ConsoleMenu`, the variable `Payment payment` holds either a `CashPayment` or
  a `CardPayment`. The menu calls `payment.pay(total)` the same way, but cash gives
  change and card checks the balance.
- The variable `Milkshake` in `Order` can hold a plain milkshake or a milkshake
  with any number of toppings. `getPrice()` and `getDescription()` give the right
  result for both.
- `MilkshakeCreator creator` holds one of three creators, and `createMilkshake()`
  returns a different flavour for each one.
- `SauceDecorator` overrides `hasSauce()` to return `true`, while other toppings
  ask the milkshake inside them.


## Team and Git usernames

Two students completed this project, Bekhruz Ruziboev (00020550) and Azizbek Tukhtasinov (00024660). The GitHub usernames are ruzibaevo6 and cheezysteezy. We divided the tasks between each other and helped the parts where we lacked experience or needed help so the whole project includes both of our work and knowledge as a team.

## Notes and assumptions

- **One milkshake per order.** Each order has one milkshake. To buy another one,
  the customer starts a new order after the first one is finished.
- **Prices.** All prices are whole numbers in Uzbek soums, so we used `int` and no
  decimals.
- **Toppings.** Whipped cream and Oreo can be added more than once, for example
  for an extra portion. Only one sauce is allowed, because two sauces would mix
  and change the taste.
- **Payment is simulated.** No real money or card details are used. The demo card
  starts with 100,000 soums, and its balance is kept only while the program is
  running. When the program is closed and opened again, it starts from 100,000
  soums again.
- **Cash.** The customer can give up to 10,000,000 soums in cash, and the program
  calculates the change.
- **No saved data.** Orders are not saved to a file or a database. The program
  only shows the result in the console.
- **Console only.** The program has no graphical interface; all input is typed
  as numbers or `y`/`n`.