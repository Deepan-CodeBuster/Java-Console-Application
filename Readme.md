# Two Methods are there:

## Method 1:
# Simple Console Text Editor (Java)

This is a **Java console application** that works like a very simple text editor.
It allows you to **Type, Copy, Cut, Paste, and Delete** text directly from the terminal.

---

## Features

1. **Type Text** → Add text to the editor.
2. **Copy Entire Text** → Copies the whole text to a clipboard.
3. **Cut Entire Text** → Copies the whole text to the clipboard and clears the editor.
4. **Paste Text** → Pastes the clipboard content to the end of the text.
5. **Delete Entire Text** → Clears all the text from the editor.
6. **Exit** → Quit the program.

---

## How It Works (Logic)

* The program uses a **`StringBuilder`** to store the text (because it’s efficient for editing).
* A **`clipboard` string** is used to store copied/cut text.
* Menu-driven options let you perform operations on the text.

### Example Flow:

```
1. Type "Hello World"
2. Copy → Clipboard now has "Hello World"
3. Cut → Clipboard still has "Hello World", editor text is cleared
4. Paste → Adds "Hello World" back into the editor
5. Delete → Clears the editor again
```

---

## Requirements

* **Java Development Kit (JDK 8 or above)**
  (You can check if you have Java installed with `java -version`)

---

## How to Run

1. Save the program as **`TextEditor.java`**

2. Open terminal/command prompt and navigate to the folder where the file is saved.

3. Compile the program:

   ```sh
   javac TextEditor.java
   ```

4. Run the program:

   ```sh
   java TextEditor
   ```

5. Follow the menu instructions in the terminal.

---

## Example Output:

```
===== Simple Text Editor =====
Current Text: ""
Clipboard: ""
1. Type Text
2. Copy Entire Text
3. Cut Entire Text
4. Paste Entire Clipboard
5. Delete Entire Text
6. Exit
Choose an option: 1
Enter text to type: Hello World

===== Simple Text Editor =====
Current Text: "Hello World"
Clipboard: ""
Choose an option: 2
Copied entire text to clipboard: "Hello World"
```


# Method 2:
## Simple Text Editor (Java Swing)

This is a **Java Swing GUI application** that works as a very basic text editor.
It allows you to **Type, Copy, Cut, Paste, and Delete** text inside a window, using buttons.

---

## Features

1. **Type Text** → Opens a dialog to add text into the editor.
2. **Copy Entire Text** → Copies the whole text into a clipboard.
3. **Cut Entire Text** → Copies text into clipboard and clears the editor.
4. **Paste Text** → Pastes the clipboard content to the end of the editor text.
5. **Delete Entire Text** → Clears all text from the editor.
6. **Exit** → Closes the application.

---

## How It Works (Logic)

* A **`JTextArea`** is used for typing and displaying text.
* A **clipboard variable (String)** stores copied/cut text.
* Buttons trigger operations through **ActionListeners**.
* Example flow:

  ```
  1. Type → "Hello World"
  2. Copy → Clipboard now has "Hello World"
  3. Cut → Clipboard keeps "Hello World", editor is cleared
  4. Paste → "Hello World" appears again at the end
  5. Delete → Clears editor completely
  ```

---

## Requirements

* **Java Development Kit (JDK 8 or above)**
* No external libraries needed (only built-in Swing).

---

## How to Run

1. Save the file as **`TextEditorSwing.java`**.
2. Open terminal/command prompt and navigate to the folder containing the file.
3. Compile the program:

   ```sh
   javac TextEditorSwing.java
   ```
4. Run the program:

   ```sh
   java TextEditorSwing
   ```
5. A **window** will open with a text editor and buttons for operations.

---

## Example Run (GUI)

* Open the program → A window appears with a text area and buttons.
* Click **Type** → Enter `"Hello World"` → It appears in the editor.
* Click **Copy** → Stores `"Hello World"` in clipboard.
* Click **Cut** → Clipboard still has `"Hello World"`, but editor is cleared.
* Click **Paste** → `"Hello World"` is added back to the editor.
* Click **Delete** → Clears everything again.

---






