
public class TextEditor {

    private String content;

    public TextEditor() {
        this.content = "";
    }

    public void write(String text) {
        this.content = text;
    }

    public String getContent() {
        return content;
    }

    public TextMemento save() {
        return new TextMemento(content);
    }

    public void restore(TextMemento memento) {
        this.content = memento.getContent();
    }
}
