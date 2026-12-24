package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class yr3 {
    public static ArrayList j;
    public static yr3 k;
    public static final ArrayList l = new ArrayList();
    public static final pw m = new pw((byte) 6);
    public ArrayList a;
    public SparseIntArray b;
    public ArrayList c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public p1 i;

    public static void a(Runnable runnable) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            boolean z = l21.a;
            zf4.g(new RuntimeException("wrong thread"), true);
            return;
        }
        if (j == null) {
            ArrayList arrayList = l;
            if (!arrayList.isEmpty()) {
                j = (ArrayList) ho4.l(1, arrayList);
            } else {
                j = new ArrayList(100);
            }
            bm.g3(m);
        }
        j.add(runnable);
    }
}
