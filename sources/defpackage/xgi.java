package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class xgi extends LruCache {
    public final h07 a;

    public xgi(h07 h07Var) {
        super(20);
        this.a = h07Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        s17 s17Var = (s17) obj2;
        s17 s17Var2 = (s17) obj3;
        if (!z) {
            return;
        }
        ryh.h(arrayList);
        arrayList.add(num);
    }
}
