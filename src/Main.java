import java.util.List;
import java.util.ArrayList;

interface Component {
    public String getName();
}

class FileComponent implements Component {
    private String name;
    private String content;

    public FileComponent(String name, String content) {
        this.name = name;
        this.content = content;
    }

    public String getName() {
        return this.name;
    }

    public String getContent() {
        return this.content;
    }

    public String toString() {
        return "File: [ Name: " +this.name+ "; Content: " +this.content+ " ]";
    }
}

class DirectoryComponent implements Component {
    private String name;
    private List<Component> substructure;

    public DirectoryComponent(String name) {
        this.name = name;
        this.substructure = new ArrayList<>();
    }

    public String getName() {
        return this.name;
    }

    public void add(Component obj) {
        this.substructure.add(obj);
    }

    public void remove(Component obj) {
        this.substructure.remove(obj);
    }

    public List<Component> getSubstructure() {
        return this.substructure;
    }

    public String toString() {
        String str = "Directory: [ Name: " +this.name+ "; Substructure: [ ";
        for (Component obj : this.substructure) {
            str += obj.toString() + ", ";
        }
        str = str.substring(0, str.length()-2);
        str += " ] ]";
        return str;
    }
}

public class Main {
    public static void main(String[] args) {
        FileComponent file1 = new FileComponent("file1", "content1");
        FileComponent file2 = new FileComponent("file2", "content2");
        FileComponent file3 = new FileComponent("file3", "content3");
        FileComponent file4 = new FileComponent("file4", "content4");

        DirectoryComponent dir1 = new DirectoryComponent("dir1");
        DirectoryComponent dir2 = new DirectoryComponent("dir2");

        dir1.add(file1);
        dir1.add(file2);
        dir1.add(dir2);

        dir2.add(file3);
        dir2.add(file4);

        System.out.println(dir1);

        dir1.remove(file2);

        System.out.println(dir1);
    }
}