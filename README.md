# Doodle

Doodle is a drawing app for Android phones and tablets as part of the class assignment.
You draw with your finger, pick a color and a brush size, and wipe the screen clean when you want to start over.


---

## What the app can do

| Button or control          | What it does                                                                                                                                                                                      |
|----------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Size slider**            | Makes the brush thinner or thicker. The number shows the current size.                                                                                                                            |
| **Color circles**          | Changes the brush color. The color you picked has a grey ring around it.                                                                                                                          |
| **Undo**                   | Removes the last line you drew.                                                                                                                                                                   |
| **Redo**                   | Brings back a line you removed with Undo.                                                                                                                                                         |
| **Mirror** (bonus feature) | Turns mirror drawing on or off. When it is on, everything you draw is copied to the other side of the screen, like a reflection. It should be helpful for drawing faces, butterflies, and hearts. |
| **Clear**                  | Erases the whole drawing.                                                                                                                                                                         |

---

## How to run the app

You need a computer with **Android Studio** (free from Google).

1. Download and install Android Studio from https://developer.android.com/studio
2. Download this project: click the green **Code** button at the top of this page, then **Download ZIP**. Unzip it.
3. Open Android Studio and choose **Open**. Pick the unzipped **Doodle-main** folder.
4. Wait until the bar at the bottom stops loading. The first time can take a few minutes.
5. At the top, pick a phone from the device list (for example **Medium Phone**).
6. Click the green **Run** button (the triangle). A phone appears on screen with the app.

To draw on the pretend phone, click and drag with your mouse.

---

## How the app is built

The app is written in **Kotlin** using **Jetpack Compose**.
It has three small files:

| File | Description                                                                                              |
| --- |----------------------------------------------------------------------------------------------------------|
| `MainActivity.kt` | It should remember your lines, color, size, and settings, and have the tool panel above the drawing area. |
| `ToolPanel.kt` | It includes controls at the top, such as the size slider, the color circles, and the buttons.            |
| `DrawingCanvas.kt` | The white drawing area, and it should follows you finger and draws your lines.                           |

---

## Sources

- Jetpack Compose tutorial: https://developer.android.com/develop/ui/compose/tutorial
- Lists in Compose: https://developer.android.com/develop/ui/compose/lists
- Understanding gestures (touch and drag): https://developer.android.com/develop/ui/compose/touch-input/pointer-input/understand-gestures
- Compose phases: https://developer.android.com/develop/ui/compose/phases
- Drawing in Compose (Canvas): https://developer.android.com/develop/ui/compose/graphics/draw/overview
- State in Compose: https://developer.android.com/develop/ui/compose/state

---
