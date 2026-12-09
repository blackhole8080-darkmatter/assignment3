# Task 2: Model-View-Controller

## Deviations from the MVC ideal in Assignment 2

- `CarController` was too fat. It handled user input, ran the timer, stored all cars, moved them, checked boundaries, and updated `DrawPanel`.
- `CarController` reached into the view (`frame.drawPanel.moveVolvo()` and `moveSaab()`), so the controller and view were tightly coupled.
- The controller used `instanceof` to find out whether a car was a Volvo or a Saab, so it knew about concrete car classes.
- The controller used `CarView.X` and `CarView.Y` for the boundaries, so game logic depended on the layout of the view.
- There was no real model class. The cars lived in the controller.

## What Assignment 2 addressed and did not address

- Addressed: the GUI was connected to the car classes, and the view sent button actions to the controller.
- Not addressed: all the deviations above. The controller still stored and moved the cars and updated the view directly.

## New improved design

- `CarModel` (model) stores the list of cars and updates them. It handles gas, brake, start, stop, turning, turbo, movement, and boundary checking.
- `CarController` (controller) only receives user input, runs the timer, and tells `CarModel` what to do.
- `CarView` and `DrawPanel` (view) show the state. `DrawPanel` receives `CarModel` and reads the cars from it. It draws each car at its current position.
- `CarModel` notifies listeners (`CarListener`) when it changes, and `DrawPanel` repaints. The controller no longer tells the view to repaint.

## Smarter, dumber, thinner

- The model is smarter: it owns the cars and the rules.
- The controller is dumber and thinner: it forwards actions and converts the spinner value (0–100) to the model's range (0–1).
- The view is dumb: it only displays what the model contains.

## Why the new design is better

- Better cohesion: `CarModel` handles the cars, `CarController` handles input and the timer, and `DrawPanel` handles drawing.
- Lower coupling: `CarController` no longer depends on `DrawPanel`, `Volvo240`, or `Saab95`, and `CarModel` depends only on the `CarListener` interface, not on the view.
- Better DIP: high-level classes depend on abstractions such as `Car` and `CarListener`.
- Better Law of Demeter: the controller no longer reaches through `frame` to `drawPanel`.
- Easier to extend: a new car type does not require changing `CarController`.

## Remaining limitations

- `DrawPanel` and `CarModel` still use `instanceof` (for images and turbo), so adding a car type still needs changes there.
- `checkBounds` is still inside `Car`.

![UML diagram for Task 2](./src/pics/car_uml.drawio-e275853b.drawio.png)
