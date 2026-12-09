package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class yof extends LruCache {
    public final uz6 a;

    public yof(uz6 uz6Var) {
        super(20);
        this.a = uz6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        xz6 xz6Var = (xz6) obj2;
        xz6 xz6Var2 = (xz6) obj3;
        if (!z) {
            return;
        }
        o5f.h(arrayList);
        arrayList.add(num);
    }
}
