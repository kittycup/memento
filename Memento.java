import java.util.Stack;

class TextMemento {
    private String text;

    public TextMemento(String text) {
        this.text = text;
    }

    public String getSavedText() {
        return text;
    }
}

class TextEditor {
    private String text = "";

    public void write(String newText) {
        text += newText;
    }

    public String getText() {
        return text;
    }

    public TextMemento save() {
        return new TextMemento(text);
    }

    public void undo(TextMemento memento) {
        text = memento.getSavedText();
    }
}

class History {
    private Stack<TextMemento> history = new Stack<>();

    public void save(TextEditor editor) {
        history.push(editor.save());
    }

    public void undo(TextEditor editor) {
        if (!history.isEmpty()) {
            editor.undo(history.pop());
        } else {
            System.out.println("No previous states to undo!");
        }
    }
}

public class Memento {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        editor.write("Hello ");
        history.save(editor);

        editor.write("World!");
        history.save(editor);

        System.out.println("Current Text: " + editor.getText());

        history.undo(editor);
        System.out.println("After Undo: " + editor.getText());

        history.undo(editor);
        System.out.println("After Undo Again: " + editor.getText());
    }
}
