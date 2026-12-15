package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class xqf extends LruCache {
    public final j07 a;

    public xqf(j07 j07Var) {
        super(20);
        this.a = j07Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        m07 m07Var = (m07) obj2;
        m07 m07Var2 = (m07) obj3;
        if (!z) {
            return;
        }
        n7f.h(arrayList);
        arrayList.add(num);
    }
}
