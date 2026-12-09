import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import jakarta.servlet.ServletContext;

public class FileStore {
    private final Path dir;
    private final List<UploadedFile> files = new CopyOnWriteArrayList<>();

    public FileStore(Path dir){
        this.dir = dir;
    }
    public static FileStore of(ServletContext ctx){
        return (FileStore) ctx.getAttribute("fileStore");
    }
    public Path dir(){return dir;}
    public List<UploadedFile> list() {return files;}
    public void add(UploadedFile f) {files.add(0,f);}

    public UploadedFile find(String storedName){
        for(UploadedFile f : files){
            if(f.getStoredName().equals(storedName)){
                return f;
            }
        }
        return null;
    }
}
