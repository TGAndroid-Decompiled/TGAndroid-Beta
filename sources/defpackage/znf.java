package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class znf extends LruCache {
    public final ky6 a;

    public znf(ky6 ky6Var) {
        super(20);
        this.a = ky6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        ny6 ny6Var = (ny6) obj2;
        ny6 ny6Var2 = (ny6) obj3;
        if (!z) {
            return;
        }
        n4f.h(arrayList);
        arrayList.add(num);
    }
}
