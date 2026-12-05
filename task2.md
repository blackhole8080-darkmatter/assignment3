# Task 2: Model-View-Controller

## Deviations from MVC ideal

- `CarController` was too fat.
- It handled user input, ran the timer, stored all cars, moved them, checked boundaries, and updated `DrawPanel`.
- This gave the controller too many responsibilities and created strong coupling.
- `CarView` exposed `drawPanel`, allowing the controller to update the drawing panel directly.
- This broke the separation between the model, controller, and view.

## New improved design

- `CarModel`stores the list of cars and updates them.
- It handles gas, brake, start, stop, turning, turbo, movement, and boundary checking.
- `CarController` becomes thinner.
- It only receives user input, runs the timer, tells `CarModel` what to do, and tells `CarView` to repaint.
- `DrawPanel` receives `CarModel` and reads the cars from it.
- `DrawPanel` draws each car at its current position.
- The controller no longer calls `frame.drawPanel.moveVolvo()` or `frame.drawPanel.moveSaab()`.
- The controller no longer needs to know whether a car is a Volvo or Saab just to update its image.

## Why the new design is better

- Improves cohesion because each class has one clear responsibility.
- `CarController` now only handles input and the timer.
- `CarModel` now handles the cars.
- `DrawPanel` now handles drawing.
- Reduces coupling because `CarController` no longer depends directly on `DrawPanel`, `Volvo240`, or `Saab95`.
- Improves DIP because the controller depends on `CarModel` and `CarView` rather than directly on concrete drawing details.
- Improves OCP because a new car type can be added without changing `CarController`.
- Improves the Law of Demeter because the controller no longer reaches through `frame` to access `drawPanel`.

![UML diagram for Task 2](./src/pics/car_uml.drawio-e275853b.drawio.png)