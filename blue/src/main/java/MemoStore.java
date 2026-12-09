import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class MemoStore {
    private final List<Memo> memos = new CopyOnWriteArrayList<>();
    private final AtomicInteger seq = new AtomicInteger();

    public MemoStore(){
        add("첫 메모");
        add("JSON으로 주고 받기");
    }

    public List<Memo> list() {return memos;}

    public Memo add(String text){
        Memo m = new Memo(seq.incrementAndGet(),text);
        memos.add(m);
        return m;
    }
    public boolean removes(int id){
        return memos.removeIf(m -> m.getId() == id);
    }
}
