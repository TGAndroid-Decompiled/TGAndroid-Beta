package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class wzd {
    public static final z0e a = new Object();
    public static final a1e b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) xce.l(j, obj);
        if (list instanceof rzd) {
            unmodifiableList = ((rzd) list).g();
        } else if (z0e.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        xce.d(j, obj, unmodifiableList);
    }

    public abstract void b(zvd zvdVar, zvd zvdVar2, long j);
}
