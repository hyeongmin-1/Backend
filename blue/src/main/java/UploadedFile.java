public class UploadedFile {
    private final String storedName;
    private final String originalName;
    private final String title;
    private final long size;

    public UploadedFile(String storedName, String originalName, String title, long size){
        this.storedName = storedName;
        this.originalName = originalName;
        this.title = title;
        this.size = size;
    }
    public String getStoredName(){return storedName;}
    public String getOriginalName(){return originalName;}
    public String getTitle(){return title;}
    public long getSize(){return size;}
}
