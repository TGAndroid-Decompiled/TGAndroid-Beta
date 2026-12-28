package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class yhi {
    public static final uhi a = new Object();
    public static final whi b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) gji.g(obj, j);
        if (list instanceof shi) {
            unmodifiableList = ((shi) list).zzd();
        } else if (!uhi.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof pii) && (list instanceof dhi)) {
                lfi lfiVar = (lfi) ((dhi) list);
                boolean z = lfiVar.a;
                if (z && z) {
                    lfiVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        gji.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
